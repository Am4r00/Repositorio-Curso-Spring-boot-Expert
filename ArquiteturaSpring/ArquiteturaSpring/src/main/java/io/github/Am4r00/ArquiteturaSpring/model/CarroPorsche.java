package io.github.Am4r00.ArquiteturaSpring.model;

import io.github.Am4r00.ArquiteturaSpring.model.enums.Montadora;

import java.awt.*;

public class CarroPorsche extends Carro{
    public CarroPorsche(Motor motor) {
        super(motor);
        setModelo("Porsche 911");
        setCor(Color.BLUE);
        setMontadora(Montadora.PORSCHE);
    }


}
