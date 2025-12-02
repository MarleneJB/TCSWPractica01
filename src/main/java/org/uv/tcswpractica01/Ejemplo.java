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
public class Ejemplo {
    int a;
    int b;
    int c;
    public Ejemplo(){
        a=10;
        b=10;
    }
    public Ejemplo(int a,int b){
        this.a=a;
        this.b=b;
    }
    public void suma(){
        c = a+b;
       Logger.getLogger(Ejemplo.class.getName()).log(Level.INFO, "Suma {0}", c);
    }
}
