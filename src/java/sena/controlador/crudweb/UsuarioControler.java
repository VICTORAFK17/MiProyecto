package sena.controlador.crudweb;

import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import sena.modelo.crudweb.dao.*;
import sena.modelo.crudweb.entidades.*;

/**
 *
 * @author Jurgen
 */

@Named(value = "usuarioControler")
@RequestScoped
public class UsuarioControler {

    @EJB
    private UsuariosFacadeLocal usuarioFacade;
    private Usuarios usuario;
    
    @EJB
    private RolesFacadeLocal rolesFacadeLocal;
    private Roles tipoRol;
    private List<Roles> listaTipos;
    
    @PostConstruct
    public void init() {
        usuario = new Usuarios();
        tipoRol = new Roles();
        listaTipos = rolesFacadeLocal.findAll();
    }
    
    public UsuarioControler() {
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public Roles getTipoRol() {
        return tipoRol;
    }

    public void setTipoRol(Roles tipoRol) {
        this.tipoRol = tipoRol;
    }

    public List<Roles> getListaTipos() {
        return listaTipos;
    }

    public void setListaTipos(List<Roles> listaTipos) {
        this.listaTipos = listaTipos;
    }
    
    public void registrarUsuario() {
        try {
            usuarioFacade.create(usuario);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha registrado exitosamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Este correo ya existe! "));
        }
    }
    
    public void editarUsuario() {
        try {
            usuario.setIdrolFK(tipoRol);
            usuarioFacade.edit(usuario); 
            FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se le ha asignado un rol correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
    }
        
    public void removerUsuario(Usuarios usuario) {
        try {
            usuarioFacade.remove(usuario);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
    }

    public String consultarUsuario(Usuarios user){
        try{
            usuario = usuarioFacade.find(user.getIdUsuarios());
        }catch (Exception e){
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡No Se Ha Podido Realizar La Consulta Correctamente! "));
        }
        return "asignarrol";
    }
        
    public List<Usuarios> listarUsuarios(Usuarios user) {
        List<Usuarios> listaPersonas = null;
        try {
            listaPersonas = usuarioFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
        return listaPersonas;
    }
}