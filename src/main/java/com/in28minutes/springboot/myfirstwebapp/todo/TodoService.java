package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

//We must annotate with this because we want spring to manage
//“This class is a service, which means it contains business logic (the core actions of your app). Please manage it for me.”
//Spring will automatically detect the class and create an object (bean) for it.

//WE MUST IMPLEMENT ALL THE LOGIC FOR THE METHODS WE MAKE IN THIS FILE

@Service
public class TodoService {

	private static List<Todo> todos = new ArrayList<>();

	public static int todosCount = 0;

	static {
		
		todos.add(new Todo(++todosCount, "Shivansh", "Learn Spring Boot", LocalDate.now().plusMonths(3), false));
		todos.add(new Todo(++todosCount, "Shivansh", "Graduate College", LocalDate.now().plusYears(1), false));
		todos.add(new Todo(++todosCount, "Shivansh", "Get Masters Degree", LocalDate.now().plusYears(2), false));
		todos.add(new Todo(++todosCount, "Shivansh", "Win FNCS", LocalDate.now().plusYears(3), false));

	}

	//This method looks through a list of todos and returns only the ones that belong to a specific user, 
	//matching by username (ignoring capital letters).
	public List<Todo> findByUsername(String username) {
		Predicate<? super Todo> predicate = todo -> todo.getUsername().equalsIgnoreCase(username);

		return todos.stream().filter(predicate).toList();

	}

	public Todo addTodo(String username, String description, LocalDate targetDate, boolean done) {

		Todo todo = new Todo(++todosCount, username, description, targetDate, done);
		todos.add(todo);
		return todo;

	}

	public void deleteById(int id) {
		// todo.getID() == id;
		// then delete the todo
		// We will achive this b using a lamda function like below

		// Predicate<? super Todo> is a functional interface that checks whether
		// something is true or false for an object.
		// ? super Todo ka matlab hai: “Predicate kisi bhi class pe kaam kare jo Todo
		// hai ya Todo ki parent class hai.”
		Predicate<? super Todo> predicate = todo -> todo.getId() == id;
		todos.removeIf(predicate);

	}

	public Todo findById(int id) {
		Predicate<? super Todo> predicate = todo -> todo.getId() == id;
		Todo todo = todos.stream().filter(predicate).findFirst().get();// the .stream() method turns the list into a
																		// stream on which we can then apply other
																		// methods like filter and all the stuff used
																		// here.
		return todo;
	}

	public void updateTodo(@Valid Todo todo) {
		deleteById(todo.getId());// Since we are updating a todo, firstly we are deleting the previous one using
									// the deleteById() method
		todos.add(todo);// After deleting the todo we are then creating a new one

	}

}
