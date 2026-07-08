package ar.edu.utn.frba.ddsi.clima.services.email;

public interface EmailService{
    void enviarEmailSimple(String para, String asunto, String cuerpo);
}
