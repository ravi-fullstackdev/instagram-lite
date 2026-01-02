package com.example.instagram_v1.modal;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="feed_items")
public class FeedItem {
    @Id
    @GeneratedValue
    private Long id;
    private Long feedOwnerId;
    private Long postId;
    private String content;
    private Instant createdAt;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getFeedOwnerId() {
		return feedOwnerId;
	}
	public void setFeedOwnerId(Long feedOwnerId) {
		this.feedOwnerId = feedOwnerId;
	}
	public Long getPostId() {
		return postId;
	}
	public void setPostId(Long postId) {
		this.postId = postId;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	public FeedItem() {
		super();
	}
	public FeedItem(Long id, Long feedOwnerId, Long postId, String content, Instant createdAt) {
		super();
		this.id = id;
		this.feedOwnerId = feedOwnerId;
		this.postId = postId;
		this.content = content;
		this.createdAt = createdAt;
	}
    
    
    
}