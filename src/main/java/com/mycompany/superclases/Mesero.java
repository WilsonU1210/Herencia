
package com.mycompany.superclases;

public class Mesero extends Empleado{
    //Creacion de la SubClase Mesero para la superclase Emppleaado
    int numeroMesa=0;
    String propinas="";
    public String getPropinas(){
        return propinas;
    } 
    public void setPropinas (String propinas){
        this.propinas=propinas;
    }
    public int getnumeroMesa(){
        return numeroMesa;
    }
    public void setnumeroMesa (){
        this.numeroMesa=numeroMesa;
    }
    public Mesero (){
    }
    public Mesero (String nombre){
        super(nombre);
    }
    public Mesero (String nombre, String documento){
        this.nombre=nombre;
        this.documento=documento;
    }
    public Mesero (String nombre, String documento, String telefono){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
    }
    public Mesero (String nombre, String documento, String telefono, String salario){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
    }
    public Mesero (String nombre, String documento, String telefono, String salario, String fechaIngreso){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
        this.fechaIngreso=fechaIngreso;
    }
    public Mesero (String nombre, String documento, String telefono, String salario, String fechaIngreso, int numeroMesa){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
        this.fechaIngreso=fechaIngreso;
        this.numeroMesa=numeroMesa;
    }
    public Mesero (String nombre, String documento, String telefono, String salario, String fechaIngreso, int numeroMesa, String Propinas){
        this.nombre=nombre;
        this.documento=documento;
        this.telefono=telefono;
        this.salario=salario;
        this.fechaIngreso=fechaIngreso;
        this.propinas=Propinas;
    }
    
}
