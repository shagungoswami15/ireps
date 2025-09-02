package com.example.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.model.Department;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class DepartmentDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<Department> getDepartmentsByOrgAndZone(String orgCode, String zoneCode) {
        String sql = "SELECT DISTINCT ou_code, ou_name " +
                    "FROM bv1to1.ireps_org_units " +
                    "WHERE ou_type=4 AND ou_code <> 00 AND org_code = ? AND org_zone = ?";
        
        return jdbcTemplate.query(sql, new Object[]{orgCode, zoneCode}, new DepartmentRowMapper());
    }
    
    private static class DepartmentRowMapper implements RowMapper<Department> {
        @Override
        public Department mapRow(ResultSet rs, int rowNum) throws SQLException {
            Department dept = new Department();
            dept.setDeptCode(rs.getString("ou_code"));
            dept.setDeptName(rs.getString("ou_name"));
            return dept;
        }
    }
}