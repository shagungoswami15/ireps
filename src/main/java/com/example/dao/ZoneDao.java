package com.example.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.model.Zone;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ZoneDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<Zone> getZonesByOrganization(String orgCode) {
        String sql = "SELECT DISTINCT ou_code, ou_name " +
                    "FROM bv1to1.ireps_org_units " +
                    "WHERE ou_type=2 AND ou_code <> 00 AND org_code = ?";
        
        return jdbcTemplate.query(sql, new Object[]{orgCode}, new ZoneRowMapper());
    }
    
    private static class ZoneRowMapper implements RowMapper<Zone> {
        @Override
        public Zone mapRow(ResultSet rs, int rowNum) throws SQLException {
            Zone zone = new Zone();
            zone.setZoneCode(rs.getString("ou_code"));
            zone.setZoneName(rs.getString("ou_name"));
            return zone;
        }
    }
}