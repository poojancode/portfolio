package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Blog;
import com.tka.repository.BlogRepository;

@Service
public class BlogService {

	@Autowired
	private BlogRepository repository;

	public Blog createBlog(Blog blog) {

		Blog saveBlog = repository.save(blog);
		return saveBlog;
	}

	public List<Blog> getAllBlog() {

		List<Blog> allBlog = repository.findAll();
		return allBlog;
	}

	public String deleteBlog(int id) {

		if (!repository.existsById(id)) {
			// throw new RuntimeException("id is not exist");

			return "id not found";
		} else {
			repository.deleteById(id);
		}
		return "delete blog successfully";
	}

	public Blog updateBlog(int id, Blog updateBlog) {
		
		Optional<Blog> byId = repository.findById(id);
		
		if(byId.isPresent()) {
			Blog blog = byId.get();
			
			blog.setTitle(updateBlog.getTitle());
			blog.setContent(updateBlog.getContent());
			blog.setAuthor(updateBlog.getAuthor());
			blog.setCreatedDate(updateBlog.getCreatedDate());
			
			Blog updated = repository.save(blog);
			return updated;
		}else {
			throw new RuntimeException("blog not found");
		}
	}
}
