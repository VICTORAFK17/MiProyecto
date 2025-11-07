/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.FichaTrabajador;

/**
 *
 * @author Jurgen
 */
@Local
public interface FichaTrabajadorFacadeLocal {

    void create(FichaTrabajador fichaTrabajador);

    void edit(FichaTrabajador fichaTrabajador);

    void remove(FichaTrabajador fichaTrabajador);

    FichaTrabajador find(Object id);

    List<FichaTrabajador> findAll();

    List<FichaTrabajador> findRange(int[] range);

    int count();
    
    List<FichaTrabajador> RUsuario(int idUser);
    
}
