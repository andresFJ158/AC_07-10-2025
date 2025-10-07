package com.example.sensores;

public class SensorInfo {

    private String name;
    private String type;
    private String vendor;
    private float maxRange;
    private float range;

    public SensorInfo(String name, String type, String vendor, float maxRange, float range) {
        this.name = name;
        this.type = type;
        this.vendor = vendor;
        this.maxRange = maxRange;
        this.range = range;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getVendor() {
        return vendor;
    }

    public float getMaxRange() {
        return maxRange;
    }

    public float getRange() {
        return range;
    }
}
