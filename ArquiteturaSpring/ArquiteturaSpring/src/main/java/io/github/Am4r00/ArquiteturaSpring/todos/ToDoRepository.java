package io.github.Am4r00.ArquiteturaSpring.todos;

import org.springframework.data.jpa.repository.JpaRepository;


public interface ToDoRepository extends JpaRepository<TodoEntity, Long> {
    Boolean existeDescricaoIgual(String descricao);
}
