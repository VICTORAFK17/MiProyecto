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
@Table(name = "tipo_de_excusa")
@NamedQueries({
    @NamedQuery(name = "TipoDeExcusa.findAll", query = "SELECT t FROM TipoDeExcusa t")
    , @NamedQuery(name = "TipoDeExcusa.findByIdTipodeDocumento", query = "SELECT t FROM TipoDeExcusa t WHERE t.idTipodeDocumento = :idTipodeDocumento")
    , @NamedQuery(name = "TipoDeExcusa.findByDocumento", query = "SELECT t FROM TipoDeExcusa t WHERE t.documento = :documento")})
public class TipoDeExcusa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "Id_Tipo_de_Documento")
    private Integer idTipodeDocumento;
    @Size(max = 20)
    @Column(name = "Documento")
    private String documento;
    @OneToMany(mappedBy = "tipodedocumentoIdFK")
    private List<Documentos> documentosList;

    public TipoDeExcusa() {
    }

    public TipoDeExcusa(Integer idTipodeDocumento) {
        this.idTipodeDocumento = idTipodeDocumento;
    }

    public Integer getIdTipodeDocumento() {
        return idTipodeDocumento;
    }

    public void setIdTipodeDocumento(Integer idTipodeDocumento) {
        this.idTipodeDocumento = idTipodeDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public List<Documentos> getDocumentosList() {
        return documentosList;
    }

    public void setDocumentosList(List<Documentos> documentosList) {
        this.documentosList = documentosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idTipodeDocumento != null ? idTipodeDocumento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TipoDeExcusa)) {
            return false;
        }
        TipoDeExcusa other = (TipoDeExcusa) object;
        if ((this.idTipodeDocumento == null && other.idTipodeDocumento != null) || (this.idTipodeDocumento != null && !this.idTipodeDocumento.equals(other.idTipodeDocumento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sena.modelo.crudweb.entidades.TipoDeExcusa[ idTipodeDocumento=" + idTipodeDocumento + " ]";
    }
    
}
