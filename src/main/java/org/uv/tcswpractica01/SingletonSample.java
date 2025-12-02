/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author meli
 */
public class SingletonSample {
    private static SingletonSample sin=null;
    private SingletonSample(){    
        Logger.getLogger(DespedidaI.class.getName()).log(Level.INFO, "Singleton creado");
    }
        
    public static SingletonSample getInstance(){
        if (sin==null) {
            sin = new SingletonSample();
        }
        return sin;
    }
    
}
