package com.example.model;

public class Department {
    private String deptCode;
    private String deptName;
    private String orgCode;
    private String zoneCode;
    
    public Department() {}
    
    public Department(String deptCode, String deptName) {
        this.deptCode = deptCode;
        this.deptName = deptName;
    }
    
    public Department(String deptCode, String deptName, String orgCode, String zoneCode) {
        this.deptCode = deptCode;
        this.deptName = deptName;
        this.orgCode = orgCode;
        this.zoneCode = zoneCode;
    }
    
    // Getters and Setters
    public String getDeptCode() {
        return deptCode;
    }
    
    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }
    
    public String getDeptName() {
        return deptName;
    }
    
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    
    public String getOrgCode() {
        return orgCode;
    }
    
    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }
    
    public String getZoneCode() {
        return zoneCode;
    }
    
    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }
    
    @Override
    public String toString() {
        return "Department{" +
                "deptCode='" + deptCode + '\'' +
                ", deptName='" + deptName + '\'' +
                ", orgCode='" + orgCode + '\'' +
                ", zoneCode='" + zoneCode + '\'' +
                '}';
    }
}