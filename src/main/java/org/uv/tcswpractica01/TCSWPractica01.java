/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author meli
 */
public class TCSWPractica01 {

    public static void main(String[] args) {
        ConexionDB con = ConexionDB.getInstance();
        
        String sql = "INSERT INTO empleados(clave, nombre, direccion, telefono) VALUES "
           + "(41, 'Gabriel', 'Av. 3333', '77777')";

        boolean res= con.execute(sql);
        if(res)
             Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "Se guardo");
        else
             Logger.getLogger(SingletonSample.class.getName()).log(Level.INFO, "No se guardo");
        
 
        
    }
}
