/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Jurgen
 */
@Entity
@Table(name = "ficha_trabajador_obra")
@NamedQueries({
    @NamedQuery(name = "FichaTrabajadorObra.findAll", query = "SELECT f FROM FichaTrabajadorObra f")
    , @NamedQuery(name = "FichaTrabajadorObra.findByIdFichaTrabajadorObra", query = "SELECT f FROM FichaTrabajadorObra f WHERE f.idFichaTrabajadorObra = :idFichaTrabajadorObra")
    , @NamedQuery(name = "FichaTrabajadorObra.findByFechaingreso", query = "SELECT f FROM FichaTrabajadorObra f WHERE f.fechaingreso = :fechaingreso")})
public class FichaTrabajadorObra implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Ficha_Trabajador_Obra")
    private Integer idFichaTrabajadorObra;
    @Column(name = "Fecha_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fechaingreso;
    @JoinColumn(name = "Horarios_Id_FK", referencedColumnName = "Id_Horario")
    @ManyToOne
    private Horarios horariosIdFK;
    @JoinColumn(name = "Ficha_Trabajador__Id_FK", referencedColumnName = "Id_ficha_trabajador")
    @ManyToOne
    private FichaTrabajador fichaTrabajadorIdFK;
    @JoinColumn(name = "Ficha_Obra_Id_FK", referencedColumnName = "Id_Obra")
    @ManyToOne
    private FichaObra fichaObraIdFK;

    public FichaTrabajadorObra() {
    }

    public FichaTrabajadorObra(Integer idFichaTrabajadorObra) {
        this.idFichaTrabajadorObra = idFichaTrabajadorObra;
    }

    public Integer getIdFichaTrabajadorObra() {
        return idFichaTrabajadorObra;
    }

    public void setIdFichaTrabajadorObra(Integer idFichaTrabajadorObra) {
        this.idFichaTrabajadorObra = idFichaTrabajadorObra;
    }

    public Date getFechaingreso() {
        return fechaingreso;
    }

    public void setFechaingreso(Date fechaingreso) {
        this.fechaingreso = fechaingreso;
    }

    public Horarios getHorariosIdFK() {
        return horariosIdFK;
    }

    public void setHorariosIdFK(Horarios horariosIdFK) {
        this.horariosIdFK = horariosIdFK;
    }

    public FichaTrabajador getFichaTrabajadorIdFK() {
        return fichaTrabajadorIdFK;
    }

    public void setFichaTrabajadorIdFK(FichaTrabajador fichaTrabajadorIdFK) {
        this.fichaTrabajadorIdFK = fichaTrabajadorIdFK;
    }

    public FichaObra getFichaObraIdFK() {
        return fichaObraIdFK;
    }

    public void setFichaObraIdFK(FichaObra fichaObraIdFK) {
        this.fichaObraIdFK = fichaObraIdFK;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFichaTrabajadorObra != null ? idFichaTrabajadorObra.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FichaTrabajadorObra)) {
            return false;
        }
        FichaTrabajadorObra other = (FichaTrabajadorObra) object;
        if ((this.idFichaTrabajadorObra == null && other.idFichaTrabajadorObra != null) || (this.idFichaTrabajadorObra != null && !this.idFichaTrabajadorObra.equals(other.idFichaTrabajadorObra))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.FichaTrabajadorObra[ idFichaTrabajadorObra=" + idFichaTrabajadorObra + " ]";
    }
    
}
