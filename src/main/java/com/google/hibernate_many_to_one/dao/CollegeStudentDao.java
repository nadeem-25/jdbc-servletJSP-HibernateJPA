package com.google.hibernate_many_to_one.dao;

import java.util.List;

import com.google.hibernate_many_to_one.entity.College;
import com.google.hibernate_many_to_one.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class CollegeStudentDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");

	public boolean deleteCollegeById(int collegeId) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		try {
			College college = em.find(College.class, collegeId);

			if (college == null)
				return false;

			et.begin();
			em.remove(college);
			et.commit();

			return true;

		} catch (Exception e) {
			e.printStackTrace();
			et.rollback();
			return false;

		} finally {
			em.close();
		}
	}

	public College saveStudentsAndConnectToCollegeDao(int collegeId, List<Student> students) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		if (students == null || students.isEmpty()) {
			return null;
		}

		try {
			College college = em.find(College.class, collegeId);

			if (college == null) {
				return null;
			}

			et.begin();

			for (Student student : students) {
				student.setCollege(college);
				em.persist(student);
			}

			et.commit();
			return college;

		} catch (Exception e) {
			e.printStackTrace();
			et.rollback();
			return null;
		} finally {
			em.close();
		}
	}

}
