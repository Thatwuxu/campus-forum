package com.gduforum.campus_forum.repository;


import com.gduforum.campus_forum.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.rmi.server.UID;
import java.util.List;

@Repository
public class UserRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    //通过用户名查询
    public User findByUsername( String username){
        String sql = "SELECT * FROM user WHERE username = ?";
        try {
            return jdbcTemplate.queryForObject(sql,new BeanPropertyRowMapper<>(User.class),username);
        } catch (DataAccessException e) {
            return null;
        }
    }

    //通过邮箱查询

    public User findByEmail(String email){
        String sql = "SELECT * FROM user WHERE email=?";
        try {
            return jdbcTemplate.queryForObject(sql,new BeanPropertyRowMapper<>(User.class),email);
        } catch (DataAccessException e) {
            return null;
        }
    }

    //插入新用户

    public int save(User user){
        String sql = "INSERT INTO user (username,password,email,student_id,avatar,role) VALUES(?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getEmail(),
                user.getStudentId(),
                user.getAvatar(),
                user.getRole() != null?user.getRole():1);
    }

    //根据id查询用户

    public User findById(Integer id){
        String sql = "SELECT * FROM user WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class),id);
        } catch (DataAccessException e) {
            return null;
        }
    }

    //查询所有用户
    public List<User> findAll(){
        String sql = "SELECT * FROM user";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(User.class));
    }

    //更新用户信息（修改密码/头像等)
    public int update(User user){
        String sql = "UPDATE user Set username=?,password=?,email=?,student_id=?,avatar=?,role=? WHERE id=?";
        return jdbcTemplate.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getEmail(),
                user.getStudentId(),
                user.getAvatar(),
                user.getRole(),
                user.getId());
    }

    //根据id删除用户
    public int deleteById(Integer id){
        String sql = "DELETE FROM user WHERE id =?";
        return jdbcTemplate.update(sql,id);
    }
}
