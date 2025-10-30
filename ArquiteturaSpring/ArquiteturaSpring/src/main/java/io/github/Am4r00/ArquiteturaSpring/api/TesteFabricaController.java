package io.github.Am4r00.ArquiteturaSpring.api;

import io.github.Am4r00.ArquiteturaSpring.model.CarroPorsche;
import io.github.Am4r00.ArquiteturaSpring.model.Chave;
import io.github.Am4r00.ArquiteturaSpring.model.Motor;
import io.github.Am4r00.ArquiteturaSpring.model.configuration.motorDefinir;
import io.github.Am4r00.ArquiteturaSpring.model.record.CarroStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/carros")
public class TesteFabricaController {

    // @Qualifier("motorEletrico")

    @Autowired
    // @motorDefinir
    private Motor motor;

    @PostMapping("/testar")
    public CarroStatus ligarCarro(@RequestBody Chave chave){
        var carro = new CarroPorsche(motor);
        return carro.darIgnicao(chave);
    }
}
