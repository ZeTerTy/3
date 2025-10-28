package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected String manufacturer;
    protected double price;
    protected String serialNumber;
    
    public Device(String manufacturer, double price, String serialNumber) {
        this.manufacturer = manufacturer;
        this.price = price;
        this.serialNumber = serialNumber;
    }
    
    public abstract void getInfo();
    
    @Override
    public void print() {
        System.out.println("Device: " + manufacturer + ", Price: " + price);
    }
    
    public String getManufacturer() { return manufacturer; }
    public double getPrice() { return price; }
    public String getSerialNumber() { return serialNumber; }
}
