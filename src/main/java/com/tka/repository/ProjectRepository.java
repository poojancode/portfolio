package com.tka.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

}
