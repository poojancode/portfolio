package com.tka.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.Blog;

public interface BlogRepository extends JpaRepository<Blog, Integer> {

}
