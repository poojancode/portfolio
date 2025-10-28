package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Skill;
import com.tka.repository.SkillRepository;

@Service
public class SkillService {

	@Autowired
	SkillRepository repository;

	public Skill addSkill(Skill skill) {
		Skill save = repository.save(skill);
		return save;
	}

	public List<Skill> getAllSkill() {
		List<Skill> getAll = repository.findAll();
		return getAll;
	}

	public String deleteSkill(int id) {
		if (!repository.existsById(id)) {
			throw new RuntimeException("skill not found existing id" + id);
		} else {
			repository.deleteById(id);
			return "Skill deleted Successfully";
		}
	}

	public Skill updateSkill(int id, Skill updateSkill) {
		Optional<Skill> byId = repository.findById(id);
		
		if(byId.isPresent()) {
			Skill skill2 = byId.get();
			
			skill2.setName(updateSkill.getName());
			skill2.setLevel(updateSkill.getLevel());
			
			Skill update = repository.save(skill2);
			return update;
		}else {
			throw new RuntimeException("Skill not update");
		}
	}
}
