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
@Table(name = "segurosocial")
@NamedQueries({
    @NamedQuery(name = "Segurosocial.findAll", query = "SELECT s FROM Segurosocial s")
    , @NamedQuery(name = "Segurosocial.findByIdSeguroSocial", query = "SELECT s FROM Segurosocial s WHERE s.idSeguroSocial = :idSeguroSocial")
    , @NamedQuery(name = "Segurosocial.findBySeguro", query = "SELECT s FROM Segurosocial s WHERE s.seguro = :seguro")})
public class Segurosocial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Seguro_Social")
    private Integer idSeguroSocial;
    @Size(max = 45)
    @Column(name = "Seguro")
    private String seguro;
    @OneToMany(mappedBy = "seguroSocialIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public Segurosocial() {
    }

    public Segurosocial(Integer idSeguroSocial) {
        this.idSeguroSocial = idSeguroSocial;
    }

    public Integer getIdSeguroSocial() {
        return idSeguroSocial;
    }

    public void setIdSeguroSocial(Integer idSeguroSocial) {
        this.idSeguroSocial = idSeguroSocial;
    }

    public String getSeguro() {
        return seguro;
    }

    public void setSeguro(String seguro) {
        this.seguro = seguro;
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
        hash += (idSeguroSocial != null ? idSeguroSocial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Segurosocial)) {
            return false;
        }
        Segurosocial other = (Segurosocial) object;
        if ((this.idSeguroSocial == null && other.idSeguroSocial != null) || (this.idSeguroSocial != null && !this.idSeguroSocial.equals(other.idSeguroSocial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Segurosocial[ idSeguroSocial=" + idSeguroSocial + " ]";
    }
    
}
