package com.example.instagram_v1.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.instagram_v1.modal.FeedItem;

public interface FeedItemRepository extends JpaRepository<FeedItem, Long> {
    List<FeedItem> findByFeedOwnerIdOrderByCreatedAtDesc(Long ownerId);
    
    
}