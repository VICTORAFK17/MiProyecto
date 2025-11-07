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

@Named(value = "fichaOControler")
@RequestScoped
public class fichaOControler {

    @EJB
    private FichaObraFacadeLocal fichaFacade;
    private FichaObra fichao;
    
    @EJB
    private SucursalesFacadeLocal sucursalFacade;
    private Sucursales sucursal;
    private List<Sucursales> listaSucursal;
    
    @EJB
    private EstadosFacadeLocal estadoFacade;
    private Estados esta;
    private List<Estados> listaEstados;
    
    @EJB
    private UsuariosFacadeLocal usuarioFacade;
    private Usuarios usuario;
    private List<Usuarios> listaUsuarios;
    
    @PostConstruct
    public void inict (){
        fichao = new FichaObra();
        sucursal = new Sucursales();
        esta = new Estados();
        usuario = new Usuarios();
        listaSucursal = sucursalFacade.findAll();      
        listaEstados = estadoFacade.findAll();
        listaUsuarios = usuarioFacade.findAll();
    }
    
    public fichaOControler() {
    }

    public FichaObra getFichao() {
        return fichao;
    }

    public void setFichao(FichaObra fichao) {
        this.fichao = fichao;
    }

    public Sucursales getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursales sucursal) {
        this.sucursal = sucursal;
    }

    public List<Sucursales> getListaSucursal() {
        return listaSucursal;
    }

    public void setListaSucursal(List<Sucursales> listaSucursal) {
        this.listaSucursal = listaSucursal;
    }

    public Estados getEsta() {
        return esta;
    }

    public void setEsta(Estados esta) {
        this.esta = esta;
    }

    public List<Estados> getListaEstados() {
        return listaEstados;
    }

    public void setListaEstados(List<Estados> listaEstados) {
        this.listaEstados = listaEstados;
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
    
    public List<FichaObra> listarObra(FichaObra obra){
        List<FichaObra> listaObra = null;
        try {
            listaObra = fichaFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! " ));
        }
        return listaObra;
    }
    
    public void eliminarObra(FichaObra obra){
        try {
            fichaFacade.remove(obra);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public void registrarFichaO(){
        try{ 
            fichao.setSucursalesIdFK(sucursal);
            fichao.setEstadosIdFK(esta);
            fichaFacade.create(fichao);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }  
    
    public String consultarFichaObra(FichaObra obra){
        try{
            fichao = fichaFacade.find(obra.getIdObra());
        }catch (Exception e){
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "No Se Ha Podido Realizar La Consulta Correctamente"));
        }
        return "actualizarFicha";
    }
    
    public void editarFichaO(){
        try{ 
            fichao.setSucursalesIdFK(sucursal);
            fichao.setEstadosIdFK(esta);
            fichaFacade.edit(fichao); 
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
}
