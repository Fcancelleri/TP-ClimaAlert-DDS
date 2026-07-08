package ar.edu.utn.frba.ddsi.clima.services.email.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import ar.edu.utn.frba.ddsi.clima.services.email.EmailService;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarEmailSimple(String para, String asunto, String cuerpo) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();

            mensaje.setTo(para);
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);

            mailSender.send(mensaje);
            System.out.println(">>> ¡Email enviado con éxito a " + para + "!");

        }
        catch (Exception e) {
            System.err.println("Error al intentar enviar el email: " + e.getMessage());
        }
    }
}
