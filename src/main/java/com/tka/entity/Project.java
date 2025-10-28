package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Project {

	@Id
	private int id;
	private String title;
	private String description;
	private String imageUrl;
	private String link;
	private String technologies;
	
}
