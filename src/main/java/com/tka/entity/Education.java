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
public class Education {

	@Id
	private int id;

    private String degree;
    private String institution;
    private int startYear;
    private int endYear;
    private String description;
}
