package com.tka.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.entity.Contact;
import com.tka.repository.ContactRepository;

@Service
public class ContactService {

	@Autowired
	ContactRepository repository;

	public Contact saveUserData(Contact contact) {
		Contact contact1 = repository.save(contact);
		return contact1;
	}

	public String deleteUser(int id) {
		if(!repository.existsById(id)) {
			throw new RuntimeException("user not found");
		}else {
			repository.deleteById(id);
		}
		
		return "deleted successfully";
	}
	
      public List<Contact> getAllContact(){
		List<Contact> all = repository.findAll();
		return all;
	}
      
      public Contact updateContact(int id, Contact updateContact) {
  		Optional<Contact> findById = repository.findById(id);
  		
  		if(findById.isPresent()) {
  			Contact contact = findById.get();
  			contact.setName(updateContact.getName());
  			contact.setEmail(updateContact.getEmail());
  			contact.setMobile_No(updateContact.getMobile_No());
  			contact.setCreatedAt(updateContact.getCreatedAt());
  			
  			Contact update = repository.save(contact);
  			return update;
  		}else {
  			throw new RuntimeException("Contact not found with id"+id);
  		}
  		
  		
  	}
}
