package com.example.model;

public class Unit {
    private String unitCode;
    private String unitName;
    private String deptCode;
    private String zoneCode;
    private String orgCode;
    
    public Unit() {}
    
    public Unit(String unitCode, String unitName) {
        this.unitCode = unitCode;
        this.unitName = unitName;
    }
    
    public Unit(String unitCode, String unitName, String deptCode, String zoneCode, String orgCode) {
        this.unitCode = unitCode;
        this.unitName = unitName;
        this.deptCode = deptCode;
        this.zoneCode = zoneCode;
        this.orgCode = orgCode;
    }
    
    // Getters and Setters
    public String getUnitCode() {
        return unitCode;
    }
    
    public void setUnitCode(String unitCode) {
        this.unitCode = unitCode;
    }
    
    public String getUnitName() {
        return unitName;
    }
    
    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }
    
    public String getDeptCode() {
        return deptCode;
    }
    
    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }
    
    public String getZoneCode() {
        return zoneCode;
    }
    
    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }
    
    public String getOrgCode() {
        return orgCode;
    }
    
    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }
    
    @Override
    public String toString() {
        return "Unit{" +
                "unitCode='" + unitCode + '\'' +
                ", unitName='" + unitName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", zoneCode='" + zoneCode + '\'' +
                ", orgCode='" + orgCode + '\'' +
                '}';
    }
}