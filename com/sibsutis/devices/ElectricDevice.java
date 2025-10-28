package com.sibsutis.devices;

public abstract class ElectricDevice extends Device {
    protected int powerConsumption;
    protected int batteryCapacity;
    
    public ElectricDevice(String manufacturer, double price, String serialNumber, 
                         int powerConsumption, int batteryCapacity) {
        super(manufacturer, price, serialNumber);
        this.powerConsumption = powerConsumption;
        this.batteryCapacity = batteryCapacity;
    }
    
    public int getPowerConsumption() { return powerConsumption; }
    public int getBatteryCapacity() { return batteryCapacity; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ElectricDevice that = (ElectricDevice) obj;
        return serialNumber.equals(that.serialNumber);
    }
    
    @Override
    public int hashCode() {
        return serialNumber.hashCode();
    }
}
