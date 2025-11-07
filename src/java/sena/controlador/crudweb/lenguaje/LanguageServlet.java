package sena.controlador.crudweb.lenguaje;

import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.annotation.PostConstruct;
import javax.faces.context.FacesContext;

/**
 *
 * @author Jurgen
 */

@Named(value = "languageServlet")
@SessionScoped
public class LanguageServlet implements Serializable {

    private Locale idiomaSeleccionado;
    private List<Locale> idiomasSoportados;

    @PostConstruct
    public void init(){
        //Obtengo la instancia actual y asigno ES como valor preterminado
        FacesContext fc = FacesContext.getCurrentInstance();
        idiomaSeleccionado = new Locale("es");
        //Creo un arraylist de idiomas soportados segun la instancia del
        idiomasSoportados = new ArrayList<>();
        Iterator<Locale> it = fc.getApplication().getSupportedLocales();
        while (it.hasNext()){
            idiomasSoportados.add(it.next());
        }
    }
    
    public LanguageServlet() {
    }

    public Locale getIdiomaSeleccionado() {
        return idiomaSeleccionado;
    }

    public void setIdiomaSeleccionado(Locale idiomaSeleccionado) {
        this.idiomaSeleccionado = idiomaSeleccionado;
    }

    public List<Locale> getIdiomasSoportados() {
        return idiomasSoportados;
    }

    public void setIdiomasSoportados(List<Locale> idiomasSoportados) {
        this.idiomasSoportados = idiomasSoportados;
    }
    public void cambiaridioma(Locale nuevoIdioma){
        this.idiomaSeleccionado= nuevoIdioma;
        FacesContext.getCurrentInstance().getViewRoot().setLocale(nuevoIdioma);
    }
}
