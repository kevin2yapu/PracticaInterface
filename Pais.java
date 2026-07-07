/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitectura1;

/**
 *
 * @author KEVIN
 */
public class Pais {
    private String nombre;
    private String capita;

    public Pais(String nombre, String capita) {
        this.nombre = nombre;
        this.capita = capita;
       
    }
    
    public Pais(){
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCapita() {
        return capita;
    }

    public void setCapita(String capita) {
        this.capita = capita;
    }

    @Override
    public String toString() {
        return "Pais{" + "nombre=" + nombre + ", capita=" + capita + '}';
    }
    
    
    
    
            
        
    
}
