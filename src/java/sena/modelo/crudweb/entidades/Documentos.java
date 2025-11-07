/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.entidades;

import java.io.Serializable;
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
import javax.validation.constraints.Size;

/**
 *
 * @author Jurgen
 */
@Entity
@Table(name = "documentos")
@NamedQueries({
    @NamedQuery(name = "Documentos.findAll", query = "SELECT d FROM Documentos d")
    , @NamedQuery(name = "Documentos.findByIdDocumentos", query = "SELECT d FROM Documentos d WHERE d.idDocumentos = :idDocumentos")
    , @NamedQuery(name = "Documentos.findByNombredelArchivo", query = "SELECT d FROM Documentos d WHERE d.nombredelArchivo = :nombredelArchivo")
    , @NamedQuery(name = "Documentos.findByRutadelArchivo", query = "SELECT d FROM Documentos d WHERE d.rutadelArchivo = :rutadelArchivo")
    , @NamedQuery(name = "Documentos.findByTipodeArchivo", query = "SELECT d FROM Documentos d WHERE d.tipodeArchivo = :tipodeArchivo")})
public class Documentos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Documentos")
    private Integer idDocumentos;
    @Size(max = 100)
    @Column(name = "Nombre_del_Archivo")
    private String nombredelArchivo;
    @Size(max = 100)
    @Column(name = "Ruta_del_Archivo")
    private String rutadelArchivo;
    @Size(max = 45)
    @Column(name = "Tipo_de_Archivo")
    private String tipodeArchivo;
    @JoinColumn(name = "tipo_de_documento_Id_FK", referencedColumnName = "Id_Tipo_de_Documento")
    @ManyToOne
    private TipoDeExcusa tipodedocumentoIdFK;
    @JoinColumn(name = "Usuarios_Id_FK", referencedColumnName = "Id_Usuarios")
    @ManyToOne
    private Usuarios usuariosIdFK;

    public Documentos() {
    }

    public Documentos(Integer idDocumentos) {
        this.idDocumentos = idDocumentos;
    }

    public Integer getIdDocumentos() {
        return idDocumentos;
    }

    public void setIdDocumentos(Integer idDocumentos) {
        this.idDocumentos = idDocumentos;
    }

    public String getNombredelArchivo() {
        return nombredelArchivo;
    }

    public void setNombredelArchivo(String nombredelArchivo) {
        this.nombredelArchivo = nombredelArchivo;
    }

    public String getRutadelArchivo() {
        return rutadelArchivo;
    }

    public void setRutadelArchivo(String rutadelArchivo) {
        this.rutadelArchivo = rutadelArchivo;
    }

    public String getTipodeArchivo() {
        return tipodeArchivo;
    }

    public void setTipodeArchivo(String tipodeArchivo) {
        this.tipodeArchivo = tipodeArchivo;
    }

    public TipoDeExcusa getTipodedocumentoIdFK() {
        return tipodedocumentoIdFK;
    }

    public void setTipodedocumentoIdFK(TipoDeExcusa tipodedocumentoIdFK) {
        this.tipodedocumentoIdFK = tipodedocumentoIdFK;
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
        hash += (idDocumentos != null ? idDocumentos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Documentos)) {
            return false;
        }
        Documentos other = (Documentos) object;
        if ((this.idDocumentos == null && other.idDocumentos != null) || (this.idDocumentos != null && !this.idDocumentos.equals(other.idDocumentos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.Documentos[ idDocumentos=" + idDocumentos + " ]";
    }
    
}
