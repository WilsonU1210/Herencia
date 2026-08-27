
package com.mycompany.superclases;

public class Empleado {
    /*Creo la super clase Empleado*/
    String nombre="";
    String documento="";
    String telefono="";
    String salario="";
    String fechaIngreso="";
    
    public Empleado (){
    }
    
    public Empleado (String nombre){
        this.nombre=nombre;
    }
    
    public Empleado (String nombre, String documento){
        this.nombre=nombre;
        this.documento=documento;
    }
    
    public Empleado (String nombre, String documento, String telefono){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
    }
    
    public Empleado (String nombre, String documento, String telefono, String salario){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
    }
    
    public Empleado (String nombre, String documento, String telefono, String salario, String fechaIngreso){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
        this.fechaIngreso=fechaIngreso;
    }
}
