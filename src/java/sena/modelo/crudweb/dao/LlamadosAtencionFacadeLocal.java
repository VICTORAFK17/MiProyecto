/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.LlamadosAtencion;

/**
 *
 * @author Jurgen
 */
@Local
public interface LlamadosAtencionFacadeLocal {

    void create(LlamadosAtencion llamadosAtencion);

    void edit(LlamadosAtencion llamadosAtencion);

    void remove(LlamadosAtencion llamadosAtencion);

    LlamadosAtencion find(Object id);

    List<LlamadosAtencion> findAll();

    List<LlamadosAtencion> findRange(int[] range);

    int count();
    
    List<LlamadosAtencion> RUsuario(int idUser);
    
}
