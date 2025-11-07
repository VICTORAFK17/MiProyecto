package sena.controlador.crudweb;

import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Properties;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import sena.modelo.crudweb.dao.UsuariosFacadeLocal;
import sena.modelo.crudweb.entidades.Usuarios;

/**
 *
 * @author Jurgen
 */

@Named(value = "cambioContraseña")
@RequestScoped
public class cambioContraseña {

    @EJB
    private UsuariosFacadeLocal usuariosFacadeLocal;
    private Usuarios usuarios;
    
    private controladorMail correo;


    public cambioContraseña() {
    }
    
    @PostConstruct
    public void init(){
        usuarios = new Usuarios();
        correo = new controladorMail();
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Usuarios usuarios) {
        this.usuarios = usuarios;
    }

    public controladorMail getCorreo() {
        return correo;
    }

    public void setCorreo(controladorMail correo) {
        this.correo = correo;
    }

    public void enviarCorreo() throws UnsupportedEncodingException {
    }
    
    public void cambiarClave(){
        Usuarios user = null;
        int pass;
        String nuevaPass;
        try {
            user = usuariosFacadeLocal.buscarCorreo(usuarios.getCorreo());
            pass = (int) (Math.random()* 32938);
            nuevaPass =""+pass;
            user.setContraseña(nuevaPass);
            usuariosFacadeLocal.edit(user);
            
            controladorMail cr = new controladorMail();
            cr.setAsunto("Cambio de clave");
            cr.setDestinatario(user.getCorreo());
            cr.setMensaje("Su nueva contraseña es "+user.getContraseña());
            cr.setAsunto("Cuando desee puede cambiar la contraseña");
            cr.enviarCorreo();
        } catch (Exception e) {
            System.out.println("ERROR");
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " No se puede enviar el correo o el usuario no existe! "));
        }
    }
    
    public void correoMasivo(List<Usuarios> lista){
        
        String user = "workitsafe4@gmail.com";//CORREO ELECTRONICO(DEBE ESTAR REGISTRADO EN BD)
        String pass = "wisgaes4";//CONTRASEÑA(LA DEL CORREO)
        String host = "smtp.gmail.com";

        try {

            Properties p = new Properties();

            //Establesco la conexion
            p.setProperty("mail.smtp.host", host);
            p.setProperty("mail.smtp.starttls.enable", "true");
            p.setProperty("mail.smtp.port", "587");
            p.setProperty("mail.stmp.starttls.required", "false");

            p.setProperty("mail.smtp.user", user);
            p.setProperty("mail.smtp.password", pass);
            p.setProperty("mail.smtp.auth", "true");

            //Creo la session
            Session s = Session.getDefaultInstance(p);

            //Creo la variable mime
            MimeMessage mm = new MimeMessage(s);

            //Ingreso el correo al que se va enviar
            mm.setFrom(new InternetAddress(user));

            for (Usuarios usuario1 : lista) {
                if (usuario1.getCorreo()!= null) {
                    if (!usuario1.getCorreo().equals("")) {
                        mm.addRecipient(Message.RecipientType.TO, new InternetAddress(usuario1.getCorreo()));
                    }
                }
            }

            //Asunto del correo
            mm.setSubject(correo.asunto);
            //Texto del mensaje
            mm.setText(correo.mensaje);

            //Creo la variable transport
            Transport tp = s.getTransport("smtp");

            //Creo la conexion
            tp.connect(host, user, pass);

            //Envio el correo
            tp.sendMessage(mm, mm.getAllRecipients());

            //Cierro la conexion
            tp.close();

        } catch (MessagingException e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Aviso: Error ", "" + e.getMessage()));
        }

    }
    
    public void enviarCorreoT(){
        List<Usuarios> lista = null;
        try {
            lista = usuariosFacadeLocal.findAll();
            correoMasivo(lista);
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Aviso: Error ",""));
        }
    }

}