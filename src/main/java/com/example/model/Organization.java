package com.example.model;

public class Organization {
    private String orgCode;
    private String orgName;
    
    public Organization() {}
    
    public Organization(String orgCode, String orgName) {
        this.orgCode = orgCode;
        this.orgName = orgName;
    }
    
    // Getters and Setters
    public String getOrgCode() {
        return orgCode;
    }
    
    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }
    
    public String getOrgName() {
        return orgName;
    }
    
    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }
    
    @Override
    public String toString() {
        return "Organization{" +
                "orgCode='" + orgCode + '\'' +
                ", orgName='" + orgName + '\'' +
                '}';
    }
}