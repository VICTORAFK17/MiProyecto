/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import sena.modelo.crudweb.entidades.TipoDeLlamado;

/**
 *
 * @author Jurgen
 */
@Stateless
public class TipoDeLlamadoFacade extends AbstractFacade<TipoDeLlamado> implements TipoDeLlamadoFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public TipoDeLlamadoFacade() {
        super(TipoDeLlamado.class);
    }
    
}
