package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Education;
import com.tka.repository.EducationRepository;

@Repository
public class EducationService {

	@Autowired
	EducationRepository repository;

	public Education addEducation(Education education) {
	Education saveData = repository.save(education);
		return saveData;
	}

	
	public String deleteEducation(int id) {
		if (repository.existsById(id)) {
			repository.deleteById(id);
		} else {
			throw new RuntimeException("id is not exist in this repository");
		}
		return "deleted successfully";
	}

	
	public List<Education> getEducation() {
		List<Education> equcation = repository.findAll();
		return equcation;
	}

	
	
	public Education updateEducation(int id, Education updateEducation) {
		Optional<Education> byId = repository.findById(id);

		if (byId.isPresent()) {
			Education education = byId.get();
			education.setDegree(updateEducation.getDegree());
			education.setInstitution(updateEducation.getInstitution());
			education.setStartYear(updateEducation.getStartYear());
			education.setEndYear(updateEducation.getEndYear());
			education.setDescription(updateEducation.getDescription());
			
			 Education update = repository.save(education);
			 return update;
			
		}else {
			throw new RuntimeException("Education not found with id");
		}
		

	}
}
