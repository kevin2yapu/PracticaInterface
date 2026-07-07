/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitectura1;

/**
 *
 * @author KEVIN
 */
public class Main {
    public static void main(String[] args) {
        
       Pais p=new Pais();
       p.setNombre("Ecuador");
       p.setCapita("Quito");
       
      
        Direccion d=new Direccion();
        d.setCalle("San Pablo");
        d.setCiudad("Ibarra");
        d.setCodPostal(100100);
        d.setPais(p);
        System.out.println(d.toString()); // imprime los metodos de la clase 
        
    }
    
}
