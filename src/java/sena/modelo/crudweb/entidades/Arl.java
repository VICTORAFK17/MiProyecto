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
@Table(name = "arl")
@NamedQueries({
    @NamedQuery(name = "Arl.findAll", query = "SELECT a FROM Arl a")
    , @NamedQuery(name = "Arl.findByIdARL", query = "SELECT a FROM Arl a WHERE a.idARL = :idARL")
    , @NamedQuery(name = "Arl.findByArl", query = "SELECT a FROM Arl a WHERE a.arl = :arl")})
public class Arl implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_ARL")
    private Integer idARL;
    @Size(max = 50)
    @Column(name = "ARL")
    private String arl;
    @OneToMany(mappedBy = "aRLIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public Arl() {
    }

    public Arl(Integer idARL) {
        this.idARL = idARL;
    }

    public Integer getIdARL() {
        return idARL;
    }

    public void setIdARL(Integer idARL) {
        this.idARL = idARL;
    }

    public String getArl() {
        return arl;
    }

    public void setArl(String arl) {
        this.arl = arl;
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
        hash += (idARL != null ? idARL.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Arl)) {
            return false;
        }
        Arl other = (Arl) object;
        if ((this.idARL == null && other.idARL != null) || (this.idARL != null && !this.idARL.equals(other.idARL))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Arl[ idARL=" + idARL + " ]";
    }
    
}
