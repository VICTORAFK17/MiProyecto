package sena.controlador.crudweb;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.Part;
import sena.modelo.crudweb.dao.*;
import sena.modelo.crudweb.entidades.*;

/**
 *
 * @author Jurgen
 */

@Named(value = "documentosControler")
@RequestScoped
public class DocumentosControler {

    @EJB
    private DocumentosFacadeLocal documentoFacade;
    private Documentos documento;
    
    @EJB
    private TipoDeExcusaFacadeLocal excusasFacade;
    private TipoDeExcusa tipoExcusa;
    private List<TipoDeExcusa> listaTipos;
    
    private Part file;
    private String nombre;
    private String pathReal;

    private List<Documentos> listDocumentos;
        
    @PostConstruct
    public void init() {
        documento = new Documentos();
        tipoExcusa = new TipoDeExcusa();
        listaTipos = excusasFacade.findAll();
    }
    public DocumentosControler() {
    }

    public Documentos getDocumento() {
        return documento;
    }

    public void setDocumento(Documentos documento) {
        this.documento = documento;
    }

    public TipoDeExcusa getTipoExcusa() {
        return tipoExcusa;
    }

    public void setTipoExcusa(TipoDeExcusa tipoExcusa) {
        this.tipoExcusa = tipoExcusa;
    }

    public List<TipoDeExcusa> getListaTipos() {
        return listaTipos;
    }

    public void setListaTipos(List<TipoDeExcusa> listaTipos) {
        this.listaTipos = listaTipos;
    }

    public Part getFile() {
        return file;
    }

    public void setFile(Part file) {
        this.file = file;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPathReal() {
        return pathReal;
    }

    public void setPathReal(String pathReal) {
        this.pathReal = pathReal;
    }

    public List<Documentos> getListDocumentos() {
        return listDocumentos;
    }

    public void setListDocumentos(List<Documentos> listDocumentos) {
        this.listDocumentos = listDocumentos;
    }
    
    public String SubirArhivos() {
        //Obtengo la ruta de la carpeta
        String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("Archivos");
        path = path.substring(0, path.indexOf("\\build"));
        path = path + "\\web\\Archivos\\";

        try {
            path = path + this.nombre;
            pathReal = "/WIS/Archivos/" + nombre;

            FileOutputStream out;
            try (InputStream in = file.getInputStream()) {
                File f = new File(path);
                f.createNewFile();
                out = new FileOutputStream(f);
                byte[] data = new byte[in.available()];
                in.read(data);
                out.write(data);
            }
            out.close();

            guardarBD();
            
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "¡Se ha generado un error! "));
        }
        return "index_trabajador?faces-redirect=true";
    }
    
    public void guardarBD() {
        try {
            documento.setNombredelArchivo(nombre);
            documento.setRutadelArchivo(pathReal);
            documento.setTipodeArchivo(this.file.getContentType());
            documento.setTipodedocumentoIdFK(tipoExcusa);
            documentoFacade.create(documento);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha registrado exitosamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "¡Se ha generado un error! "));
        }
    }
    
    public List<Documentos> listarDocumentos(Documentos doc){
        List<Documentos> listaDocumentos = null;
        try {
            listaDocumentos = documentoFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return listaDocumentos;
    }
    
    public void eliminarDocumento(Documentos documentos){
        try {
            documentoFacade.remove(documentos);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO,"Aviso:"," ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
             FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:","Se ha generado un error"));
        }
    }
    
}