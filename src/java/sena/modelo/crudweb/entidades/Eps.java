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
@Table(name = "eps")
@NamedQueries({
    @NamedQuery(name = "Eps.findAll", query = "SELECT e FROM Eps e")
    , @NamedQuery(name = "Eps.findByIdEPS", query = "SELECT e FROM Eps e WHERE e.idEPS = :idEPS")
    , @NamedQuery(name = "Eps.findByEps", query = "SELECT e FROM Eps e WHERE e.eps = :eps")})
public class Eps implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_EPS")
    private Integer idEPS;
    @Size(max = 50)
    @Column(name = "EPS")
    private String eps;
    @OneToMany(mappedBy = "ePSIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public Eps() {
    }

    public Eps(Integer idEPS) {
        this.idEPS = idEPS;
    }

    public Integer getIdEPS() {
        return idEPS;
    }

    public void setIdEPS(Integer idEPS) {
        this.idEPS = idEPS;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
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
        hash += (idEPS != null ? idEPS.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Eps)) {
            return false;
        }
        Eps other = (Eps) object;
        if ((this.idEPS == null && other.idEPS != null) || (this.idEPS != null && !this.idEPS.equals(other.idEPS))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Eps[ idEPS=" + idEPS + " ]";
    }
    
}
