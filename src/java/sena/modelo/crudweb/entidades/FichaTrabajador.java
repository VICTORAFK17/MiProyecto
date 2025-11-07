/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

/**
 *
 * @author Jurgen
 */
@Entity
@Table(name = "ficha_trabajador")
@NamedQueries({
    @NamedQuery(name = "FichaTrabajador.findAll", query = "SELECT f FROM FichaTrabajador f")
    , @NamedQuery(name = "FichaTrabajador.findByIdfichatrabajador", query = "SELECT f FROM FichaTrabajador f WHERE f.idfichatrabajador = :idfichatrabajador")
    , @NamedQuery(name = "FichaTrabajador.findByNombres", query = "SELECT f FROM FichaTrabajador f WHERE f.nombres = :nombres")
    , @NamedQuery(name = "FichaTrabajador.findByApellidos", query = "SELECT f FROM FichaTrabajador f WHERE f.apellidos = :apellidos")
    , @NamedQuery(name = "FichaTrabajador.findByDocumento", query = "SELECT f FROM FichaTrabajador f WHERE f.documento = :documento")
    , @NamedQuery(name = "FichaTrabajador.findByCelular", query = "SELECT f FROM FichaTrabajador f WHERE f.celular = :celular")
    , @NamedQuery(name = "FichaTrabajador.findByTelefono", query = "SELECT f FROM FichaTrabajador f WHERE f.telefono = :telefono")
    , @NamedQuery(name = "FichaTrabajador.findByDireccion", query = "SELECT f FROM FichaTrabajador f WHERE f.direccion = :direccion")
    , @NamedQuery(name = "FichaTrabajador.findByBarrio", query = "SELECT f FROM FichaTrabajador f WHERE f.barrio = :barrio")
    , @NamedQuery(name = "FichaTrabajador.findByFechadeNacimiento", query = "SELECT f FROM FichaTrabajador f WHERE f.fechadeNacimiento = :fechadeNacimiento")})
