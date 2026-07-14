/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import com.mycompany.practicaarquitectura1.Pais;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import controlador.ConexionBDD;
import java.util.ArrayList;


/**
 *
 * @author KEVIN
 */
public class PaisControlador {
  
   //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    //MÉTODOS DE TRANSACCIONABILIDAD
    public void insertarPais(Pais p) {
        //1.- UTILIZAR EXCEPCIÓN
        try {//LANZAR TESTEAR UN CONJUNTO DE CÓDIGO 
            String sentenciaSQL = "INSERT INTO pais(nombre,capital)values "
                    + "('" + p.getNombre() + "','" + p.getCapita() + "')";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            //TODA INSERCIÓN DEVUELVE UN ESTADO >0 CUANDO FUE FAVORABLE Y MENOR A O CUANDO NO SE REALIZÓ 
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, 
                        "País Creado con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null, 
                        "El País no ha sido creado,"
                        + " revise que los datos ingresados sean correctos");
            }
            conectado.close();

            
          
        } catch (SQLException e) {
            //CAPTURAR PARA DARLE UN TRATAMIENTO 
            JOptionPane.showMessageDialog(null, 
                    "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }
        
    }
    
    
    public ArrayList<String[]> obtenerPaises() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        try {
            String sentenciaSQL = "select *from paises;";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();
            String[] listaPaises = new String[3];
            
            while (res.next()) {
                listaPaises[0] = res.getInt("id") + "";
                listaPaises[1] = res.getString("nombre");
                listaPaises[2] = res.getString("capital");
                lregistros.add(listaPaises);
            }
             ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
            return lregistros;
    }

    
    public void actualizarPais(int id, Pais p) {
    
    String sentenciaSQL = "UPDATE pais SET nombre = ?, capital = ? WHERE id_pais = ?";
    
    try (Connection conectado = conectar.conectar();
         PreparedStatement ejecutar = conectado.prepareStatement(sentenciaSQL)) {
        
        ejecutar.setString(1, p.getNombre());
        ejecutar.setString(2, p.getCapita());
        ejecutar.setInt(3, id); 
        
        int res = ejecutar.executeUpdate();
        
        if (res > 0) {
            JOptionPane.showMessageDialog(null, "¡País actualizado con éxito!");
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró ningún país con el ID: " + id);
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
    }
}
}



