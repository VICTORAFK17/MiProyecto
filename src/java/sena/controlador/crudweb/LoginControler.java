package sena.controlador.crudweb;

import java.io.IOException;
import java.io.Serializable;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Named;
import javax.faces.view.ViewScoped;
import sena.modelo.crudweb.dao.UsuariosFacadeLocal;
import sena.modelo.crudweb.entidades.Usuarios;

/**
 *
 * @author Jurgen
 */

@Named(value = "loginControler")
@ViewScoped
public class LoginControler implements Serializable {

    @EJB
    private UsuariosFacadeLocal usuarioFacadeLocal;
    private Usuarios usuario;

    @PostConstruct
    public void init() {
        usuario = new Usuarios();
    }

    public LoginControler() {
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public String iniciarSesion() {
        String url = null;
        Usuarios u;
        try {
            u = usuarioFacadeLocal.login(usuario);
            if (u != null) {
                String rol = u.getIdrolFK().getRoles();
                switch (rol) {
                    case "Supervisor":
                        System.out.println("Supervisor");
                        url = "formPc/supervisor/index_supervisor?faces-redirect=true";
                        break;
                    case "Ingeniero":
                        System.out.println("Ingeniero");
                        url = "formPc/ingeniero/index_ingeniero?faces-redirect=true";
                        break;
                    case "Contratista":
                        System.out.println("contratista");
                        url = "formPc/contratista/index_contratista?faces-redirect=true";
                        break;
                    case "Trabajador":
                        System.out.println("Trabajador");
                        url = "formPc/trabajador/index_trabajador?faces-redirect=true";
                        break;
                    default:
                }
                FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("user", u);
            } else {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "¡Credenciales incorrectas! "));
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Aviso:", " !Aún no ha sido autorizado para ingresar a la plataforma! "));
        }
        return url;
    }

    public void vericarSesion() {
        Usuarios user = null;
        try {
            user = (Usuarios) FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("user");
            if (user == null) {
                FacesContext.getCurrentInstance().getExternalContext().redirect("../../errorsesion.xhtml");
            }
        } catch (IOException e) {
        }
    }
    
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index.xhtml?faces-redirect=true";
    }
    
    public Usuarios sessionacatual(){
        Usuarios us;
        us = (Usuarios) FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("usuario");
        return us;
    }
}