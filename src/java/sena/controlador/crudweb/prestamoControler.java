package sena.controlador.crudweb;

import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import java.util.Calendar;
import sena.modelo.crudweb.dao.*;
import sena.modelo.crudweb.entidades.*;

/**
 *
 * @author Jurgen
 */

@Named(value = "prestamoControler")
@RequestScoped
public class prestamoControler {
    
    @EJB
    private PrestamoFacadeLocal prestamoFacade;
    private Prestamo prestamo;
    private String Day;
    private String Month;
    
    @EJB 
    private InventarioFacadeLocal inventarioFacadeLocal;
    private Inventario inventario;
    private List<Inventario> listainventario;
    
    @PostConstruct
    public void init (){
        prestamo = new Prestamo();
        inventario = new Inventario();
        listainventario = inventarioFacadeLocal.findAll();   
        metodoFechas();
    }
    
    Calendar fecha = Calendar.getInstance();
    int Days = fecha.get(Calendar.DATE);
    int Months = fecha.get(Calendar.MONTH)+1;
    int año = fecha.get(Calendar.YEAR);

    public prestamoControler() {
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public void setPrestamo(Prestamo prestamo) {
        this.prestamo = prestamo;
    }
    public String getDay() {
        return Day;
    }

    public void setDay(String Day) {
        this.Day = Day;
    }

    public String getMonth() {
        return Month;
    }

    public void setMonth(String Month) {
        this.Month = Month;
    }
    
    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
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
    
    public void metodoFechas(){
        Day = Days + "";
        if(Day.length()==1){
            Day = "0"+Days;
        }
        
        Month = Months + "";
        if(Month.length()==1){
            Month = "0"+Months;
        }
    }
     
    public void registrarInventario(){
        try{ 
            prestamo.setElementoIdFK(inventario);
            prestamoFacade.create(prestamo);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha registrado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }  
    
    public void eliminarNovedades(Prestamo prestamo){
        try {
            prestamoFacade.remove(prestamo);
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:","Se ha eliminado correctamente"));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
    }
    
    public List<Prestamo> listarPrestamo(Prestamo pres){
        List<Prestamo> listaPrestamo = null;
        try {
            listaPrestamo = prestamoFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! " ));
        }
        return listaPrestamo;
    }
}