package sena.controlador.crudweb.email;

import java.io.UnsupportedEncodingException;
import java.util.Map;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.mail.MessagingException;

/**
 *
 * @author jurgen 
 */
@ManagedBean
@SessionScoped
public class controladorMail {

    /**
     * Constructor de la clase controladorMail
     */
    public controladorMail() {
        
    }
    String asunto="";
    String destinatario="";
    String mensaje="";
    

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
    public void enviarCorreo() throws UnsupportedEncodingException, MessagingException{
            Meiler.send(destinatario,asunto,mensajeConEstilo());
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha enviado el correo correctamente! "));
    }
    public String mensajeConEstilo()
    {
        return mensaje;
    
    }
}
