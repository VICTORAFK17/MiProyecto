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
import sena.modelo.crudweb.entidades.FichaTrabajadorObra;

/**
 *
 * @author Jurgen
 */
@Stateless
public class FichaTrabajadorObraFacade extends AbstractFacade<FichaTrabajadorObra> implements FichaTrabajadorObraFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FichaTrabajadorObraFacade() {
        super(FichaTrabajadorObra.class);
    }

    @Override
    public List<FichaTrabajadorObra> RUsuario(int idUser) {
        List<FichaTrabajadorObra> listaR = null;
        try {
            Query query = em.createQuery("SELECT f FROM FichaTrabajadorObra f WHERE f.fichaTrabajadorIdFK.usuariosIdFK.idUsuarios = :idUser");
            query.setParameter("idUser", idUser);
            listaR = query.getResultList();
        } catch (Exception e) {
            throw e;
        }
        return listaR;
    }
    
}
