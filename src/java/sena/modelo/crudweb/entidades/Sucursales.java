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
@Table(name = "sucursales")
@NamedQueries({
    @NamedQuery(name = "Sucursales.findAll", query = "SELECT s FROM Sucursales s")
    , @NamedQuery(name = "Sucursales.findByIdSucursales", query = "SELECT s FROM Sucursales s WHERE s.idSucursales = :idSucursales")
    , @NamedQuery(name = "Sucursales.findByCuidad", query = "SELECT s FROM Sucursales s WHERE s.cuidad = :cuidad")
    , @NamedQuery(name = "Sucursales.findByDepartamento", query = "SELECT s FROM Sucursales s WHERE s.departamento = :departamento")
    , @NamedQuery(name = "Sucursales.findByDireccionSucursal", query = "SELECT s FROM Sucursales s WHERE s.direccionSucursal = :direccionSucursal")
    , @NamedQuery(name = "Sucursales.findByTelefono", query = "SELECT s FROM Sucursales s WHERE s.telefono = :telefono")})
public class Sucursales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Sucursales")
    private Integer idSucursales;
    @Size(max = 20)
    @Column(name = "Cuidad")
    private String cuidad;
    @Size(max = 30)
    @Column(name = "Departamento")
    private String departamento;
    @Size(max = 50)
    @Column(name = "Direccion_Sucursal")
    private String direccionSucursal;
    @Column(name = "Telefono")
    private Integer telefono;
    @OneToMany(mappedBy = "sucursalesIdFK")
    private List<FichaObra> fichaObraList;
    @OneToMany(mappedBy = "sucursalesIdFK")
    private List<FichaTrabajador> fichaTrabajadorList;

    public Sucursales() {
    }

    public Sucursales(Integer idSucursales) {
        this.idSucursales = idSucursales;
    }

    public Integer getIdSucursales() {
        return idSucursales;
    }

    public void setIdSucursales(Integer idSucursales) {
        this.idSucursales = idSucursales;
    }

    public String getCuidad() {
        return cuidad;
    }

    public void setCuidad(String cuidad) {
        this.cuidad = cuidad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDireccionSucursal() {
        return direccionSucursal;
    }

    public void setDireccionSucursal(String direccionSucursal) {
        this.direccionSucursal = direccionSucursal;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public List<FichaObra> getFichaObraList() {
        return fichaObraList;
    }

    public void setFichaObraList(List<FichaObra> fichaObraList) {
        this.fichaObraList = fichaObraList;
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
        hash += (idSucursales != null ? idSucursales.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Sucursales)) {
            return false;
        }
        Sucursales other = (Sucursales) object;
        if ((this.idSucursales == null && other.idSucursales != null) || (this.idSucursales != null && !this.idSucursales.equals(other.idSucursales))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Sucursales[ idSucursales=" + idSucursales + " ]";
    }
    
}
