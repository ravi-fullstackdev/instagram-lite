package com.example.instagram_v1.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.instagram_v1.modal.Follow;

public interface FollowRepository extends JpaRepository<Follow, Long> {
    List<Follow> findByFollowerId(Long followerId);
    List<Follow> findByFolloweeId(Long followeeId);
    
    
}