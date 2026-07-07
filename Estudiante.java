/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaarquitectura1;

/**
 *
 * @author KEVIN
 */
public class Estudiante extends Persona{
    public String idEstudiante;

    public Estudiante(String idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(String idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    @Override
    public String toString() {
        return "Estudiante{" + "idEstudiante=" + idEstudiante + '}';
    }

    @Override
    public void identificacion() {
        System.err.println("Clase Estudiante");
    }
    
    
    
}
