package com.example.instagram_v1.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="follows")
public class Follow {

	
	    @Id 
	    @GeneratedValue
	    private Long id;
	    private Long followerId;
	    private Long followeeId;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getFollowerId() {
			return followerId;
		}
		public void setFollowerId(Long followerId) {
			this.followerId = followerId;
		}
		public Long getFolloweeId() {
			return followeeId;
		}
		public void setFolloweeId(Long followeeId) {
			this.followeeId = followeeId;
		}
		public Follow() {
			super();
		}
		public Follow(Long id, Long followerId, Long followeeId) {
			super();
			this.id = id;
			this.followerId = followerId;
			this.followeeId = followeeId;
		}
	    
	    
}
