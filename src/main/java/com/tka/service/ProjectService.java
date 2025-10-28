package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Project;
import com.tka.repository.ProjectRepository;

@Service
public class ProjectService {

	@Autowired
	ProjectRepository repository;

	public Project addProject(Project project) {

		Project project1 = repository.save(project);
		return project1;

	}

	public List<Project> getAllProject(Project project) {

		List<Project> allProject = repository.findAll();
		return allProject;
	}

	public String deleteProjectById(int id) {

		if (!repository.existsById(id)) {
			throw new RuntimeException("project not found with id" + id);
		} else {
			repository.deleteById(id);
		}

		return "project deleted successfully";
	}

	public Project updateProject(int id, Project project) {
			
		Project project1 = repository.findById(id)
		.orElseThrow(()-> new RuntimeException("Project not found with id"+id));
		
		project1.setTitle(project.getTitle());
		project1.setDescription(project.getDescription());
		project1.setImageUrl(project.getImageUrl());
		project1.setLink(project.getLink());
		project1.setTechnologies(project.getTechnologies());
		
		return repository.save(project1);
	}
}
