
package com.mycompany.superclases;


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

