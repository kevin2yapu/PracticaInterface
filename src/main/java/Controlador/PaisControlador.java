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
import java.util.List;

/**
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

//    //MÉTODOS DE TRANSACCIONABILIDAD    
    
    public void insertarPais(Pais p) {
    String sentenciaSQL = "INSERT INTO pais(nombre, capital) VALUES (?, ?)";
    
    try (Connection conLocal = conectar.conectar();
         PreparedStatement ejecutarLocal = conLocal.prepareStatement(sentenciaSQL)) {
        
        ejecutarLocal.setString(1, p.getNombre());
        ejecutarLocal.setString(2, p.getCapita());
        
        int res = ejecutarLocal.executeUpdate();
        if (res > 0) {
            JOptionPane.showMessageDialog(null, "País Creado con éxito");
        } else {
            JOptionPane.showMessageDialog(null, "El País no ha sido creado, revise los datos.");
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Comuníquese con el Administrador para solicitar ayuda");
        System.out.println("Error en insertar: " + e);
    }
}
    
    
  
    
    
public void actualizarPais(int id, Pais p) {
  
    String sentenciaSQL = "UPDATE pais SET nombre = ?, capital = ? WHERE id_pais = ?";
    
    try (Connection conectadoLocal = conectar.conectar();
         PreparedStatement ejecutar = conectadoLocal.prepareStatement(sentenciaSQL)) {
        
        ejecutar.setString(1, p.getNombre());
        ejecutar.setString(2, p.getCapita()); 
        ejecutar.setInt(3, id); 
        
        int res = ejecutar.executeUpdate();
        
        if (res > 0) {
            JOptionPane.showMessageDialog(null, "País con ID " + id + " actualizado con exito");
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró ningún país con el ID: " + id);
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
    }
}


public ArrayList<String[]> obtenerPaises() {
    ArrayList<String[]> lregistros = new ArrayList<>();
    try {
        if (conectado == null || conectado.isClosed()) {
            conectado = conectar.conectar();
        }
        
        String sentenciaSQL = "SELECT * FROM pais;";
        ejecutar = conectado.prepareStatement(sentenciaSQL); // Cambiado a prepareStatement por buena práctica
        ResultSet res = ejecutar.executeQuery();
        
        while (res.next()) {
            // ¡IMPORTANTE! Creamos un nuevo array en cada iteración
            String[] listaPaises = new String[3]; 
            listaPaises[0] = res.getInt("id_pais") + "";
            listaPaises[1] = res.getString("nombre");
            listaPaises[2] = res.getString("capital");
            lregistros.add(listaPaises);
        }
        ejecutar.close();
        conectado.close();
        return lregistros;
    } catch (SQLException e) {
        System.out.println("Error al obtener países: " + e);
    }
    return lregistros;
}


    
    public void eliminarPais(int id) {
        String sentenciaSQL = "DELETE FROM pais WHERE id_pais = ?";
        
        try (Connection conectadoLocal = conectar.conectar();
             PreparedStatement ejecutar = conectadoLocal.prepareStatement(sentenciaSQL)) {
            
            ejecutar.setInt(1, id);
            int res = ejecutar.executeUpdate();
            
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "País " + id + " eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro el: " + id);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de SQL al eliminar: " + e.getMessage());
        }
    }
}



