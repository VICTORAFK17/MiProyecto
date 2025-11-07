/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sena.modelo.crudweb.dao;

import java.util.List;
import javax.ejb.Local;
import sena.modelo.crudweb.entidades.FondoDePesion;

/**
 *
 * @author Jurgen
 */
@Local
public interface FondoDePesionFacadeLocal {

    void create(FondoDePesion fondoDePesion);

    void edit(FondoDePesion fondoDePesion);

    void remove(FondoDePesion fondoDePesion);

    FondoDePesion find(Object id);

    List<FondoDePesion> findAll();

    List<FondoDePesion> findRange(int[] range);

    int count();
    
}
