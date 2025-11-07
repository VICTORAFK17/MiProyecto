/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.FichaObra;

/**
 *
 * @author Jurgen
 */
@Local
public interface FichaObraFacadeLocal {

    void create(FichaObra fichaObra);

    void edit(FichaObra fichaObra);

    void remove(FichaObra fichaObra);

    FichaObra find(Object id);

    List<FichaObra> findAll();

    List<FichaObra> findRange(int[] range);

    int count();
    
}
