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

@Named(value = "llamadosControler")
@RequestScoped
public class llamadosControler {

    @EJB
    private LlamadosAtencionFacadeLocal llamadosAtencionFacade;
    private LlamadosAtencion llamadosAtencion;
   
    @EJB 
    private TipoDeLlamadoFacadeLocal tipoDeLlamadoFacade;
    private TipoDeLlamado tipoDeLlamado;
    private List<TipoDeLlamado> listaLlamado;
    
    @EJB 
    private FichaTrabajadorFacadeLocal FtrabajadorFacade;
    private FichaTrabajador ftrabajador;
    private List<FichaTrabajador> listaFichaTrabajador;
    
    @EJB
    private UsuariosFacadeLocal usuarioFacade;
    private Usuarios usuario;
    private List<Usuarios> listaUsuarios;
   
    @PostConstruct
    public void inict (){
        llamadosAtencion = new LlamadosAtencion();
        ftrabajador = new FichaTrabajador();
        tipoDeLlamado = new TipoDeLlamado();
        usuario = new Usuarios();
        listaLlamado = tipoDeLlamadoFacade.findAll();
        listaFichaTrabajador = FtrabajadorFacade.findAll();
        listaUsuarios = usuarioFacade.findAll();
    }
    public llamadosControler() {
    }

    public LlamadosAtencion getLlamadosAtencion() {
        return llamadosAtencion;
    }

    public void setLlamadosAtencion(LlamadosAtencion llamadosAtencion) {
        this.llamadosAtencion = llamadosAtencion;
    }

    public TipoDeLlamado getTipoDeLlamado() {
        return tipoDeLlamado;
    }

    public void setTipoDeLlamado(TipoDeLlamado tipoDeLlamado) {
        this.tipoDeLlamado = tipoDeLlamado;
    }

    public List<TipoDeLlamado> getListaLlamado() {
        return listaLlamado;
    }

    public void setListaLlamado(List<TipoDeLlamado> listaLlamado) {
        this.listaLlamado = listaLlamado;
    }

    public FichaTrabajador getFtrabajador() {
        return ftrabajador;
    }

    public void setFtrabajador(FichaTrabajador ftrabajador) {
        this.ftrabajador = ftrabajador;
    }

    public List<FichaTrabajador> getListaFichaTrabajador() {
        return listaFichaTrabajador;
    }

    public void setListaFichaTrabajador(List<FichaTrabajador> listaFichaTrabajador) {
        this.listaFichaTrabajador = listaFichaTrabajador;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public List<Usuarios> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(List<Usuarios> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public List<LlamadosAtencion> listarLlamado(LlamadosAtencion lla){
        List<LlamadosAtencion> listaLl = null;
        try {
            listaLl = llamadosAtencionFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! " ));
        }
        return listaLl;
    }
    
    public void eliminarLlamado(LlamadosAtencion llamado){
        try {
            llamadosAtencionFacade.remove(llamado);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error"," ¡Se ha generado un error! "));
        }
    } 
    
    public void registrarLLamado(){
        try{ 
            llamadosAtencion.setTipodeLlamadoId(tipoDeLlamado);
            llamadosAtencion.setFichaTrabajadorIdFK(ftrabajador);
            llamadosAtencionFacade.create(llamadosAtencion);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public String consultarLlamado(LlamadosAtencion llamado){
        try {
            llamadosAtencion =llamadosAtencionFacade.find(llamado.getIdLlamadosAtencion());
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return "actualizarLlamado";
    }
    
    public void actualizarLlamado(){
        try {
            llamadosAtencion.setTipodeLlamadoId(tipoDeLlamado);
            llamadosAtencion.setFichaTrabajadorIdFK(ftrabajador);
            llamadosAtencionFacade.edit(llamadosAtencion);
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha actualizado correctamente! "));
        } catch (Exception e) {
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        } 
    }  
    
        public List<LlamadosAtencion> listarLlAtencion(int idUser) {
        Usuarios user = null;
        List<LlamadosAtencion> listaA = null;
        try {
            user = usuarioFacade.find(idUser);
            listaA = llamadosAtencionFacade.RUsuario(idUser);

        } catch (Exception e) {
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return listaA;
    }
}