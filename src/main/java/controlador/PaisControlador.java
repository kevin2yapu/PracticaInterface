/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mycompany.practica.modelo.Pais;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author hp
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
                    + "('" + p.getNombre() + "','" + p.getCapital() + "');";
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
        // Asegúrate de que tu consulta filtre los países que están activos
        String sentenciaSQL = "SELECT * FROM pais WHERE activo = 1;";
        ejecutar = conectado.prepareStatement(sentenciaSQL);
        ResultSet res = ejecutar.executeQuery();

        while (res.next()) {
            String[] listaPaises = new String[3];
            
            // CORRECCIÓN CLAVE: Cambiar "id" por "id_pais"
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
    
    public void actualizarPais(Pais p, int id) {
    try {
        // CORRECCIÓN: Cambiamos 'id' por 'id_pais' para que coincida con tu MySQL
        String sentenciaSQL = "UPDATE pais SET nombre = ?, capital = ? WHERE id_pais = ?;";
        
        // Usamos con.prepareStatement que es el estándar correcto para PreparedStatement
        ejecutar = conectado.prepareStatement(sentenciaSQL);
        
        // Pasamos los parámetros de forma limpia y segura
        ejecutar.setString(1, p.getNombre());
        ejecutar.setString(2, p.getCapital());
        ejecutar.setInt(3, id);
        
        int res = ejecutar.executeUpdate();
        
        if (res > 0) {
            JOptionPane.showMessageDialog(null, "País actualizado con éxito");
            ejecutar.close();
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró el ID del país para actualizar.");
        }
        conectado.close();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar en la base de datos.");
        System.out.println("Error Detallado de MySQL: " + e.getMessage());
        e.printStackTrace(); // Esto te imprimirá en la consola de NetBeans el error exacto si persiste
    }
}
   
    public void inhabilitarPais(int id) {
    try {
        // Cambiamos el estado 'activo' a 0 para el id seleccionado
        String sentenciaSQL = "UPDATE pais SET activo = 0 WHERE id_pais = ?;";
        ejecutar = conectado.prepareStatement(sentenciaSQL);
        ejecutar.setInt(1, id);
        
        int res = ejecutar.executeUpdate();
        
        if (res > 0) {
            JOptionPane.showMessageDialog(null, "País inhabilitado con éxito.");
            ejecutar.close();
        } else {
            JOptionPane.showMessageDialog(null, "No se encontró el ID del país para inhabilitar.");
        }
        conectado.close();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al inhabilitar el país en la base de datos.");
        System.out.println("Error MySQL: " + e.getMessage());
    }
    }
    
 
}
