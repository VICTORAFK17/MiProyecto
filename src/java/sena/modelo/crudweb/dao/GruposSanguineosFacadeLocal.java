/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.GruposSanguineos;

/**
 *
 * @author Jurgen
 */
@Local
public interface GruposSanguineosFacadeLocal {

    void create(GruposSanguineos gruposSanguineos);

    void edit(GruposSanguineos gruposSanguineos);

    void remove(GruposSanguineos gruposSanguineos);

    GruposSanguineos find(Object id);

    List<GruposSanguineos> findAll();

    List<GruposSanguineos> findRange(int[] range);

    int count();
    
}
