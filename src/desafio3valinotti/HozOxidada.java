/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class HozOxidada extends Arma{
    public HozOxidada() {
        super("Hoz Oxidada", 10); // nombre y daño extra fijo
    }
    
    @Override
    public void usarEfectoEspecial(Personaje objetivo) {
        // Mas daño de veneno
        int veneno = 3;
        objetivo.setFuerza(objetivo.getFuerza() + veneno);
        System.out.println("Daño de veneno: " + veneno + " infligido por " + nombre);
    }
}
