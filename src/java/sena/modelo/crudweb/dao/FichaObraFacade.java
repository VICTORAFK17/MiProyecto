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
import sena.modelo.crudweb.entidades.FichaObra;

/**
 *
 * @author Jurgen
 */
@Stateless
public class FichaObraFacade extends AbstractFacade<FichaObra> implements FichaObraFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public FichaObraFacade() {
        super(FichaObra.class);
    }   
}