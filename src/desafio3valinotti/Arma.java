/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public abstract class Arma {
    protected String nombre;
    protected int danioExtra;

    public Arma(String nombre, int danioExtra) {
        this.nombre = nombre;
        this.danioExtra = danioExtra;
        System.out.println(this.nombre + " invocada.");
    }

    public String getNombre() { return nombre; }
    public int getDanioExtra() { return danioExtra; }

    // Efecto propio del arma (veneno, cura, buff, etc.)
    public abstract void usarEfectoEspecial(Personaje objetivo);
}