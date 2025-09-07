/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class HozMortifera extends Arma{
    public HozMortifera() {
        super("Hoz Mortifera", 16); // nombre y daño extra fijo
    }
    
    @Override
    public void usarEfectoEspecial(Personaje objetivo) {
        // Mas daño de veneno
        int veneno = 6;
        objetivo.setFuerza(objetivo.getFuerza() + veneno);
        System.out.println("Daño de veneno: " + veneno + " infligido por " + nombre);

        int curacion = 8;
        objetivo.setVida(objetivo.getVida() + curacion);
        System.out.println(objetivo.getNombre() + " se cura " + curacion + " puntos gracias a la " + nombre + ".");
    }
}
