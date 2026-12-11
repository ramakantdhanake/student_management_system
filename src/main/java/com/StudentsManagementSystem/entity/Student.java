package com.StudentsManagementSystem.entity;

/**
 * @author Ramakant Dhanake
 */
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
Table Mapping: The class maps to a database table using @Entity and @Table(name = "table_name").
Primary Key: Every entity must have a unique identifier (Primary Key), marked with @Id.
State Persistence: The member variables (fields) inside the class represent the table columns (e.g., firstName, email).
Requirements: Hibernate/JPA requires entities to have a no-argument (default) constructor and getter/setter methods.
*/
@Entity
@Table(name="students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Column(name = "first_name")
	private String firstName;

	@Column(name = "last_name")
	private String lastName;

	private String email;

	public Student(int id, String firstName, String lastName, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	// 	Hibernate requires an empty constructor (public Student() {}) 
	//	to create an object by fetching data from the database.
	public Student() {}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	

}
