package com.example.instagram_v1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.instagram_v1.modal.FeedItem;
import com.example.instagram_v1.modal.Follow;
import com.example.instagram_v1.modal.Post;
import com.example.instagram_v1.repo.FeedItemRepository;
import com.example.instagram_v1.repo.FollowRepository;

@Service
public class FeedPushService {

	@Autowired
	private FollowRepository followRepository;
	
	@Autowired
	private FeedItemRepository feedItemRepository;
	
	public void distributePost(Post post) {
		
		List<Follow> followers = followRepository.findByFollowerId(post.getUserId());
		
		for(Follow f: followers) {
			
			FeedItem feedItem = new FeedItem();
			
			feedItem.setFeedOwnerId(f.getFollowerId());
			feedItem.setPostId(post.getId());
			feedItem.setContent(post.getContent());
			feedItem.setCreatedAt(post.getCreatedAt());
			feedItemRepository.save(feedItem);
	            
		}
	}
}
