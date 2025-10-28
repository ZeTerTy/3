package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    private int id;        
    private int price;    
    private String ip;     
    
    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }
    
    public abstract String getDeviceType();
    
    public int getId() { return id; }
    public int getPrice() { return price; }
    public String getIp() { return ip; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Device device = (Device) obj;
        return id == device.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
