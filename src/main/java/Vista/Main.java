package Vista;

import Controlador.PaisControlador;
import com.mycompany.practicaarquitectura1.Direccion;
import com.mycompany.practicaarquitectura1.Estudiante;
import com.mycompany.practicaarquitectura1.Pais;
import controlador.ConexionBDD;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        
        Pais p = new Pais();
        p.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del pais:"));
        p.setCapita(JOptionPane.showInputDialog("Ingrese la capital:"));

       
      PaisControlador pa = new PaisControlador();
        pa.insertarPais(p);
////      

   



String idInput = JOptionPane.showInputDialog("Ingrese el ID del país que desea modificar:");

        if (idInput != null && !idInput.equals("")) {
            try {
                int idAModificar = Integer.parseInt(idInput);
                
             
               Pais paisModificado = new Pais();
                
              
                String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre del país:");
                paisModificado.setNombre(nuevoNombre);
                
                String nuevaCapital = JOptionPane.showInputDialog("Ingrese la nueva capital del país:");
                paisModificado.setCapita(nuevaCapital);
                
            
               pa.actualizarPais(idAModificar, paisModificado);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El ID debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

       
        String idInputEliminar = JOptionPane.showInputDialog("Ingrese el id del país que desea eliminar:");
        
        if (idInputEliminar != null && !idInputEliminar.equals("")) {
            try {
                int idAEliminar = Integer.parseInt(idInputEliminar);
                pa.eliminarPais(idAEliminar);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El ID debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
       
        
      
      
      
        ArrayList<String[]> lista = pa.obtenerPaises();

if (lista.isEmpty()) {
    JOptionPane.showMessageDialog(null, "No hay países registrados en la base de datos.", "Lista de Países", JOptionPane.INFORMATION_MESSAGE);
} else {
    StringBuilder sb = new StringBuilder();
    sb.append("=== PAÍSES REGISTRADOS ===\n\n");
    
    for (String[] registro : lista) {
        sb.append("ID: ").append(registro[0])
          .append("  |  Nombre: ").append(registro[1])
          .append("  |  Capital: ").append(registro[2])
          .append("\n");
    }
    
    JOptionPane.showMessageDialog(null, sb.toString(), "Lista de Países", JOptionPane.INFORMATION_MESSAGE);
}
    

      
        
//        Direccion d=new Direccion();
//        d.setCalle("San Pablo");
//        d.setCiudad("Ibarra");
//        d.setCodPostal(100100);
//        d.setPais(p);
//        System.out.println(d.toString()); // imprime los metodos de la clase 
//        
//        Estudiante e=new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("Ingrese sus nombres:"));
//        e.setApellidos(JOptionPane.showInputDialog("Ingrese sus apellidos:"));
//        
//        int cedulaValida = 0;
//        boolean cedulaAceptada = false;
//
//        while (!cedulaAceptada) { 
//            String inputCedula = JOptionPane.showInputDialog("Ingrese su número de cédula ecuatoriana:");
//            
//            if (inputCedula == null) {
//                JOptionPane.showMessageDialog(null, "Proceso cancelado por el usuario.");
//                return;
//            }
//
//            try {
//                cedulaValida = Integer.parseInt(inputCedula);
//                
//                if (e.validarCedulaEcuatoriana(cedulaValida)) {
//                    cedulaAceptada = true; 
//                } else {
//                    JOptionPane.showMessageDialog(null, 
//                            "La cédula ingresada no es ecuatoriana.", 
//                            "Cédula Inválida", 
//                            JOptionPane.WARNING_MESSAGE);
//                }
//                
//            } catch (NumberFormatException ex) { 
//                JOptionPane.showMessageDialog(null, 
//                        "Solo se permiten números en el campo de cédula.", 
//                        "Tipo de dato incorrecto", 
//                        JOptionPane.ERROR_MESSAGE);
//            }
//        }
//        
//        e.setCedula(cedulaValida);
//        
//        Direccion dir=new Direccion();
//        dir.setCalle(JOptionPane.showInputDialog( "Ingrese el nombre de las calles"));
//        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad:"));
//        dir.setPais(p);
//        e.setDireccion(dir);
//        JOptionPane.showMessageDialog(null, e.toString());
//    
//        System.out.println(e.toString());
        
           
         //testing de la conexion
        ConexionBDD prueba = new ConexionBDD();
        prueba.conectar();
    }
}
 