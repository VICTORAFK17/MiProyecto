/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import sena.modelo.crudweb.entidades.FondoDePesion;

/**
 *
 * @author Jurgen
 */
@Stateless
public class FondoDePesionFacade extends AbstractFacade<FondoDePesion> implements FondoDePesionFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FondoDePesionFacade() {
        super(FondoDePesion.class);
    }
    
}
