/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.FichaTrabajadorObra;

/**
 *
 * @author Jurgen
 */
@Local
public interface FichaTrabajadorObraFacadeLocal {

    void create(FichaTrabajadorObra fichaTrabajadorObra);

    void edit(FichaTrabajadorObra fichaTrabajadorObra);

    void remove(FichaTrabajadorObra fichaTrabajadorObra);

    FichaTrabajadorObra find(Object id);

    List<FichaTrabajadorObra> findAll();

    List<FichaTrabajadorObra> findRange(int[] range);

    int count();
    
    List<FichaTrabajadorObra> RUsuario(int idUser);
    
}
