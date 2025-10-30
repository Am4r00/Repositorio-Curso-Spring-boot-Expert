package io.github.Am4r00.ArquiteturaSpring.todos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {


    private ToDoRepository toDoRepository;
    private ToDoValidation validation;
    private MailSender mailSender;

    public ToDoService(ToDoRepository toDoRepository, ToDoValidation validation, MailSender mailSender) {
        this.toDoRepository = toDoRepository;
        this.validation = validation;
        this.mailSender = mailSender;
    }

    public TodoEntity salvar(TodoEntity entity){
        validation.validarToDo(entity);
        mailSender.enviarEmail("jaoo@gmail.com", "Nova entidade foi cadastrada no banco de dados ");
        return toDoRepository.save(entity);
    }

    public TodoEntity atualizar(Long id, TodoEntity entity){
        TodoEntity entityFind = toDoRepository.findById(id).orElse(null);

        entity.setId(id);
        return  toDoRepository.save(entity);
    }

    public TodoEntity buscar(Long id){
        return toDoRepository.findById(id).orElse(null);
    }

}
