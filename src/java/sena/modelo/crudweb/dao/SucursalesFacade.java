/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import sena.modelo.crudweb.entidades.Sucursales;

/**
 *
 * @author Jurgen
 */
@Stateless
public class SucursalesFacade extends AbstractFacade<Sucursales> implements SucursalesFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public SucursalesFacade() {
        super(Sucursales.class);
    }
    
}
