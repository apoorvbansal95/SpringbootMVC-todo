package com.apoorv.todoapp.Repository;

import com.apoorv.todoapp.Entity.Todo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TodoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void save(Todo todo) {
        entityManager.persist(todo);
    }

    public List<Todo> getAll() {
       TypedQuery<Todo> typedQuery =entityManager.createQuery("select t from Todo t ", Todo.class);
        return typedQuery.getResultList();
    }

    public Optional<Todo> findTodoById(Long id) {
        Todo todo= entityManager.find(Todo.class, id);
        return Optional.ofNullable(todo);
    }

    @Transactional
    public void updateTodo(Todo todoOld) {
        entityManager.merge(todoOld);
    }
}
