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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "inventario")
@NamedQueries({
    @NamedQuery(name = "Inventario.findAll", query = "SELECT i FROM Inventario i")
    , @NamedQuery(name = "Inventario.findByIdElemento", query = "SELECT i FROM Inventario i WHERE i.idElemento = :idElemento")
    , @NamedQuery(name = "Inventario.findByCantidad", query = "SELECT i FROM Inventario i WHERE i.cantidad = :cantidad")
    , @NamedQuery(name = "Inventario.findByElemento", query = "SELECT i FROM Inventario i WHERE i.elemento = :elemento")
    , @NamedQuery(name = "Inventario.findBySerial", query = "SELECT i FROM Inventario i WHERE i.serial = :serial")})
public class Inventario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Elemento")
    private Integer idElemento;
    @Column(name = "Cantidad")
    private Integer cantidad;
    @Size(max = 30)
    @Column(name = "Elemento")
    private String elemento;
    @Column(name = "Serial")
    private Integer serial;
    @OneToMany(mappedBy = "elementoIdFK")
    private List<Prestamo> prestamoList;
    @OneToMany(mappedBy = "elementoIdFK")
    private List<Novedades> novedadesList;
    @JoinColumn(name = "Tipo_de_Elemento_Id_FK", referencedColumnName = "Id_Tipo_Elemento")
    @ManyToOne
    private TipoElemento tipodeElementoIdFK;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;

    public Inventario() {
    }

    public Inventario(Integer idElemento) {
        this.idElemento = idElemento;
    }

    public Integer getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(Integer idElemento) {
        this.idElemento = idElemento;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    public Integer getSerial() {
        return serial;
    }

    public void setSerial(Integer serial) {
        this.serial = serial;
    }

    public List<Prestamo> getPrestamoList() {
        return prestamoList;
    }

    public void setPrestamoList(List<Prestamo> prestamoList) {
        this.prestamoList = prestamoList;
    }

    public List<Novedades> getNovedadesList() {
        return novedadesList;
    }

    public void setNovedadesList(List<Novedades> novedadesList) {
        this.novedadesList = novedadesList;
    }

    public TipoElemento getTipodeElementoIdFK() {
        return tipodeElementoIdFK;
    }

    public void setTipodeElementoIdFK(TipoElemento tipodeElementoIdFK) {
        this.tipodeElementoIdFK = tipodeElementoIdFK;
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
        hash += (idElemento != null ? idElemento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Inventario)) {
            return false;
        }
        Inventario other = (Inventario) object;
        if ((this.idElemento == null && other.idElemento != null) || (this.idElemento != null && !this.idElemento.equals(other.idElemento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Inventario[ idElemento=" + idElemento + " ]";
    }
    
}
