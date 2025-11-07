/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import sena.modelo.crudweb.entidades.Segurosocial;

/**
 *
 * @author Jurgen
 */
@Stateless
public class SegurosocialFacade extends AbstractFacade<Segurosocial> implements SegurosocialFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public SegurosocialFacade() {
        super(Segurosocial.class);
    }
    
}
