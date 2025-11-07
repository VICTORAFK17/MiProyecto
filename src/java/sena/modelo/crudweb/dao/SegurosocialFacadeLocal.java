/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.Segurosocial;

/**
 *
 * @author Jurgen
 */
@Local
public interface SegurosocialFacadeLocal {

    void create(Segurosocial segurosocial);

    void edit(Segurosocial segurosocial);

    void remove(Segurosocial segurosocial);

    Segurosocial find(Object id);

    List<Segurosocial> findAll();

    List<Segurosocial> findRange(int[] range);

    int count();
    
}
