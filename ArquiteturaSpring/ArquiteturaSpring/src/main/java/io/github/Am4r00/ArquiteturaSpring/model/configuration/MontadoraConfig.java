package io.github.Am4r00.ArquiteturaSpring.model.configuration;

import io.github.Am4r00.ArquiteturaSpring.model.Motor;
import io.github.Am4r00.ArquiteturaSpring.model.enums.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MontadoraConfig {

    @Bean("motorNormal")
    public Motor motor(){
        var motor = new Motor(
                "XPTO-0",
                160,
                8,
                4.0,
                TipoMotor.ASPIRADO);
        return motor;
    }

    @Bean(name = "motorEletrico")
    public Motor motorEletrico(){
        var motor = new Motor(
                "TH-40",
                120,
                2,
                1.0,
                TipoMotor.ELETRICO);
        return motor;
    }

    @Bean(name = "motorTurbinado")
    @Primary
    public Motor motorTurbo(){
        var motor = new Motor(
                "XPTO-500",
                240,
                6,
                6.0,
                TipoMotor.TURBO);
        return motor;
    }
}
