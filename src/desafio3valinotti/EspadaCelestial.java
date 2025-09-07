/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class EspadaCelestial extends Arma{
    public EspadaCelestial() {
        super("Espada Celestial", 18); // nombre y daño extra fijo
    }

    @Override
    public void usarEfectoEspecial(Personaje objetivo) {
        // La Espada Sagrada cura al portador
        // Como no pasamos el portador, podríamos pensar que el "objetivo"
        // en este caso es el héroe mismo (el que la usa).
        int curacion = 12;
        objetivo.setVida(objetivo.getVida() + curacion);
        System.out.println(objetivo.getNombre() + " se cura " + curacion + " puntos gracias a la " + nombre + ".");
        
        int defensa = 5;
        objetivo.setDefensa(objetivo.getDefensa() + defensa);
        System.out.println(objetivo.getNombre() + " obtiene " + defensa + " puntos de defensa gracias a la " + nombre + ".");
        
    }
}
