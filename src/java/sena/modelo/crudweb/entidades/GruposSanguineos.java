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
@Table(name = "grupos_sanguineos")
@NamedQueries({
    @NamedQuery(name = "GruposSanguineos.findAll", query = "SELECT g FROM GruposSanguineos g")
    , @NamedQuery(name = "GruposSanguineos.findByIdGruposSanguineos", query = "SELECT g FROM GruposSanguineos g WHERE g.idGruposSanguineos = :idGruposSanguineos")
    , @NamedQuery(name = "GruposSanguineos.findByGrupoSanguineo", query = "SELECT g FROM GruposSanguineos g WHERE g.grupoSanguineo = :grupoSanguineo")})
public class GruposSanguineos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Grupos_Sanguineos")
    private Integer idGruposSanguineos;
    @Size(max = 45)
    @Column(name = "Grupo_Sanguineo")
    private String grupoSanguineo;
    @OneToMany(mappedBy = "grupoSanguineoIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public GruposSanguineos() {
    }

    public GruposSanguineos(Integer idGruposSanguineos) {
        this.idGruposSanguineos = idGruposSanguineos;
    }

    public Integer getIdGruposSanguineos() {
        return idGruposSanguineos;
    }

    public void setIdGruposSanguineos(Integer idGruposSanguineos) {
        this.idGruposSanguineos = idGruposSanguineos;
    }

    public String getGrupoSanguineo() {
        return grupoSanguineo;
    }

    public void setGrupoSanguineo(String grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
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
        hash += (idGruposSanguineos != null ? idGruposSanguineos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof GruposSanguineos)) {
            return false;
        }
        GruposSanguineos other = (GruposSanguineos) object;
        if ((this.idGruposSanguineos == null && other.idGruposSanguineos != null) || (this.idGruposSanguineos != null && !this.idGruposSanguineos.equals(other.idGruposSanguineos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.GruposSanguineos[ idGruposSanguineos=" + idGruposSanguineos + " ]";
    }
    
}
