/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.mycompany.practica.modelo.Direccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author KEVIN
 */
public class DireccionControlador {
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;

    
    public void insertarDireccion(Direccion d, int idPais) {
        try {
            
            String sentenciaSQL = "INSERT INTO direccion(calle, ciudad, cod_postal, id_pais, activo) VALUES (?, ?, ?, ?, 1);";
            ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setString(1, d.getCalle());
            ejecutar.setString(2, d.getCiudad());
            ejecutar.setString(3, String.valueOf(d.getCodigoPostal())); 
            ejecutar.setInt(4, idPais);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección creada con éxito");
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo crear la dirección.");
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al insertar la dirección.");
            System.out.println("Error SQL: " + e.getMessage());
        }
    }

    
    public ArrayList<String[]> obtenerDirecciones() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        try {
            
            String sentenciaSQL = "SELECT d.id_direccion, d.calle, d.ciudad, d.cod_postal, p.nombre AS pais, d.id_pais " +
                                 "FROM direccion d INNER JOIN pais p ON d.id_pais = p.id_pais " +
                                 "WHERE d.activo = 1;";
            ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] registro = new String[6];
                registro[0] = res.getInt("id_direccion") + "";
                registro[1] = res.getString("calle");
                registro[2] = res.getString("ciudad");
                registro[3] = res.getString("cod_postal"); 
                registro[4] = res.getString("pais");      
                registro[5] = res.getInt("id_pais") + "";   
                lregistros.add(registro);
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            System.out.println("Error al obtener direcciones: " + e.getMessage());
        }
        return lregistros;
    }


    public void actualizarDireccion(Direccion d, int idDireccion, int idPais) {
        try {
            String sentenciaSQL = "UPDATE direccion SET calle = ?, ciudad = ?, cod_postal = ?, id_pais = ? WHERE id_direccion = ?;";
            ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setString(1, d.getCalle());
            ejecutar.setString(2, d.getCiudad());
            ejecutar.setString(3, String.valueOf(d.getCodigoPostal()));
            ejecutar.setInt(4, idPais);
            ejecutar.setInt(5, idDireccion);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección actualizada con éxito.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el ID de la dirección.");
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar la dirección.");
            System.out.println("Error SQL: " + e.getMessage());
        }
    }

   
    public void inhabilitarDireccion(int idDireccion) {
        try {
            String sentenciaSQL = "UPDATE direccion SET activo = 0 WHERE id_direccion = ?;";
            ejecutar = conectado.prepareStatement(sentenciaSQL);
            ejecutar.setInt(1, idDireccion);

            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección inhabilitada con éxito.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la dirección.");
            }
            ejecutar.close();
            conectado.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al inhabilitar dirección.");
            System.out.println("Error SQL: " + e.getMessage());
        }
    }

    
}
