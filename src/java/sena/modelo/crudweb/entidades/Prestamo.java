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
@Table(name = "prestamo")
@NamedQueries({
    @NamedQuery(name = "Prestamo.findAll", query = "SELECT p FROM Prestamo p")
    , @NamedQuery(name = "Prestamo.findByIdPrestamo", query = "SELECT p FROM Prestamo p WHERE p.idPrestamo = :idPrestamo")
    , @NamedQuery(name = "Prestamo.findByFechadeEntrega", query = "SELECT p FROM Prestamo p WHERE p.fechadeEntrega = :fechadeEntrega")
    , @NamedQuery(name = "Prestamo.findByFechadeSalida", query = "SELECT p FROM Prestamo p WHERE p.fechadeSalida = :fechadeSalida")})
public class Prestamo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Prestamo")
    private Integer idPrestamo;
    @Column(name = "Fecha_de_Entrega")
    @Temporal(TemporalType.DATE)
    private Date fechadeEntrega;
    @Column(name = "Fecha_de_Salida")
    @Temporal(TemporalType.DATE)
    private Date fechadeSalida;
    @JoinColumn(name = "Elemento_Id_FK", referencedColumnName = "Id_Elemento")
    @ManyToOne
    private Inventario elementoIdFK;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;

    public Prestamo() {
    }

    public Prestamo(Integer idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Integer getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(Integer idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Date getFechadeEntrega() {
        return fechadeEntrega;
    }

    public void setFechadeEntrega(Date fechadeEntrega) {
        this.fechadeEntrega = fechadeEntrega;
    }

    public Date getFechadeSalida() {
        return fechadeSalida;
    }

    public void setFechadeSalida(Date fechadeSalida) {
        this.fechadeSalida = fechadeSalida;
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
        hash += (idPrestamo != null ? idPrestamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Prestamo)) {
            return false;
        }
        Prestamo other = (Prestamo) object;
        if ((this.idPrestamo == null && other.idPrestamo != null) || (this.idPrestamo != null && !this.idPrestamo.equals(other.idPrestamo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Prestamo[ idPrestamo=" + idPrestamo + " ]";
    }
    
}
