package com.in28minutes.springboot.myfirstwebapp.todo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class TodoControllerJpa {
	
	//This is how we use the a service in this class
	
	// 1. instansiate the service first 
	
	
	private TodoRepository todoRepository;
	
	
	// 2. Generate a construtor for the above class/service [AUTOWIRING] (to know why we do this look at the comments on the LoginController.java file)
	public TodoControllerJpa(TodoRepository todoRepository) {
		super();
		this.todoRepository=todoRepository;
	}
	
	



	//URL we will use to acces the website is "list-todos" for now
	@RequestMapping("list-todos")
	public String listAllTodos(ModelMap model) {
		String username = getLoggedInUsername(model);
		// 3. now we can use the service and call any methods we have created in the service
		List<Todo> todos = todoRepository.findByUsername(username);
		
		// 4. put it in the model and then go over to the jsp and we can start using it. here we are using the name todos so do the same when in the jsp file or it wont work. 
		model.addAttribute("todos", todos);
		 
		return "listTodos";
	}
	
	
	//Get 
	@RequestMapping(value="add-todo", method= RequestMethod.GET)
	public String showNewTodoPage(ModelMap model) {
		String username = getLoggedInUsername(model);
		Todo todo = new Todo(0, username, "", LocalDate.now().plusYears(1), false);
		model.put("todo", todo);
		
		return "todo";
	}
	
	
	
	/*
	 * Before we redirect to the listTodos.jsp we need populate the list of todos.
	 * One way we could have achived this is by using something like this:
	 * 
	 * // 3. now we can use the service and call any methods we have created in the service
		List<Todo> todos = todoService.findByUsername("Shivansh");
		
		// 4. put it in the model and then go over to the jsp and we can start using it. here we are using the name todos so do the same when in the jsp file or it wont work. 
		model.addAttribute("todos", todos);
		 
	 * BUT THIS WILL DUPPLICATING A LOT OIF LOGIC.
	 *Hence we well use this redirect:list-todos way like below.
	 * */
	//POST
	@RequestMapping(value="add-todo", method= RequestMethod.POST)
	public String addNewTodo(ModelMap model, @Valid Todo todo, BindingResult result) {
		//We are using the @Valid annotation to make sure that the size validation(@Size) that we have used in the Todo.java file works here and validates the field correctly.
		//We are using the BindingResult here to have the error message we set in the Todo.java here when the validation fails. 
		
		if(result.hasErrors()) {
			return "todo";
		}
		
		String username = getLoggedInUsername(model);
		todo.setUsername(username);
		todoRepository.save(todo);
//		todoService.addTodo(username, todo.getDescription(), todo.getTargetDate(), todo.isDone());
		return "redirect:list-todos";//**USE THE NAME OF THE URL HERE NOT THE JSP
	}
	
	
	
	@RequestMapping("delete-todo")
	public String deleteTodo(@RequestParam int id) {
		//Delete the todo with that specific ID from the parameter
		//One the delete is done we want to redirect to the list-todos page 
		
//		todoService.deleteById(id);//This function is defined in the todoService class, go over there to see how it is implemented
		todoRepository.deleteById(id);
		 
		return "redirect:list-todos";
	}
	
	@RequestMapping(value="update-todo", method= RequestMethod.GET)
	public String showUpdateTodoPage(@RequestParam int id, ModelMap model) {
		Todo todo = todoRepository.findById(id).get();
		model.addAttribute("todo",todo);
		
			 
		return "todo";
	}
	
	
	@RequestMapping(value="update-todo", method= RequestMethod.POST)
	public String updateTodo(ModelMap model, @Valid Todo todo, BindingResult result) {
		
		if(result.hasErrors()) {
			return "todo";
		}
		
		String username = getLoggedInUsername(model);
		todo.setUsername(username);
		todoRepository.save(todo);
		//todoService.updateTodo(todo);
		return "redirect:list-todos";//**USE THE NAME OF THE URL HERE NOT THE JSP
	}
	

	//This method checks who is currently logged in, and returns their username.
	private String getLoggedInUsername(ModelMap model) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		return authentication.getName();	
	}

}
