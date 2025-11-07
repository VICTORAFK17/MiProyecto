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

@Named(value = "inventarioControler")
@RequestScoped
public class inventarioControler {

    @EJB
    private TipoElementoFacadeLocal tipoElementoFacadeLocal;
    private TipoElemento tipoElemento;
    private List<TipoElemento> listaElemento;

    @EJB 
    private InventarioFacadeLocal inventarioFacadeLocal;
    private Inventario inventario;
    
    @PostConstruct
    public void inict (){
        tipoElemento = new TipoElemento();
        inventario = new Inventario();
        listaElemento = tipoElementoFacadeLocal.findAll();         
    }
    public inventarioControler() {
    }

    public TipoElemento getTipoElemento() {
        return tipoElemento;
    }

    public void setTipoElemento(TipoElemento tipoElemento) {
        this.tipoElemento = tipoElemento;
    }

    public List<TipoElemento> getListaElemento() {
        return listaElemento;
    }

    public void setListaElemento(List<TipoElemento> listaElemento) {
        this.listaElemento = listaElemento;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }

    public List<Inventario> listarInventario(Inventario inv){
        List<Inventario> listaInventario = null;
        try {
            listaInventario =inventarioFacadeLocal.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error" ));
        }
        return listaInventario;
    }
    
    public void eliminarInventario(Inventario inventario){
        try {
            inventarioFacadeLocal.remove(inventario);
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    } 
    
    public void registrarInventario(){
        try{ 
            inventario.setTipodeElementoIdFK(tipoElemento);
            inventarioFacadeLocal.create(inventario);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public String consultarInventario(Inventario inv){
        try {
            inventario = inventarioFacadeLocal.find((inv.getIdElemento()));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return "actuaizarInventario";
     }
    
    public void actualizarInventario(){
        try {
            inventario.setTipodeElementoIdFK(tipoElemento);
            inventarioFacadeLocal.edit(inventario);
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:","Se ha actualizado correctamente"));
        } catch (Exception e) {
         FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        } 
   }
}