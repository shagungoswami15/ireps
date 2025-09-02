package com.example.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.model.TenderResult;
import com.example.model.SearchCriteria;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

@Repository
public class TenderSearchDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<TenderResult> searchTenders(SearchCriteria criteria) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT a.nit_id, a.oid, ")
           .append("DECODE(a.work_area, 'PT', 'supply', 'WT', 'works', 'LT', 'lease') AS work_area, ")
           .append("tender_type, SUBSTR(tender_description, 1, 50) tender_description, ")
           .append("(SELECT ou_short_name FROM bv1to1.ireps_org_units WHERE ou_short_name IS NOT NULL AND ireps_acct_id = railway_zone) AS zone, ")
           .append("(SELECT ou_name AS value FROM bv1to1.ireps_org_units WHERE ou_type = '4' AND org_code = a.org_code AND ou_code <> '00' AND ou_code = rly_dept) AS dept, ")
           .append("bv1to1.pkg_common.get_deptname(department) AS dept_name, ")
           .append("rly_dept, tender_number, TO_CHAR(tender_opening_date, 'YYYY') year, ")
           .append("TO_CHAR(tender_opening_date, 'MM') month, department, ")
           .append("TO_CHAR(tender_opening_date, 'DD/MM/YYYY') tender_opening_date_n, ")
           .append("NVL(corrected_est_value, estimated_value) AS estimated_value, ")
           .append("bidding_system, bidding_style, global_tender, evaluation_criteria ")
           .append("FROM bv1to1.ireps_tender_header a, bv1to1.ireps_department_master b ")
           .append("WHERE tender_publishing_date BETWEEN TO_DATE('01/01/2010', 'dd/mm/yyyy') AND TO_DATE('01/01/2025', 'dd/mm/yyyy') ")
           .append("AND NVL(corrected_est_value, estimated_value) BETWEEN 1000000000 AND 999999999999999 ");
        
        List<Object> params = new ArrayList<>();
        
        if (criteria.getWorkArea() != null && !criteria.getWorkArea().equals("-1")) {
            sql.append("AND work_area = ? ");
            params.add(criteria.getWorkArea());
        }
        
        sql.append("AND a.department = b.department_id ")
           .append("AND a.org_code = b.org_code ")
           .append("AND a.rly_dept = b.org_subunit_dept ");
        
        if (criteria.getOrganization() != null && !criteria.getOrganization().equals("-1")) {
            sql.append("AND b.org_code = ? ");
            params.add(criteria.getOrganization());
        }
        
        if (criteria.getZone() != null && !criteria.getZone().equals("-1")) {
            sql.append("AND b.org_zone = ? ");
            params.add(criteria.getZone());
        }
        
        if (criteria.getDepartment() != null && !criteria.getDepartment().equals("-1")) {
            sql.append("AND b.org_subunit_dept = ? ");
            params.add(criteria.getDepartment());
        }
        
        if (criteria.getUnit() != null && !criteria.getUnit().equals("-1")) {
            sql.append("AND b.department_id = ? ");
            params.add(criteria.getUnit());
        }
        
        sql.append("AND tender_status NOT IN (0, 5.7) ")
           .append("AND railway_zone != 301 ")
           .append("ORDER BY estimated_value DESC");
        
        return jdbcTemplate.query(sql.toString(), params.toArray(), new TenderResultRowMapper());
    }
    
    private static class TenderResultRowMapper implements RowMapper<TenderResult> {
        @Override
        public TenderResult mapRow(ResultSet rs, int rowNum) throws SQLException {
            TenderResult result = new TenderResult();
            result.setNitId(rs.getString("nit_id"));
            result.setOid(rs.getString("oid"));
            result.setWorkArea(rs.getString("work_area"));
            result.setTenderType(rs.getString("tender_type"));
            result.setTenderDescription(rs.getString("tender_description"));
            result.setZone(rs.getString("zone"));
            result.setDept(rs.getString("dept"));
            result.setDeptName(rs.getString("dept_name"));
            result.setTenderNumber(rs.getString("tender_number"));
            result.setYear(rs.getString("year"));
            result.setMonth(rs.getString("month"));
            result.setDepartment(rs.getString("department"));
            result.setTenderOpeningDate(rs.getString("tender_opening_date_n"));
            result.setEstimatedValue(rs.getDouble("estimated_value"));
            result.setBiddingSystem(rs.getString("bidding_system"));
            result.setBiddingStyle(rs.getString("bidding_style"));
            result.setGlobalTender(rs.getString("global_tender"));
            result.setEvaluationCriteria(rs.getString("evaluation_criteria"));
            return result;
        }
    }
}