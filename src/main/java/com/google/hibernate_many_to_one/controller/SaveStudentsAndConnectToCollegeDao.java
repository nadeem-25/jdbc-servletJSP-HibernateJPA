package com.google.hibernate_many_to_one.controller;

import java.util.ArrayList;
import java.util.List;

import com.google.hibernate_many_to_one.dao.CollegeStudentDao;
import com.google.hibernate_many_to_one.entity.Student;

public class SaveStudentsAndConnectToCollegeDao {

	public static void main(String[] args) {

		Student student1 = new Student();
		student1.setId(9);
		student1.setName("pari");
		student1.setLocation("bodhgaya");

		Student student2 = new Student();
		student2.setId(10);
		student2.setName("ramesh"); 
		student2.setLocation("phulwar"); 

		List<Student> students = new ArrayList<>();
		students.add(student1);
		students.add(student2);

		new CollegeStudentDao().saveStudentsAndConnectToCollegeDao(100, students);
	}
}
