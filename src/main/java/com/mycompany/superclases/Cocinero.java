/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.superclases;

/**
 *
 * @author juniw
 */
public class Cocinero extends Empleado{
    //Creacion de la SubClase Cocinero para la SuperClase Empleado
    String especialidad="";
    String turno="";
    
    public String getEspecialidad(){
        return especialidad;
    } 
    public void setEspecialidad (String especialidad){
        this.especialidad=especialidad;
    }
    public String getTurno(){
        return turno;
    }
    public void AetTurno (String turno){
        this.turno=turno;
    }
    
    
}

