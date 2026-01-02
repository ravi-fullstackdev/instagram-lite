package com.example.instagram_v1.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.instagram_v1.modal.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByUserIdInOrderByCreatedAtDesc(List<Long> userIds);
    
    
}