package com.in28minutes.springboot.myfirstwebapp.todo;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TodoResource {
	
	private TodoService todoService;
	private TodoRepository todoRepository;
	
	public TodoResource(TodoService todoService, TodoRepository todoRepository) {
		this.todoService=todoService;
		this.todoRepository = todoRepository;
	}
	
	
	@GetMapping(path = "/users/{username}/todos")
	public List<Todo> retriveTodos(@PathVariable String username) {
		return todoRepository.findByUsername(username);
		
	}
	
	
	@GetMapping(path = "/users/{username}/todos/{id}")
	public Optional<Todo> retriveTodo(@PathVariable String username, @PathVariable int id ) {
		return todoRepository.findById(id);
		
	}
	
	
	@DeleteMapping(path = "/users/{username}/todos/{id}")
	public ResponseEntity<Void> deleteTodo(@PathVariable String username, @PathVariable int id ) {
		todoRepository.deleteById(id);;
		return ResponseEntity.noContent().build();
		
	}
	
	
	@PutMapping(path = "/users/{username}/todos/{id}")
	public Todo updateTodo(@PathVariable String username, @PathVariable int id, @RequestBody Todo todo ) {
		todoService.updateTodo(todo);
		return todo;
		
	}
	
	
	@PostMapping(path = "/users/{username}/todos")
	public Todo createTodo(@PathVariable String username, @RequestBody Todo todo ) {
		Todo createdTodo = todoService.addTodo(username, todo.getDescription(), todo.getTargetDate(), todo.isDone());
		return createdTodo;
		
	}

}
