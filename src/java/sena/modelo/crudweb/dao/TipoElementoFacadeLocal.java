/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.TipoElemento;

/**
 *
 * @author Jurgen
 */
@Local
public interface TipoElementoFacadeLocal {

    void create(TipoElemento tipoElemento);

    void edit(TipoElemento tipoElemento);

    void remove(TipoElemento tipoElemento);

    TipoElemento find(Object id);

    List<TipoElemento> findAll();

    List<TipoElemento> findRange(int[] range);

    int count();
    
}
