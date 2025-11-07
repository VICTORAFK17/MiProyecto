/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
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
@Table(name = "ficha_obra")
@NamedQueries({
    @NamedQuery(name = "FichaObra.findAll", query = "SELECT f FROM FichaObra f")
    , @NamedQuery(name = "FichaObra.findByIdObra", query = "SELECT f FROM FichaObra f WHERE f.idObra = :idObra")
    , @NamedQuery(name = "FichaObra.findByDireccionObra", query = "SELECT f FROM FichaObra f WHERE f.direccionObra = :direccionObra")
    , @NamedQuery(name = "FichaObra.findByCantidadPersonal", query = "SELECT f FROM FichaObra f WHERE f.cantidadPersonal = :cantidadPersonal")
    , @NamedQuery(name = "FichaObra.findByFechaInicio", query = "SELECT f FROM FichaObra f WHERE f.fechaInicio = :fechaInicio")
    , @NamedQuery(name = "FichaObra.findByFechaFinal", query = "SELECT f FROM FichaObra f WHERE f.fechaFinal = :fechaFinal")
    , @NamedQuery(name = "FichaObra.findByProsupuesto", query = "SELECT f FROM FichaObra f WHERE f.prosupuesto = :prosupuesto")})
public class FichaObra implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Obra")
    private Integer idObra;
    @Size(max = 50)
    @Column(name = "Direccion_Obra")
    private String direccionObra;
    @Column(name = "Cantidad_Personal")
    private Integer cantidadPersonal;
    @Column(name = "Fecha_Inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "Fecha_Final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "Prosupuesto")
    private Float prosupuesto;
    @OneToMany(mappedBy = "fichaObraIdFK")
    private List<FichaTrabajadorObra> fichaTrabajadorObraList;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;
    @JoinColumn(name = "Sucursales_Id_FK", referencedColumnName = "Id_Sucursales")
    @ManyToOne
    private Sucursales sucursalesIdFK;
    @JoinColumn(name = "Estados_Id_FK", referencedColumnName = "Id_Estado")
    @ManyToOne
    private Estados estadosIdFK;

    public FichaObra() {
    }

    public FichaObra(Integer idObra) {
        this.idObra = idObra;
    }

    public Integer getIdObra() {
        return idObra;
    }

    public void setIdObra(Integer idObra) {
        this.idObra = idObra;
    }

    public String getDireccionObra() {
        return direccionObra;
    }

    public void setDireccionObra(String direccionObra) {
        this.direccionObra = direccionObra;
    }

    public Integer getCantidadPersonal() {
        return cantidadPersonal;
    }

    public void setCantidadPersonal(Integer cantidadPersonal) {
        this.cantidadPersonal = cantidadPersonal;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFinal() {
        return fechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    public Float getProsupuesto() {
        return prosupuesto;
    }

    public void setProsupuesto(Float prosupuesto) {
        this.prosupuesto = prosupuesto;
    }

    public List<FichaTrabajadorObra> getFichaTrabajadorObraList() {
        return fichaTrabajadorObraList;
    }

    public void setFichaTrabajadorObraList(List<FichaTrabajadorObra> fichaTrabajadorObraList) {
        this.fichaTrabajadorObraList = fichaTrabajadorObraList;
    }

    public Usuarios getUsuariosIdFK() {
        return usuariosIdFK;
    }

    public void setUsuariosIdFK(Usuarios usuariosIdFK) {
        this.usuariosIdFK = usuariosIdFK;
    }

    public Sucursales getSucursalesIdFK() {
        return sucursalesIdFK;
    }

    public void setSucursalesIdFK(Sucursales sucursalesIdFK) {
        this.sucursalesIdFK = sucursalesIdFK;
    }

    public Estados getEstadosIdFK() {
        return estadosIdFK;
    }

    public void setEstadosIdFK(Estados estadosIdFK) {
        this.estadosIdFK = estadosIdFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idObra != null ? idObra.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FichaObra)) {
            return false;
        }
        FichaObra other = (FichaObra) object;
        if ((this.idObra == null && other.idObra != null) || (this.idObra != null && !this.idObra.equals(other.idObra))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.FichaObra[ idObra=" + idObra + " ]";
    }
    
}
