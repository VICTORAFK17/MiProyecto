/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.TipoDeLlamado;

/**
 *
 * @author Jurgen
 */
@Local
public interface TipoDeLlamadoFacadeLocal {

    void create(TipoDeLlamado tipoDeLlamado);

    void edit(TipoDeLlamado tipoDeLlamado);

    void remove(TipoDeLlamado tipoDeLlamado);

    TipoDeLlamado find(Object id);

    List<TipoDeLlamado> findAll();

    List<TipoDeLlamado> findRange(int[] range);

    int count();
    
}
