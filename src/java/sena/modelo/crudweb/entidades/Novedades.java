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
@Table(name = "novedades")
@NamedQueries({
    @NamedQuery(name = "Novedades.findAll", query = "SELECT n FROM Novedades n")
    , @NamedQuery(name = "Novedades.findByIdNovedades", query = "SELECT n FROM Novedades n WHERE n.idNovedades = :idNovedades")
    , @NamedQuery(name = "Novedades.findByDescripcionNovedades", query = "SELECT n FROM Novedades n WHERE n.descripcionNovedades = :descripcionNovedades")})
public class Novedades implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Novedades")
    private Integer idNovedades;
    @Size(max = 1000)
    @Column(name = "Descripcion_Novedades")
    private String descripcionNovedades;
    @JoinColumn(name = "Elemento_Id_FK", referencedColumnName = "Id_Elemento")
    @ManyToOne
    private Inventario elementoIdFK;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;

    public Novedades() {
    }

    public Novedades(Integer idNovedades) {
        this.idNovedades = idNovedades;
    }

    public Integer getIdNovedades() {
        return idNovedades;
    }

    public void setIdNovedades(Integer idNovedades) {
        this.idNovedades = idNovedades;
    }

    public String getDescripcionNovedades() {
        return descripcionNovedades;
    }

    public void setDescripcionNovedades(String descripcionNovedades) {
        this.descripcionNovedades = descripcionNovedades;
    }

    public Inventario getElementoIdFK() {
        return elementoIdFK;
    }

    public void setElementoIdFK(Inventario elementoIdFK) {
        this.elementoIdFK = elementoIdFK;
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
        hash += (idNovedades != null ? idNovedades.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Novedades)) {
            return false;
        }
        Novedades other = (Novedades) object;
        if ((this.idNovedades == null && other.idNovedades != null) || (this.idNovedades != null && !this.idNovedades.equals(other.idNovedades))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Novedades[ idNovedades=" + idNovedades + " ]";
    }
    
}
