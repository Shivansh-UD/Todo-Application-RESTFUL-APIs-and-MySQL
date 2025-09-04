package com.in28minutes.springboot.myfirstwebapp.todo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

//A Spring Data interface that gives you ready-made database methods like:
//1. save() – to add or update something
//2. findById() – to get one item by ID
//3. findAll() – to get all items
//4. deleteById() – to delete an item by ID

public interface TodoRepository extends JpaRepository<Todo, Integer>{
	public List<Todo> findByUsername(String username);

}
