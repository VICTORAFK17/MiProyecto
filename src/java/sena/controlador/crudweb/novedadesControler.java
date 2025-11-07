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

@Named(value = "novedadesControler")
@RequestScoped
public class novedadesControler {
    
    @EJB
    private NovedadesFacadeLocal novedadesFacade;
    private Novedades novedades;
    @EJB
    private InventarioFacadeLocal inventarioFacade;
    private Inventario inventario;
    private List<Inventario> listainventario;
    
    @PostConstruct
    public void inict (){
        novedades = new Novedades();
        inventario = new Inventario();
        listainventario = inventarioFacade.findAll();
    }
    public novedadesControler() {
    }

    public Novedades getNovedades() {
        return novedades;
    }

    public void setNovedades(Novedades novedades) {
        this.novedades = novedades;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public List<Inventario> getListainventario() {
        return listainventario;
    }

    public void setListainventario(List<Inventario> listainventario) {
        this.listainventario = listainventario;
    }
    
    public List<Novedades> listarNovedades(Novedades nov){
        List<Novedades> listaNovedad = null;
        try {
            listaNovedad = novedadesFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! " ));
        }
        return listaNovedad;
    }
    
    public void eliminarNovedades(Novedades novedades){
        try {
            novedadesFacade.remove(novedades);
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public void registrarNovedad(){
        try{ 
            novedades.setElementoIdFK(inventario);
            novedadesFacade.create(novedades);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public String consultarNovedad(Novedades novedad){
        try {
            novedades = novedadesFacade.find(novedad.getIdNovedades());
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return "actualizarNovedad";
     }
    
    public void actualizarNovedades(){
        try {
            novedades.setElementoIdFK(inventario);
            novedadesFacade.edit(novedades);
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:","Se ha actualizado correctamente"));
        } catch (Exception e) {
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        } 
        
    }
}