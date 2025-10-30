package io.github.Am4r00.ArquiteturaSpring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {

    public void enviarEmail(String email, String motivo){
        System.out.println("Enviando email para: " + email + "\nMotivo do envio: " + motivo);
    }
}
