package io.github.Am4r00.ArquiteturaSpring.todos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.InvalidAlgorithmParameterException;

@RestController
@RequestMapping("todos")
public class ToDoController {

    @Autowired
    private ToDoService toDoService;

    @PostMapping("/salvar")
    public void salvar(@RequestBody TodoEntity entity){

        try{
            toDoService.salvar(entity);
        }catch(IllegalArgumentException e){
            var mensagemErro = e.getMessage();
            throw new ResponseStatusException(HttpStatus.CONFLICT, mensagemErro);
        }
    }

    @PutMapping("/atualizar/{id}")
    public void atualizar(@PathVariable("id") Long id, @RequestBody TodoEntity todo){


        toDoService.atualizar(id, todo);
    }

    @GetMapping("/buscar/{id}")
    public TodoEntity buscar(@PathVariable Long id){
        return toDoService.buscar(id);
    }
}
