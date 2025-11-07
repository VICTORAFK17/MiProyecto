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
@Table(name = "tipo_elemento")
@NamedQueries({
    @NamedQuery(name = "TipoElemento.findAll", query = "SELECT t FROM TipoElemento t")
    , @NamedQuery(name = "TipoElemento.findByIdTipoElemento", query = "SELECT t FROM TipoElemento t WHERE t.idTipoElemento = :idTipoElemento")
    , @NamedQuery(name = "TipoElemento.findByTipo", query = "SELECT t FROM TipoElemento t WHERE t.tipo = :tipo")})
public class TipoElemento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Tipo_Elemento")
    private Integer idTipoElemento;
    @Size(max = 20)
    @Column(name = "Tipo")
    private String tipo;
    @OneToMany(mappedBy = "tipodeElementoIdFK")
    private List<Inventario> inventarioList;

    public TipoElemento() {
    }

    public TipoElemento(Integer idTipoElemento) {
        this.idTipoElemento = idTipoElemento;
    }

    public Integer getIdTipoElemento() {
        return idTipoElemento;
    }

    public void setIdTipoElemento(Integer idTipoElemento) {
        this.idTipoElemento = idTipoElemento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Inventario> getInventarioList() {
        return inventarioList;
    }

    public void setInventarioList(List<Inventario> inventarioList) {
        this.inventarioList = inventarioList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipoElemento != null ? idTipoElemento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TipoElemento)) {
            return false;
        }
        TipoElemento other = (TipoElemento) object;
        if ((this.idTipoElemento == null && other.idTipoElemento != null) || (this.idTipoElemento != null && !this.idTipoElemento.equals(other.idTipoElemento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.TipoElemento[ idTipoElemento=" + idTipoElemento + " ]";
    }
    
}
