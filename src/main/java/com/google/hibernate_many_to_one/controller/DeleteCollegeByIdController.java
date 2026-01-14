package com.google.hibernate_many_to_one.controller;

import com.google.hibernate_many_to_one.dao.CollegeStudentDao;

public class DeleteCollegeByIdController {

	public static void main(String[] args) {
		
		new CollegeStudentDao().deleteCollegeById(100);
	}
}
