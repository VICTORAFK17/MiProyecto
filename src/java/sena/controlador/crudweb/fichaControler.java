package sena.controlador.crudweb;

import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.RequestScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import sena.modelo.crudweb.dao.*;
import sena.modelo.crudweb.entidades.*;

/**
 *
 * @author Jurgen
 */

@Named(value = "fichaControler")
@RequestScoped
public class fichaControler implements Serializable {
    
    @EJB
    private FichaTrabajadorFacadeLocal fichaFacade;
    private FichaTrabajador ftrabajador;
    
    @EJB
    private ArlFacadeLocal arlFacade;
    private Arl arl;
    private List<Arl> listaArl;
    
    @EJB 
    private EpsFacadeLocal epsFacade;
    private Eps eps;
    private List<Eps> listaEps;
    
    @EJB
    private FondoDePesionFacadeLocal fondoFacade;
    private FondoDePesion fpension;
    private List<FondoDePesion> listaFondo;
    
    @EJB
    private SucursalesFacadeLocal sucursalFacade;
    private Sucursales sucursal;
    private List<Sucursales> listasucursal;

    @EJB
    private HorariosFacadeLocal horariosFacade;
    private Horarios horarios;
    private List<Horarios> listaHorarios;
    
    @EJB
    private GruposSanguineosFacadeLocal grupoFacade;
    private GruposSanguineos gsanguineos;
    private List<GruposSanguineos> listagrupos;
    
    @EJB
    private CursoalturasFacadeLocal cursosFacade;
    private Cursoalturas cursos;
    private List<Cursoalturas> listacursos;
    
    @EJB
    private SegurosocialFacadeLocal seguroFacade;
    private Segurosocial seguro;
    private List<Segurosocial> listaseguro;
    
    @EJB
    private EstadocivilFacadeLocal estadoFacade;
    private Estadocivil estado;
    private List<Estadocivil> listaestado;
    
    @EJB
    private UsuariosFacadeLocal usuarioFacade;
    private Usuarios usuario;
    private List<Usuarios> listaUsuarios;
    
    @PostConstruct // <-- ahí estaba en el error, le faltaba la etiqueda PostConstruct
    public void init() {
        ftrabajador = new FichaTrabajador();
        arl = new Arl();
        eps = new Eps();
        fpension = new FondoDePesion();
        sucursal = new Sucursales();
        horarios = new Horarios();
        gsanguineos = new  GruposSanguineos();
        cursos = new Cursoalturas();
        seguro = new Segurosocial();
        estado = new Estadocivil();
        usuario = new Usuarios();
        listaArl = arlFacade.findAll();
        listaEps = epsFacade.findAll();
        listaFondo = fondoFacade.findAll();
        listasucursal = sucursalFacade.findAll();
        listaHorarios = horariosFacade.findAll();
        listagrupos = grupoFacade.findAll();
        listacursos = cursosFacade.findAll();
        listaseguro = seguroFacade.findAll();
        listaestado = estadoFacade.findAll(); 
        listaUsuarios = usuarioFacade.findAll();
    }
    
    public fichaControler() {
    }

    public FichaTrabajador getFtrabajador() {
        return ftrabajador;
    }

    public void setFtrabajador(FichaTrabajador ftrabajador) {
        this.ftrabajador = ftrabajador;
    }

    public Arl getArl() {
        return arl;
    }

    public void setArl(Arl arl) {
        this.arl = arl;
    }

    public List<Arl> getListaArl() {
        return listaArl;
    }

    public void setListaArl(List<Arl> listaArl) {
        this.listaArl = listaArl;
    }

    public Eps getEps() {
        return eps;
    }

    public void setEps(Eps eps) {
        this.eps = eps;
    }

    public List<Eps> getListaEps() {
        return listaEps;
    }

    public void setListaEps(List<Eps> listaEps) {
        this.listaEps = listaEps;
    }

    public FondoDePesion getFpension() {
        return fpension;
    }

    public void setFpension(FondoDePesion fpension) {
        this.fpension = fpension;
    }

    public List<FondoDePesion> getListaFondo() {
        return listaFondo;
    }

    public void setListaFondo(List<FondoDePesion> listaFondo) {
        this.listaFondo = listaFondo;
    }

    public Sucursales getSucursal() {
        return sucursal;
    }

    public void setSucursal(Sucursales sucursal) {
        this.sucursal = sucursal;
    }

    public List<Sucursales> getListasucursal() {
        return listasucursal;
    }

    public void setListasucursal(List<Sucursales> listasucursal) {
        this.listasucursal = listasucursal;
    }

    public Horarios getHorarios() {
        return horarios;
    }

    public void setHorarios(Horarios horarios) {
        this.horarios = horarios;
    }

    public List<Horarios> getListaHorarios() {
        return listaHorarios;
    }

