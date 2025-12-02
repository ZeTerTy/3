import java.io.*;
import java.util.*;

public class ClassicIOCacheWithLimit {
    private Map<String, FileCacheEntry> cache;
    private int maxSize;

    private static class FileCacheEntry {
        String content;
        long lastReadTime;
        long lastModifiedTimeAtRead;

        FileCacheEntry(String content, long lastReadTime, long lastModifiedTimeAtRead) {
            this.content = content;
            this.lastReadTime = lastReadTime;
            this.lastModifiedTimeAtRead = lastModifiedTimeAtRead;
        }
    }

    public ClassicIOCacheWithLimit(int maxSize) {
        this.cache = new HashMap<>();
        this.maxSize = maxSize;
    }

    public ClassicIOCacheWithLimit() {
        this(100);
    }

    public String readFile(String filePath) throws IOException {
        File file = new File(filePath);
        
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не найден: " + filePath);
        }
        
        String absolutePath = file.getAbsolutePath();
        long currentModifiedTime = file.lastModified();
        long currentTime = System.currentTimeMillis();

        if (cache.containsKey(absolutePath)) {
            FileCacheEntry cachedEntry = cache.get(absolutePath);
            if (isCacheValid(cachedEntry, currentModifiedTime)) {
                cachedEntry.lastReadTime = currentTime;
                return cachedEntry.content;
            }
        }

        if (cache.size() >= maxSize) {
            removeOldestEntry();
        }

        return updateCache(file, absolutePath, currentModifiedTime);
    }

    private boolean isCacheValid(FileCacheEntry cachedEntry, long currentModifiedTime) {
        return cachedEntry.lastModifiedTimeAtRead == currentModifiedTime;
    }

    private String updateCache(File file, String absolutePath, long currentModifiedTime) throws IOException {
        String content = readFileContent(file);
        long currentTime = System.currentTimeMillis();
        
        FileCacheEntry newEntry = new FileCacheEntry(content, currentTime, currentModifiedTime);
        cache.put(absolutePath, newEntry);
        
        return content;
    }

    private String readFileContent(File file) throws IOException {
        StringBuilder content = new StringBuilder();
        FileReader fileReader = new FileReader(file);
        BufferedReader reader = new BufferedReader(fileReader, 8192);
        
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } finally {
            reader.close();
        }
        
        return content.toString();
    }

    private void removeOldestEntry() {
        String oldestKey = null;
        long oldestTime = Long.MAX_VALUE;
        
        for (Map.Entry<String, FileCacheEntry> entry : cache.entrySet()) {
            if (entry.getValue().lastReadTime < oldestTime) {
                oldestTime = entry.getValue().lastReadTime;
                oldestKey = entry.getKey();
            }
        }
        
        if (oldestKey != null) {
            cache.remove(oldestKey);
        }
    }

    public void invalidate(String filePath) {
        File file = new File(filePath);
        String absolutePath = file.getAbsolutePath();
        cache.remove(absolutePath);
    }

    public void invalidateAll() {
        cache.clear();
    }

    public boolean isCached(String filePath) {
        File file = new File(filePath);
        String absolutePath = file.getAbsolutePath();
        return cache.containsKey(absolutePath);
    }

    public int getCachedFilesCount() {
        return cache.size();
    }

    public long getCacheSizeInMemory() {
        long size = 0;
        for (FileCacheEntry entry : cache.values()) {
            size += entry.content.length() * 2L;
        }
        return size;
    }

    public void printCacheStats() {
        System.out.println("=== Статистика кэша ===");
        System.out.println("Количество файлов: " + getCachedFilesCount());
        System.out.println("Размер в памяти: " + getCacheSizeInMemory() + " байт");
        System.out.println("Максимальный размер: " + maxSize);
        System.out.println("Закэшированные файлы:");
        
        for (Map.Entry<String, FileCacheEntry> entry : cache.entrySet()) {
            String fileName = new File(entry.getKey()).getName();
            int fileSize = entry.getValue().content.length() * 2;
            String lastRead = new Date(entry.getValue().lastReadTime).toString();
            System.out.println("  - " + fileName + " (" + fileSize + " байт, прочитан: " + lastRead + ")");
        }
    }

    public static void main(String[] args) {
        try {
            ClassicIOCacheWithLimit cache = new ClassicIOCacheWithLimit(3);

            File testFile1 = new File("test1.txt");
            File testFile2 = new File("test2.txt");
            File testFile3 = new File("test3.txt");
            File testFile4 = new File("test4.txt");

            FileWriter writer1 = new FileWriter(testFile1);
            writer1.write("Содержимое первого тестового файла");
            writer1.close();

            FileWriter writer2 = new FileWriter(testFile2);
            writer2.write("Содержимое второго тестового файла");
            writer2.close();

            FileWriter writer3 = new FileWriter(testFile3);
            writer3.write("Содержимое третьего тестового файла");
            writer3.close();

            FileWriter writer4 = new FileWriter(testFile4);
            writer4.write("Содержимое четвертого тестового файла");
            writer4.close();

            System.out.println("Первое чтение файла 1 (с диска):");
            String content1 = cache.readFile("test1.txt");
            System.out.println("Прочитано: " + content1.substring(0, Math.min(20, content1.length())) + "...");

            System.out.println("\nВторое чтение файла 1 (из кэша):");
            String content1Cached = cache.readFile("test1.txt");
            System.out.println("Прочитано: " + content1Cached.substring(0, Math.min(20, content1Cached.length())) + "...");

            System.out.println("\nЧтение файла 2 (с диска):");
            cache.readFile("test2.txt");

            System.out.println("\nЧтение файла 3 (с диска):");
            cache.readFile("test3.txt");

            System.out.println("\nКэш перед переполнением:");
            cache.printCacheStats();

            System.out.println("\nЧтение файла 4 (переполнение кэша):");
            cache.readFile("test4.txt");

            System.out.println("\nКэш после переполнения:");
            cache.printCacheStats();

            System.out.println("\nПроверка наличия файла 1 в кэше: " + cache.isCached("test1.txt"));
            System.out.println("Проверка наличия файла 2 в кэше: " + cache.isCached("test2.txt"));

            System.out.println("\nОчистка файла 2 из кэша:");
            cache.invalidate("test2.txt");
            System.out.println("Файл 2 в кэше после очистки: " + cache.isCached("test2.txt"));

            System.out.println("\nПолная очистка кэша:");
            cache.invalidateAll();
            System.out.println("Файлов в кэше после полной очистки: " + cache.getCachedFilesCount());

            testFile1.delete();
            testFile2.delete();
            testFile3.delete();
            testFile4.delete();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}