/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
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
import javax.persistence.Table;
import javax.validation.constraints.Size;

/**
 *
 * @author Jurgen
 */
@Entity
@Table(name = "llamados_atencion")
@NamedQueries({
    @NamedQuery(name = "LlamadosAtencion.findAll", query = "SELECT l FROM LlamadosAtencion l")
    , @NamedQuery(name = "LlamadosAtencion.findByIdLlamadosAtencion", query = "SELECT l FROM LlamadosAtencion l WHERE l.idLlamadosAtencion = :idLlamadosAtencion")
    , @NamedQuery(name = "LlamadosAtencion.findByDescripcionLlamados", query = "SELECT l FROM LlamadosAtencion l WHERE l.descripcionLlamados = :descripcionLlamados")})
public class LlamadosAtencion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Llamados_Atencion")
    private Integer idLlamadosAtencion;
    @Size(max = 1000)
    @Column(name = "Descripcion_Llamados")
    private String descripcionLlamados;
    @JoinColumn(name = "Tipo_de_Llamado_Id", referencedColumnName = "Id_Tipo_Llamado")
    @ManyToOne
    private TipoDeLlamado tipodeLlamadoId;
    @JoinColumn(name = "FichaTrabajador_Id_FK", referencedColumnName = "Id_ficha_trabajador")
    @ManyToOne
    private FichaTrabajador fichaTrabajadorIdFK;

    public LlamadosAtencion() {
    }

    public LlamadosAtencion(Integer idLlamadosAtencion) {
        this.idLlamadosAtencion = idLlamadosAtencion;
    }

    public Integer getIdLlamadosAtencion() {
        return idLlamadosAtencion;
    }

    public void setIdLlamadosAtencion(Integer idLlamadosAtencion) {
        this.idLlamadosAtencion = idLlamadosAtencion;
    }

    public String getDescripcionLlamados() {
        return descripcionLlamados;
    }

    public void setDescripcionLlamados(String descripcionLlamados) {
        this.descripcionLlamados = descripcionLlamados;
    }

    public TipoDeLlamado getTipodeLlamadoId() {
        return tipodeLlamadoId;
    }

    public void setTipodeLlamadoId(TipoDeLlamado tipodeLlamadoId) {
        this.tipodeLlamadoId = tipodeLlamadoId;
    }

    public FichaTrabajador getFichaTrabajadorIdFK() {
        return fichaTrabajadorIdFK;
    }

    public void setFichaTrabajadorIdFK(FichaTrabajador fichaTrabajadorIdFK) {
        this.fichaTrabajadorIdFK = fichaTrabajadorIdFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLlamadosAtencion != null ? idLlamadosAtencion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof LlamadosAtencion)) {
            return false;
        }
        LlamadosAtencion other = (LlamadosAtencion) object;
        if ((this.idLlamadosAtencion == null && other.idLlamadosAtencion != null) || (this.idLlamadosAtencion != null && !this.idLlamadosAtencion.equals(other.idLlamadosAtencion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.LlamadosAtencion[ idLlamadosAtencion=" + idLlamadosAtencion + " ]";
    }
    
}
