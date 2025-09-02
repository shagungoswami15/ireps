package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.example.dao.*;
import com.example.model.*;

import java.util.List;

@Controller
public class TenderSearchController {
    
    @Autowired
    private OrganizationDao organizationDao;
    
    @Autowired
    private ZoneDao zoneDao;
    
    @Autowired
    private DepartmentDao departmentDao;
    
    @Autowired
    private UnitDao unitDao;
    
    @Autowired
    private TenderSearchDao tenderSearchDao;
    
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String showTenderSearchPage(Model model) {
        List<Organization> organizations = organizationDao.getAllOrganizations();
        model.addAttribute("organizations", organizations);
        model.addAttribute("searchCriteria", new SearchCriteria());
        return "tender-search";
    }
    
    @RequestMapping(value = "/getZones", method = RequestMethod.POST)
    @ResponseBody
    public String getZones(@RequestParam String organization) {
        List<Zone> zones = zoneDao.getZonesByOrganization(organization);
        StringBuilder response = new StringBuilder();
        
        for (Zone zone : zones) {
            response.append(zone.getZoneName()).append("^").append(zone.getZoneCode()).append("^");
        }
        
        return response.toString();
    }
    
    @RequestMapping(value = "/getDepartments", method = RequestMethod.POST)
    @ResponseBody
    public String getDepartments(@RequestParam String organization, @RequestParam String zone) {
        List<Department> departments = departmentDao.getDepartmentsByOrgAndZone(organization, zone);
        StringBuilder response = new StringBuilder();
        
        for (Department dept : departments) {
            response.append(dept.getDeptName()).append("^").append(dept.getDeptCode()).append("^");
        }
        
        return response.toString();
    }
    
    @RequestMapping(value = "/getUnits", method = RequestMethod.POST)
    @ResponseBody
    public String getUnits(@RequestParam String zone, @RequestParam String department) {
        List<Unit> units = unitDao.getUnitsByZoneAndDept(zone, department);
        StringBuilder response = new StringBuilder();
        
        for (Unit unit : units) {
            response.append(unit.getUnitName()).append("^").append(unit.getUnitCode()).append("^");
        }
        
        return response.toString();
    }
    
    @RequestMapping(value = "/searchTenders", method = RequestMethod.POST)
    public String searchTenders(@ModelAttribute SearchCriteria searchCriteria, Model model) {
        List<TenderResult> tenderResults = tenderSearchDao.searchTenders(searchCriteria);
        
        // Reload organizations for dropdown
        List<Organization> organizations = organizationDao.getAllOrganizations();
        model.addAttribute("organizations", organizations);
        model.addAttribute("searchCriteria", searchCriteria);
        model.addAttribute("tenderResults", tenderResults);
        model.addAttribute("resultCount", tenderResults.size());
        
        return "tender-search";
    }
}