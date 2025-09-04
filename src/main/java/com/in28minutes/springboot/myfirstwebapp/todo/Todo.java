package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;


//We must use the @Entity annotation here because it allows us to map the todo bean to a database table
@Entity//we change the name of the table from here aswell by doing (name=TodoABC)
public class Todo {
	
	public Todo(){
		//Default Constructor
	}

	// Constructor
	public Todo(int id, String username, String description, LocalDate targetDate, boolean done) {
		super();
		Id = id;
		this.username = username;
		this.description = description;
		this.targetDate = targetDate;
		this.done = done;
	}

	
	@Id//HERE WE ARE DEFING ID => PRIMARY KEY FOR THE TABLE 
	@GeneratedValue //tells JPA to automatically generate the value of the ID when a new row is added 
	private int Id;
	
	//we cn also change names of columns using the @Column(name=name) annotation
	private String username;
	
	@Size(min=5, message="Enter atleast 5 characters")//This is a validation that validates the description should be at least 5 characters long. If it is not that long then we get the message.
	private String description;
	private LocalDate targetDate;
	private boolean done;

	// Getters and Setters
	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(LocalDate targetDate) {
		this.targetDate = targetDate;
	}

	public boolean isDone() {
		return done;
	}

	public void setDone(boolean done) {
		this.done = done;
	}

	//toString Method;
	@Override
	public String toString() {
		return "Todo [Id=" + Id + ", username=" + username + ", description=" + description + ", targetDate="
				+ targetDate + ", done=" + done + "]";
	}

}
