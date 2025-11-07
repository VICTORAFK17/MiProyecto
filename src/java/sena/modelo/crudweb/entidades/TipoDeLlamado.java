/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

/**
 *
 * @author Jurgen
 */
@Entity
@Table(name = "tipo_de_llamado")
@NamedQueries({
    @NamedQuery(name = "TipoDeLlamado.findAll", query = "SELECT t FROM TipoDeLlamado t")
    , @NamedQuery(name = "TipoDeLlamado.findByIdTipoLlamado", query = "SELECT t FROM TipoDeLlamado t WHERE t.idTipoLlamado = :idTipoLlamado")
    , @NamedQuery(name = "TipoDeLlamado.findByLlamado", query = "SELECT t FROM TipoDeLlamado t WHERE t.llamado = :llamado")})
public class TipoDeLlamado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Tipo_Llamado")
    private Integer idTipoLlamado;
    @Size(max = 50)
    @Column(name = "Llamado")
    private String llamado;
    @OneToMany(mappedBy = "tipodeLlamadoId")
    private List<LlamadosAtencion> llamadosAtencionList;

    public TipoDeLlamado() {
    }

    public TipoDeLlamado(Integer idTipoLlamado) {
        this.idTipoLlamado = idTipoLlamado;
    }

    public Integer getIdTipoLlamado() {
        return idTipoLlamado;
    }

    public void setIdTipoLlamado(Integer idTipoLlamado) {
        this.idTipoLlamado = idTipoLlamado;
    }

    public String getLlamado() {
        return llamado;
    }

    public void setLlamado(String llamado) {
        this.llamado = llamado;
    }

    public List<LlamadosAtencion> getLlamadosAtencionList() {
        return llamadosAtencionList;
    }

    public void setLlamadosAtencionList(List<LlamadosAtencion> llamadosAtencionList) {
        this.llamadosAtencionList = llamadosAtencionList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoLlamado != null ? idTipoLlamado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TipoDeLlamado)) {
            return false;
        }
        TipoDeLlamado other = (TipoDeLlamado) object;
        if ((this.idTipoLlamado == null && other.idTipoLlamado != null) || (this.idTipoLlamado != null && !this.idTipoLlamado.equals(other.idTipoLlamado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.TipoDeLlamado[ idTipoLlamado=" + idTipoLlamado + " ]";
    }
    
}
