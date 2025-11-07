/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.controlador.crudweb;

import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.context.FacesContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import sena.modelo.crudweb.dao.*;
import sena.modelo.crudweb.entidades.*;


/**
 *
 * @author PC
 */
@Named(value = "inventarioRControler")
@RequestScoped
public class inventarioRControler {
    @EJB
    private InventarioFacadeLocal inventarioFacadeLocal;
    private List<Inventario> listInventario;
    
   
    public inventarioRControler() {
    }
    public List<Inventario> listarInventario(){
        listInventario = inventarioFacadeLocal.findAll();
        return listInventario;
    }
        public void generarPDF(ActionEvent actionEvent) {
        Map<String, Object> parametros= new HashMap<String, Object> ();
        parametros.put("txtUsuario", "Kelly Michelle");
        
        listarInventario();
        JRBeanCollectionDataSource beanCollectionDataSource = new JRBeanCollectionDataSource(listInventario);

        //Traer la ruta del Jasper
        String ruta = FacesContext.getCurrentInstance().getExternalContext().getRealPath("Reportes/");
        try {
            //Generar el Reporte
            JasperPrint jasperPrint = JasperFillManager.fillReport(ruta + "/inventario.jasper", parametros, beanCollectionDataSource);
            
            //Con estas lineas mi navegador puede leer el PDF y lo puede descargar
            HttpServletResponse httpServletResponse = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
            httpServletResponse.addHeader("Content-disposition", "attachment; filename=ReporteInventario.pdf");
            ServletOutputStream servletOutputStream = httpServletResponse.getOutputStream();
            
            JasperExportManager.exportReportToPdfStream(jasperPrint, servletOutputStream);
            FacesContext.getCurrentInstance().responseComplete();
            
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
}

