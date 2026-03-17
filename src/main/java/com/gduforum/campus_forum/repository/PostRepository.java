package com.gduforum.campus_forum.repository;

import com.gduforum.campus_forum.entity.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PostRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int save(Post post){
        String sql = "INSERT INTO post (user_id,title,content,category) VALUES(?,?,?,?)";

        return jdbcTemplate.update(sql,
                post.getUserId(),
                post.getTitle(),
                post.getContent(),
                post.getCategory() != null ? post.getCategory():1);
    }

    public Post findById(Integer id){
        String sql = "SELECT * FROM post WHERE id=?";

        try {
            return jdbcTemplate.queryForObject(sql,new BeanPropertyRowMapper<>(Post.class),id);
        } catch (DataAccessException e) {
            return null;
        }
    }
    //时间倒序查询
    public List<Post> findAll(){
        String sql ="SELECT * FROM post ORDER BY create_time DESC";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Post.class));
    }

    public int increaseViewCount(Integer id){
        String sql = "update post SET view_count = view_count + 1 WHERE id = ?";
        return jdbcTemplate.update(sql,id);
    }
}
