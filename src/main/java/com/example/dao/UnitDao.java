package com.example.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.model.Unit;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UnitDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<Unit> getUnitsByZoneAndDept(String zoneCode, String deptCode) {
        String sql = "SELECT DISTINCT department_id, department_name " +
                    "FROM bv1to1.ireps_department_master " +
                    "WHERE org_zone = ? AND org_subunit_dept = ?";
        
        return jdbcTemplate.query(sql, new Object[]{zoneCode, deptCode}, new UnitRowMapper());
    }
    
    private static class UnitRowMapper implements RowMapper<Unit> {
        @Override
        public Unit mapRow(ResultSet rs, int rowNum) throws SQLException {
            Unit unit = new Unit();
            unit.setUnitCode(rs.getString("department_id"));
            unit.setUnitName(rs.getString("department_name"));
            return unit;
        }
    }
}