public class FichaTrabajador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_ficha_trabajador")
    private Integer idfichatrabajador;
    @Size(max = 45)
    @Column(name = "Nombres")
    private String nombres;
    @Size(max = 45)
    @Column(name = "Apellidos")
    private String apellidos;
    @Column(name = "Documento")
    private Integer documento;
    @Column(name = "Celular")
    private BigInteger celular;
    @Column(name = "Telefono")
    private BigInteger telefono;
    @Size(max = 50)
    @Column(name = "Direccion")
    private String direccion;
    @Size(max = 30)
    @Column(name = "Barrio")
    private String barrio;
    @Column(name = "Fecha_de_Nacimiento")
    @Temporal(TemporalType.DATE)
    private Date fechadeNacimiento;
    @OneToMany(mappedBy = "fichaTrabajadorIdFK")
    private List<FichaTrabajadorObra> fichaTrabajadorObraList;
    @OneToMany(mappedBy = "fichaTrabajadorIdFK")
    private List<LlamadosAtencion> llamadosAtencionList;
    @JoinColumn(name = "Grupo_Sanguineo_Id_FK", referencedColumnName = "Id_Grupos_Sanguineos")
    @ManyToOne
    private GruposSanguineos grupoSanguineoIdFK;
    @JoinColumn(name = "Estado_Civil_Id_FK", referencedColumnName = "Id_Estado_Civil")
    @ManyToOne
    private Estadocivil estadoCivilIdFK;
    @JoinColumn(name = "Curso_Altura_Id_FK", referencedColumnName = "Id_Cursos_Alturas")
    @ManyToOne
    private Cursoalturas cursoAlturaIdFK;
    @JoinColumn(name = "Seguro_Social_Id_FK", referencedColumnName = "Id_Seguro_Social")
    @ManyToOne
    private Segurosocial seguroSocialIdFK;
    @JoinColumn(name = "ARL_Id_FK", referencedColumnName = "Id_ARL")
    @ManyToOne
    private Arl aRLIdFK;
    @JoinColumn(name = "EPS_Id_FK", referencedColumnName = "Id_EPS")
    @ManyToOne
    private Eps ePSIdFK;
    @JoinColumn(name = "Fondo_de_Pension_Id_FK", referencedColumnName = "Id_Fondo_de_Pesion")
    @ManyToOne
    private FondoDePesion fondodePensionIdFK;
    @JoinColumn(name = "Sucursales_Id_FK", referencedColumnName = "Id_Sucursales")
    @ManyToOne
    private Sucursales sucursalesIdFK;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;

    public FichaTrabajador() {
    }

    public FichaTrabajador(Integer idfichatrabajador) {
        this.idfichatrabajador = idfichatrabajador;
    }

    public Integer getIdfichatrabajador() {
        return idfichatrabajador;
    }

    public void setIdfichatrabajador(Integer idfichatrabajador) {
        this.idfichatrabajador = idfichatrabajador;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Integer getDocumento() {
        return documento;
    }

    public void setDocumento(Integer documento) {
        this.documento = documento;
    }

    public BigInteger getCelular() {
        return celular;
    }

    public void setCelular(BigInteger celular) {
        this.celular = celular;
    }

    public BigInteger getTelefono() {
        return telefono;
    }

    public void setTelefono(BigInteger telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public Date getFechadeNacimiento() {
        return fechadeNacimiento;
    }

    public void setFechadeNacimiento(Date fechadeNacimiento) {
        this.fechadeNacimiento = fechadeNacimiento;
    }

    public List<FichaTrabajadorObra> getFichaTrabajadorObraList() {
        return fichaTrabajadorObraList;
    }

    public void setFichaTrabajadorObraList(List<FichaTrabajadorObra> fichaTrabajadorObraList) {
        this.fichaTrabajadorObraList = fichaTrabajadorObraList;
    }

    public List<LlamadosAtencion> getLlamadosAtencionList() {
        return llamadosAtencionList;
    }

    public void setLlamadosAtencionList(List<LlamadosAtencion> llamadosAtencionList) {
        this.llamadosAtencionList = llamadosAtencionList;
    }

    public GruposSanguineos getGrupoSanguineoIdFK() {
        return grupoSanguineoIdFK;
    }

    public void setGrupoSanguineoIdFK(GruposSanguineos grupoSanguineoIdFK) {
        this.grupoSanguineoIdFK = grupoSanguineoIdFK;
    }

    public Estadocivil getEstadoCivilIdFK() {
        return estadoCivilIdFK;
    }

    public void setEstadoCivilIdFK(Estadocivil estadoCivilIdFK) {
        this.estadoCivilIdFK = estadoCivilIdFK;
    }

    public Cursoalturas getCursoAlturaIdFK() {
        return cursoAlturaIdFK;
    }

    public void setCursoAlturaIdFK(Cursoalturas cursoAlturaIdFK) {
        this.cursoAlturaIdFK = cursoAlturaIdFK;
    }

    public Segurosocial getSeguroSocialIdFK() {
        return seguroSocialIdFK;
    }

    public void setSeguroSocialIdFK(Segurosocial seguroSocialIdFK) {
        this.seguroSocialIdFK = seguroSocialIdFK;
    }

    public Arl getARLIdFK() {
        return aRLIdFK;
    }

    public void setARLIdFK(Arl aRLIdFK) {
        this.aRLIdFK = aRLIdFK;
    }

    public Eps getEPSIdFK() {
        return ePSIdFK;
    }

    public void setEPSIdFK(Eps ePSIdFK) {
        this.ePSIdFK = ePSIdFK;
    }

    public FondoDePesion getFondodePensionIdFK() {
        return fondodePensionIdFK;
    }

    public void setFondodePensionIdFK(FondoDePesion fondodePensionIdFK) {
        this.fondodePensionIdFK = fondodePensionIdFK;
    }

    public Sucursales getSucursalesIdFK() {
        return sucursalesIdFK;
    }

    public void setSucursalesIdFK(Sucursales sucursalesIdFK) {
        this.sucursalesIdFK = sucursalesIdFK;
    }

    public Usuarios getUsuariosIdFK() {
        return usuariosIdFK;
    }

    public void setUsuariosIdFK(Usuarios usuariosIdFK) {
        this.usuariosIdFK = usuariosIdFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idfichatrabajador != null ? idfichatrabajador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FichaTrabajador)) {
            return false;
        }
        FichaTrabajador other = (FichaTrabajador) object;
        if ((this.idfichatrabajador == null && other.idfichatrabajador != null) || (this.idfichatrabajador != null && !this.idfichatrabajador.equals(other.idfichatrabajador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.FichaTrabajador[ idfichatrabajador=" + idfichatrabajador + " ]";
    }
    
}
