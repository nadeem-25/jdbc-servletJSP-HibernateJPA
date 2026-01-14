package com.google.hibernate_many_to_one.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class College {

	@Id
	private int id;
	private String name;
	private String location;
	
	@OneToMany(cascade = {CascadeType.PERSIST},mappedBy = "college",orphanRemoval = true)
	private List<Student> students;
}
