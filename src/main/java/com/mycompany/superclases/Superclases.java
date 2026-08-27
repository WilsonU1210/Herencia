

package com.mycompany.superclases;

/**
 *
 * @author juniw
 */
public class Superclases {

    public static void main(String[] args) {
        //Se hace la herencia con las Super clases y sus subclases correspondientes, Se crea los respectivos Getter y Setter 
        Mesero Wilson = new Mesero();
        Wilson.setPropinas("100.000");
        
        System.out.println("Esto es: " + Wilson.getPropinas());
        System.out.println("Estoy perdido");
        
        
    }
}
