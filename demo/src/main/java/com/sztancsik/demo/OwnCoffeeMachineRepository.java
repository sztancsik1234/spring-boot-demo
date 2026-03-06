package com.sztancsik.demo;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;

// @Repository
public class OwnCoffeeMachineRepository {

    private final JdbcTemplate jdbcTemplate;

    public OwnCoffeeMachineRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // CREATE
    public int post(Fix fix) {
        String sql = "INSERT INTO fix(id, servicer, model, start_date, end_date, work_hours) VALUES (?, ?, ?, ?, ?, ?);";
        return jdbcTemplate.update(sql, fix.id, fix.servicer, fix.model, fix.start_date, fix.end_date, fix.work_hours);
    }

//    // READ
//    public List<Fix> get() {
//        String sql = "SELECT * FROM fix";
//        return jdbcTemplate.query(sql, (rs, rowNum) ->
//                new Fix(
//                    rs.getLong("id"),
//                    rs.getString("servicer"),
//                    rs.getString("model"),
//                    rs.getDate("start_date"),
//                    rs.getDate("end_date"),
//                    rs.getInt("work_hours")
//                )
//        );
//    }
//    
//    public Fix findById(Long id) {
//        String sql = "SELECT * FROM fix WHERE id = ?";
//        
//        if (id == null) throw new RuntimeException("asked id is null");
//        
//        return jdbcTemplate.queryForObject(
//                sql,
//                (rs, rowNum) ->
//                	new Fix(
//                        rs.getLong("id"),
//                        rs.getString("servicer"),
//                        rs.getString("model"),
//                        rs.getDate("start_date"),
//                        rs.getDate("end_date"),
//                        rs.getInt("work_hours")
//                	),
//                id
//        );
//    }


    // DELETE
    public int delete(Long id) {
        String sql = "DELETE FROM fix WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}
