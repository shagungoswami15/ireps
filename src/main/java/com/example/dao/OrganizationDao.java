package com.example.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import com.example.model.Organization;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class OrganizationDao {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    public List<Organization> getAllOrganizations() {
        String sql = "SELECT DISTINCT ou_name AS VALUE, org_code AS INT_CODE " +
                    "FROM bv1to1.IREPS_ORG_UNITS " +
                    "WHERE ou_type=1 AND ou_code <> 00 " +
                    "ORDER BY ORG_CODE";
        
        return jdbcTemplate.query(sql, new OrganizationRowMapper());
    }
    
    private static class OrganizationRowMapper implements RowMapper<Organization> {
        @Override
        public Organization mapRow(ResultSet rs, int rowNum) throws SQLException {
            Organization org = new Organization();
            org.setOrgCode(rs.getString("INT_CODE"));
            org.setOrgName(rs.getString("VALUE"));
            return org;
        }
    }
}