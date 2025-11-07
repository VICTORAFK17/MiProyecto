package sena.controlador.crudweb;

import java.io.UnsupportedEncodingException;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.mail.MessagingException;

@Named
@RequestScoped
public class controladorMail {

    public controladorMail() {

    }
    
    String asunto;
    String destinatario;
    String mensaje;

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void enviarCorreo() throws UnsupportedEncodingException, MessagingException {
        Mailer.send(destinatario,asunto,mensaje);
        FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha enviado el correo correctamente! "));
    }

}