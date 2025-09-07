/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class EspadaSimple extends Arma{
    public EspadaSimple() {
        super("Espada Simple", 6); // nombre y daño extra fijo
    }
    
    @Override
    public void usarEfectoEspecial(Personaje objetivo) {
        // En este caso, la espada simple no tiene efecto especial adicional
        System.out.println("La " + nombre + " no tiene efectos especiales.");
    }
}
