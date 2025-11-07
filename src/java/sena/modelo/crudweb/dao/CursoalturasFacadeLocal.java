/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.Cursoalturas;

/**
 *
 * @author Jurgen
 */
@Local
public interface CursoalturasFacadeLocal {

    void create(Cursoalturas cursoalturas);

    void edit(Cursoalturas cursoalturas);

    void remove(Cursoalturas cursoalturas);

    Cursoalturas find(Object id);

    List<Cursoalturas> findAll();

    List<Cursoalturas> findRange(int[] range);

    int count();
    
}