    public void setListaHorarios(List<Horarios> listaHorarios) {
        this.listaHorarios = listaHorarios;
    }

    public GruposSanguineos getGsanguineos() {
        return gsanguineos;
    }

    public void setGsanguineos(GruposSanguineos gsanguineos) {
        this.gsanguineos = gsanguineos;
    }

    public List<GruposSanguineos> getListagrupos() {
        return listagrupos;
    }

    public void setListagrupos(List<GruposSanguineos> listagrupos) {
        this.listagrupos = listagrupos;
    }

    public Cursoalturas getCursos() {
        return cursos;
    }

    public void setCursos(Cursoalturas cursos) {
        this.cursos = cursos;
    }

    public List<Cursoalturas> getListacursos() {
        return listacursos;
    }

    public void setListacursos(List<Cursoalturas> listacursos) {
        this.listacursos = listacursos;
    }

    public Segurosocial getSeguro() {
        return seguro;
    }

    public void setSeguro(Segurosocial seguro) {
        this.seguro = seguro;
    }

    public List<Segurosocial> getListaseguro() {
        return listaseguro;
    }

    public void setListaseguro(List<Segurosocial> listaseguro) {
        this.listaseguro = listaseguro;
    }

    public Estadocivil getEstado() {
        return estado;
    }

    public void setEstado(Estadocivil estado) {
        this.estado = estado;
    }

    public List<Estadocivil> getListaestado() {
        return listaestado;
    }

    public void setListaestado(List<Estadocivil> listaestado) {
        this.listaestado = listaestado;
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

    public List<FichaTrabajador> listarFicha(FichaTrabajador  ft) {
        List<FichaTrabajador> listaF = null;
        try {
            listaF = fichaFacade.findAll();
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
        return listaF ;
    }
    
    public List<FichaTrabajador> listarFichaTrabajador(int idUser) {
        Usuarios user = null;
        List<FichaTrabajador> listaR = null;
        try {
            user = usuarioFacade.find(idUser);
            listaR = fichaFacade.RUsuario(idUser);
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", "¡Se ha generado un error! "));
        }
        return listaR;
    }
    
    public void removerFtrabajador(FichaTrabajador ftrabajador) {
        try {
            fichaFacade.remove(ftrabajador);
                        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha eliminado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
    }
    
    public void registrarFicha() {
        try {
            ftrabajador.setARLIdFK(arl);
            ftrabajador.setEPSIdFK(eps);
            ftrabajador.setFondodePensionIdFK(fpension);
            ftrabajador.setSucursalesIdFK(sucursal);
            ftrabajador.setGrupoSanguineoIdFK(gsanguineos);
            ftrabajador.setCursoAlturaIdFK(cursos);
            ftrabajador.setSeguroSocialIdFK(seguro);
            ftrabajador.setEstadoCivilIdFK(estado);
            ftrabajador.setUsuariosIdFK(usuario);
            fichaFacade.create(ftrabajador);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha registrado exitosamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " Se Ha generado un error! "));
        }
    } 
    
    public void editarUsuario() {
        try {
            ftrabajador.setARLIdFK(arl);
            ftrabajador.setEPSIdFK(eps);
            ftrabajador.setFondodePensionIdFK(fpension);
            ftrabajador.setSucursalesIdFK(sucursal);
            ftrabajador.setGrupoSanguineoIdFK(gsanguineos);
            ftrabajador.setCursoAlturaIdFK(cursos);
            ftrabajador.setSeguroSocialIdFK(seguro);
            ftrabajador.setEstadoCivilIdFK(estado);
            ftrabajador.setUsuariosIdFK(usuario);
            fichaFacade.edit(ftrabajador);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Aviso:", " ¡Se ha actualizado correctamente! "));
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡Se ha generado un error! "));
        }
    }
    public String consultarUsuario(FichaTrabajador tra){
        try{
            ftrabajador = fichaFacade.find(tra.getIdfichatrabajador());
        }catch (Exception e){
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡No Se Ha Podido Realizar La Consulta Correctamente! "));
        }
        return "actualizarficha";
    }
    public String consultarUsuario2(FichaTrabajador tra){
        try{
            ftrabajador = fichaFacade.find(tra.getIdfichatrabajador());
        }catch (Exception e){
            FacesContext.getCurrentInstance().addMessage(null, 
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error:", " ¡No Se Ha Podido Realizar La Consulta Correctamente! "));
        }
        return "vermas";
    }
    
    public List<FichaTrabajador> listarFTrabajador(int idUser) {
        Usuarios user = null;
        List<FichaTrabajador> listaR = null;
        try {
            user = usuarioFacade.find(idUser);
            listaR = fichaFacade.RUsuario(idUser);

        } catch (Exception e) {
        FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,"Error:"," ¡Se ha generado un error! "));
        }
        return listaR;
    }
}