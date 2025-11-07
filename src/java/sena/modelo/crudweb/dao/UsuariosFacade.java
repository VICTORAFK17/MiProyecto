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
import sena.modelo.crudweb.entidades.Usuarios;

/**
 *
 * @author Jurgen
 */
@Stateless
public class UsuariosFacade extends AbstractFacade<Usuarios> implements UsuariosFacadeLocal {

    @PersistenceContext(unitName = "WISPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public UsuariosFacade() {
        super(Usuarios.class);
    }

    @Override
    public Usuarios login(Usuarios user) {
        Usuarios usuario = null;
        try {
            Query query = em.createQuery("SELECT u FROM Usuarios u WHERE u.correo = :email AND u.contraseña = :pass" );
            query.setParameter("email", user.getCorreo());
            query.setParameter("pass", user.getContraseña());
            List<Usuarios> list = query.getResultList();
            if (!list.isEmpty()) {
                usuario = list.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return usuario;
    }
    
    @Override
    public Usuarios buscarCorreo(Object correo) {
        Usuarios usuario = null;
        try {
            Query query = em.createQuery("SELECT u FROM Usuarios u WHERE u.correo = :email");
            query.setParameter("email", correo);
            List<Usuarios> list = query.getResultList();
            if (!list.isEmpty()) {
                usuario = list.get(0);
            }
        } catch (Exception e) {
            throw e;
        }
        return usuario;
        
    }
    
}
