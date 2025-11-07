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
@Table(name = "cursoalturas")
@NamedQueries({
    @NamedQuery(name = "Cursoalturas.findAll", query = "SELECT c FROM Cursoalturas c")
    , @NamedQuery(name = "Cursoalturas.findByIdCursosAlturas", query = "SELECT c FROM Cursoalturas c WHERE c.idCursosAlturas = :idCursosAlturas")
    , @NamedQuery(name = "Cursoalturas.findByCursosDeAltura", query = "SELECT c FROM Cursoalturas c WHERE c.cursosDeAltura = :cursosDeAltura")})
public class Cursoalturas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Cursos_Alturas")
    private Integer idCursosAlturas;
    @Size(max = 45)
    @Column(name = "Cursos_De_Altura")
    private String cursosDeAltura;
    @OneToMany(mappedBy = "cursoAlturaIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public Cursoalturas() {
    }

    public Cursoalturas(Integer idCursosAlturas) {
        this.idCursosAlturas = idCursosAlturas;
    }

    public Integer getIdCursosAlturas() {
        return idCursosAlturas;
    }

    public void setIdCursosAlturas(Integer idCursosAlturas) {
        this.idCursosAlturas = idCursosAlturas;
    }

    public String getCursosDeAltura() {
        return cursosDeAltura;
    }

    public void setCursosDeAltura(String cursosDeAltura) {
        this.cursosDeAltura = cursosDeAltura;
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
        hash += (idCursosAlturas != null ? idCursosAlturas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Cursoalturas)) {
            return false;
        }
        Cursoalturas other = (Cursoalturas) object;
        if ((this.idCursosAlturas == null && other.idCursosAlturas != null) || (this.idCursosAlturas != null && !this.idCursosAlturas.equals(other.idCursosAlturas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Cursoalturas[ idCursosAlturas=" + idCursosAlturas + " ]";
    }
    
}
