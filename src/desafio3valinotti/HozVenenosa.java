/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class HozVenenosa extends Arma{
    public HozVenenosa() {
        super("Hoz Venenosa", 7); // nombre y daño extra fijo
    }
    
    @Override
    public void usarEfectoEspecial(Personaje objetivo) {
        // No tiene efectos especiales
        System.out.println("La " + nombre + " no tiene efectos especiales.");
    }
    
}
