/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class EspadaSagrada extends Arma{
    public EspadaSagrada() {
        super("Espada Sagrada", 12); // nombre y daño extra fijo
    }

    @Override
    public void usarEfectoEspecial(Personaje objetivo) {

        // La Espada Sagrada cura al portador
        // Como no pasamos el portador, podríamos pensar que el "objetivo"
        // en este caso es el héroe mismo (el que la usa).
        int curacion = 8;
        objetivo.setVida(objetivo.getVida() + curacion);
        
        System.out.println(objetivo.getNombre() + " se cura " + curacion + " puntos gracias a la " + nombre + ".");
    }
}
