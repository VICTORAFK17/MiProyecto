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

@Named(value = "fichaTOControler")
@RequestScoped
public class fichaTOControler {

    @EJB
    private FichaTrabajadorObraFacadeLocal fichaTOFacade;
    private FichaTrabajadorObra fichaTObra;
    
    @EJB
    private FichaTrabajadorFacadeLocal fichaTFacade;
    private FichaTrabajador fichaT;
    private List<FichaTrabajador> listaFTrabajador;
    
    @EJB
    private FichaObraFacadeLocal fichaOFacade;
    private FichaObra fichaO;
    private List<FichaObra> listaFObra;
    
    @EJB
    private HorariosFacadeLocal horariosFacade;
    private Horarios hor;
    private List<Horarios> listaHorarios;
    
    @EJB
    private UsuariosFacadeLocal usuarioFacadeLocal;
    private Usuarios usuario;
    
    @PostConstruct
    public void init(){
        fichaTObra = new FichaTrabajadorObra();
        fichaT = new FichaTrabajador();
        fichaO = new FichaObra();
        hor = new Horarios();
        usuario = new Usuarios();
        listaFTrabajador = fichaTFacade.findAll();
        listaFObra = fichaOFacade.findAll();
        listaHorarios = horariosFacade.findAll();
    }
           
    public fichaTOControler() {
    }

    public FichaTrabajadorObra getFichaTObra() {
        return fichaTObra;
    }

    public void setFichaTObra(FichaTrabajadorObra fichaTObra) {
        this.fichaTObra = fichaTObra;
    }

    public FichaTrabajador getFichaT() {
        return fichaT;
    }

    public void setFichaT(FichaTrabajador fichaT) {
        this.fichaT = fichaT;
    }

    public List<FichaTrabajador> getListaFTrabajador() {
        return listaFTrabajador;
    }

    public void setListaFTrabajador(List<FichaTrabajador> listaFTrabajador) {
        this.listaFTrabajador = listaFTrabajador;
    }

    public FichaObra getFichaO() {
        return fichaO;
    }

    public void setFichaO(FichaObra fichaO) {
        this.fichaO = fichaO;
    }

    public List<FichaObra> getListaFObra() {
        return listaFObra;
    }

    public void setListaFObra(List<FichaObra> listaFObra) {
        this.listaFObra = listaFObra;
    }

    public Horarios getHor() {
        return hor;
    }

    public void setHor(Horarios hor) {
        this.hor = hor;
    }

    public List<Horarios> getListaHorarios() {
        return listaHorarios;
    }

    public void setListaHorarios(List<Horarios> listaHorarios) {
        this.listaHorarios = listaHorarios;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }

    public List<FichaTrabajadorObra> listarFTO(FichaTrabajadorObra FTO){
        List<FichaTrabajadorObra> listFichaTO = null;
        try {
            listFichaTO = fichaTOFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! " ));
        }
        return listFichaTO;
    }
    
    public void eliminarObra(FichaTrabajadorObra obra){
        try {
            fichaTOFacade.remove(obra);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public void registrarFichaO(){
        try{ 
            fichaTObra.setHorariosIdFK(hor);
            fichaTObra.setFichaTrabajadorIdFK(fichaT);
            fichaTObra.setFichaObraIdFK(fichaO);
            fichaTOFacade.create(fichaTObra);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }  
    
     public String consultarPersonal(FichaTrabajadorObra obra){
        try{
            fichaTObra = fichaTOFacade.find(obra.getIdFichaTrabajadorObra());
        }catch (Exception e){
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "No Se Ha Podido Realizar La Consulta Correctamente"));
        }
        return "actualizarPersonal";
    }
     
    public void editarFichaO(){
         try{ 
            fichaTObra.setHorariosIdFK(hor);
            fichaTObra.setFichaTrabajadorIdFK(fichaT);
            fichaTObra.setFichaObraIdFK(fichaO);
            fichaTOFacade.edit(fichaTObra);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha actualizado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public List<FichaTrabajadorObra> listarFTrabajador(int idUser) {
        Usuarios user = null;
        List<FichaTrabajadorObra> listaRO = null;
        try {
            user = usuarioFacadeLocal.find(idUser);
            listaRO = fichaTOFacade.RUsuario(idUser);

        } catch (Exception e) {
        FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return listaRO;
    }
}