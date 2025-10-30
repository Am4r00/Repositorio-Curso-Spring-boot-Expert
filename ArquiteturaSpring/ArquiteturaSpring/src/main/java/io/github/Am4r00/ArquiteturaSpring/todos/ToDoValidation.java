package io.github.Am4r00.ArquiteturaSpring.todos;

import org.springframework.stereotype.Component;

@Component
public class ToDoValidation {
    private ToDoRepository repository;

    public ToDoValidation(ToDoRepository repository) {
        this.repository = repository;
    }

    public void validarToDo(TodoEntity entity){
        if(validarExistDesc(entity.getDescricao())){
            throw new IllegalArgumentException("Existe uma descrição assim !");
        }

    }


    private  Boolean validarExistDesc(String descricao){
        return repository.existeDescricaoIgual(descricao);
    }
}
