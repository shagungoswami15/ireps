package com.example.model;

public class Zone {
    private String zoneCode;
    private String zoneName;
    private String orgCode;
    
    public Zone() {}
    
    public Zone(String zoneCode, String zoneName) {
        this.zoneCode = zoneCode;
        this.zoneName = zoneName;
    }
    
    public Zone(String zoneCode, String zoneName, String orgCode) {
        this.zoneCode = zoneCode;
        this.zoneName = zoneName;
        this.orgCode = orgCode;
    }
    
    // Getters and Setters
    public String getZoneCode() {
        return zoneCode;
    }
    
    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }
    
    public String getZoneName() {
        return zoneName;
    }
    
    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }
    
    public String getOrgCode() {
        return orgCode;
    }
    
    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }
    
    @Override
    public String toString() {
        return "Zone{" +
                "zoneCode='" + zoneCode + '\'' +
                ", zoneName='" + zoneName + '\'' +
                ", orgCode='" + orgCode + '\'' +
                '}';
    }
}