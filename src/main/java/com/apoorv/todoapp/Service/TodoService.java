package com.apoorv.todoapp.Service;

import com.apoorv.todoapp.Entity.Todo;
import com.apoorv.todoapp.Repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    @Autowired
    TodoRepository todoRepository;

    public void saveTodo(Todo todo) {
    todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() {
        return todoRepository.getAll();

    }

    public void updateTodo(Long id, Todo todo) {
        Optional<Todo> todoOldBox=todoRepository.findTodoById(id);
        if(todoOldBox.isPresent()){
            Todo todoOld= todoOldBox.get();
            todoOld.setTaskContent(todo.getTaskContent());
            todoOld.setTaskStatus(todo.getTaskStatus());
            todoRepository.updateTodo(todoOld);
        }
    }
}
