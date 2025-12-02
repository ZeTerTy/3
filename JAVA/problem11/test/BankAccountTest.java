import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

import java.io.StringReader;

class BankAccountTest {
    private BankAccount account;
    
    @BeforeEach
    void setUp() {
        account = new BankAccount("123456789", 1000.0);
    }
    
    @Test
    void testGetBalance() {
        assertEquals(1000.0, account.getBalance());
    }
    
    @Test
    void testGetAccountNumber() {
        assertEquals("123456789", account.getAccountNumber());
    }
    
    @Test
    void testIsActive() {
        assertTrue(account.isActive());
    }
    
    @Test
    void testCalculateMonthlyInterest_ActiveAccount() {
        double interest = account.calculateMonthlyInterest(12.0);
        assertEquals(10.0, interest, 0.001);
    }
    
    @Test
    void testCalculateMonthlyInterest_InactiveAccount() {
        account.deactivate();
        double interest = account.calculateMonthlyInterest(12.0);
        assertEquals(0.0, interest, 0.001);
    }
    
    @Test
    void testCalculateMonthlyInterest_DifferentRates() {
        double interest1 = account.calculateMonthlyInterest(6.0);
        assertEquals(5.0, interest1, 0.001);
        
        double interest2 = account.calculateMonthlyInterest(24.0);
        assertEquals(20.0, interest2, 0.001);
    }
    
    @Test
    void testConstructor_NullAccountNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount(null, 1000.0);
        });
    }
    
    @Test
    void testConstructor_NegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new BankAccount("123", -100.0);
        });
    }
    
    @Test
    void testDeposit_InactiveAccount() {
        account.deactivate();
        assertThrows(IllegalStateException.class, () -> {
            account.deposit(500.0);
        });
    }
    
    @Test
    void testDeposit_NegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-100.0);
        });
    }
    
    @Test
    void testWithdraw_InsufficientFunds() {
        assertThrows(InsufficientFundsException.class, () -> {
            account.withdraw(2000.0);
        });
    }
    
    @Test
    void testWithdraw_InvalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-100.0);
        });
    }
    
    @Test
    void testTransfer_NullTargetAccount() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.transfer(null, 100.0);
        });
    }
    
    @Test
    void testTransfer_InactiveTargetAccount() {
        BankAccount targetAccount = new BankAccount("987654321", 500.0);
        targetAccount.deactivate();
        assertThrows(IllegalStateException.class, () -> {
            account.transfer(targetAccount, 100.0);
        });
    }
    
    @Test
    void testDeposit_ValidParameters() {
        assertDoesNotThrow(() -> {
            account.deposit(500.0);
        });
    }
    
    @Test
    void testWithdraw_ValidParameters() {
        assertDoesNotThrow(() -> {
            account.withdraw(500.0);
        });
    }
    
    @Test
    void testTransfer_ValidParameters() {
        BankAccount targetAccount = new BankAccount("987654321", 500.0);
        assertDoesNotThrow(() -> {
            account.transfer(targetAccount, 100.0);
        });
    }
    
    @Test
    void testCalculateMonthlyInterest_PositiveRate() {
        assertDoesNotThrow(() -> {
            account.calculateMonthlyInterest(5.0);
        });
    }
    
    @Test
    void testReadFromReader_ValidData() throws IOException {
        String data = "999888777,2500.0,true";
        StringReader reader = new StringReader(data);
        BankAccount readAccount = BankAccount.readFromReader(reader);
        
        assertEquals("999888777", readAccount.getAccountNumber());
        assertEquals(2500.0, readAccount.getBalance());
        assertTrue(readAccount.isActive());
    }
    
    @Test
    void testReadFromReader_InactiveAccount() throws IOException {
        String data = "999888777,2500.0,false";
        StringReader reader = new StringReader(data);
        BankAccount readAccount = BankAccount.readFromReader(reader);
        
        assertFalse(readAccount.isActive());
    }
    
    @Test
    void testReadFromReader_InvalidFormat() {
        String data = "invalid,data";
        StringReader reader = new StringReader(data);
        
        assertThrows(IOException.class, () -> {
            BankAccount.readFromReader(reader);
        });
    }
    
    @Test
    void testReadFromReader_EmptyData() {
        String data = "";
        StringReader reader = new StringReader(data);
        
        assertThrows(IOException.class, () -> {
            BankAccount.readFromReader(reader);
        });
    }
}