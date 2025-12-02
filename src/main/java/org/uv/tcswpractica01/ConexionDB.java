/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionDB {
   

    private static ConexionDB cx = null;
    private Connection con=null;
   

    public static ConexionDB getInstance(){
        if (cx == null) {
            cx = new ConexionDB();
        }
        return cx;
    }

    private String url = "jdbc:postgresql://localhost:5432/Empleados";
    private String usr = "postgres";
    private String pwd = "kimi";

    private ConexionDB() {
        try {
            con = DriverManager.getConnection(url,usr,pwd);
             Logger.getLogger(ConexionDB.class.getName()).log(Level.INFO, "Se conecto");
        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
      public boolean execute(String sql) {
        Statement st = null;
        try {
            st = con.createStatement();
            st.execute(sql);
            return true;
        } catch (SQLException ex) {
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, "Error al ejecutar SQL", ex);
            return false;
        } finally {
            try {
                if (st != null)
                    st.close();
            } catch (SQLException ex) {
                Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}