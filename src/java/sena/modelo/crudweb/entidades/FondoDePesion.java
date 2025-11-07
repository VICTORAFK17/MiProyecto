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
@Table(name = "fondo_de_pesion")
@NamedQueries({
    @NamedQuery(name = "FondoDePesion.findAll", query = "SELECT f FROM FondoDePesion f")
    , @NamedQuery(name = "FondoDePesion.findByIdFondodePesion", query = "SELECT f FROM FondoDePesion f WHERE f.idFondodePesion = :idFondodePesion")
    , @NamedQuery(name = "FondoDePesion.findByFondodePension", query = "SELECT f FROM FondoDePesion f WHERE f.fondodePension = :fondodePension")})
public class FondoDePesion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Fondo_de_Pesion")
    private Integer idFondodePesion;
    @Size(max = 20)
    @Column(name = "Fondo_de_Pension")
    private String fondodePension;
    @OneToMany(mappedBy = "fondodePensionIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public FondoDePesion() {
    }

    public FondoDePesion(Integer idFondodePesion) {
        this.idFondodePesion = idFondodePesion;
    }

    public Integer getIdFondodePesion() {
        return idFondodePesion;
    }

    public void setIdFondodePesion(Integer idFondodePesion) {
        this.idFondodePesion = idFondodePesion;
    }

    public String getFondodePension() {
        return fondodePension;
    }

    public void setFondodePension(String fondodePension) {
        this.fondodePension = fondodePension;
    }

    public List<FichaTrabajador> getFichaTrabajadorList() {
        return fichaTrabajadorList;
    }

    public void setFichaTrabajadorList(List<FichaTrabajador> fichaTrabajadorList) {
        this.fichaTrabajadorList = fichaTrabajadorList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFondodePesion != null ? idFondodePesion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FondoDePesion)) {
            return false;
        }
        FondoDePesion other = (FondoDePesion) object;
        if ((this.idFondodePesion == null && other.idFondodePesion != null) || (this.idFondodePesion != null && !this.idFondodePesion.equals(other.idFondodePesion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.FondoDePesion[ idFondodePesion=" + idFondodePesion + " ]";
    }
    
}
