/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.TipoDeExcusa;

/**
 *
 * @author Jurgen
 */
@Local
public interface TipoDeExcusaFacadeLocal {

    void create(TipoDeExcusa tipoDeExcusa);

    void edit(TipoDeExcusa tipoDeExcusa);

    void remove(TipoDeExcusa tipoDeExcusa);

    TipoDeExcusa find(Object id);

    List<TipoDeExcusa> findAll();

    List<TipoDeExcusa> findRange(int[] range);

    int count();
    
}
