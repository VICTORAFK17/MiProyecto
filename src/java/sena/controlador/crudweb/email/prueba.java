package sena.controlador.crudweb.email;

import java.io.UnsupportedEncodingException;
import javax.mail.MessagingException;

/**
 *
 * @author CristianHBarreto
 */
public class prueba {
 
    public static void main(String[] args) throws UnsupportedEncodingException, MessagingException {
        Meiler.send("workitsafe4@gmail.com", "Correo", " ¡BIENVENIDO A WIS! ");
    }

}
