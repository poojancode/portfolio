package com.tka.entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Contact {

	@Id
	 private int id;

	    private String name;
	    private String email;
	    private Long mobile_No;

	    private LocalDateTime createdAt = LocalDateTime.now();


	
}
