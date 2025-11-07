/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import sena.modelo.crudweb.entidades.LlamadosAtencion;

/**
 *
 * @author Jurgen
 */
@Stateless
public class LlamadosAtencionFacade extends AbstractFacade<LlamadosAtencion> implements LlamadosAtencionFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public LlamadosAtencionFacade() {
        super(LlamadosAtencion.class);
    }

    @Override
    public List<LlamadosAtencion> RUsuario(int idUser) {
    List<LlamadosAtencion> listaA = null;
        try {
            Query query = em.createQuery("SELECT l FROM LlamadosAtencion l WHERE l.fichaTrabajadorIdFK.usuariosIdFK.idUsuarios = :idUser");
            query.setParameter("idUser", idUser);
            listaA = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return listaA;
    }
    
}
