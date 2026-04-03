package com.apoorv.todoapp.Controller;

import com.apoorv.todoapp.Entity.Todo;
import com.apoorv.todoapp.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TodoController {

    @Autowired
    TodoService todoService;
    @RequestMapping(value="/addtodo", method = RequestMethod.POST)
    @ResponseBody
    public String createTodo(@ModelAttribute Todo todo){
        todoService.saveTodo(todo);
        return "Success";
    }

    //Loading the form
    @RequestMapping
    public String loadForm(){
        return "task";
    }

    @RequestMapping(value = "/updatetodo/{id}", method = RequestMethod.POST)
    public String updateTodo(@PathVariable("id") Long id, @ModelAttribute Todo todo){
        todoService.updateTodo(id, todo);
        return "redirect:/";
    }
//
//    public String deleteTodo(){
//
//    }

    @RequestMapping("/")
    public String getAllTodos(Model model){
        List<Todo> listOfAllTodos= todoService.getAllTodos();
        model.addAttribute("todoList", listOfAllTodos);
        return "task";

    }
}
