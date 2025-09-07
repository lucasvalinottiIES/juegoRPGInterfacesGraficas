/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

import java.util.Random;

/**
 *
 * @author Alumno
 */
public class Personaje {
    Random random = new Random();
    
    
    private String nombre;
    private int vida;
    private int fuerza;
    private int defensa;
    protected int bendicion = 0;
    protected Arma arma;
    
    public Personaje(String nombre, int vida, int fuerza, int defensa){
        this.nombre = nombre;
        this.vida = vida;
        this.fuerza = fuerza;
        this.defensa = defensa;
    }
    
    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getVida() {
        return this.vida;
    }
    
    public void setVida(int vida) {
        this.vida = vida;
    }
    
    public int getFuerza() {
        return this.fuerza;
    }
    
    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }
    
    public int getDefensa() {
        return this.defensa;
    }
    
    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }
    
    public void atacar(Personaje enemigo){
        System.out.println(this.nombre + " ataca a " + enemigo.getNombre());
        
        
        if(this.arma != null){
            arma.usarEfectoEspecial(this);
        }
        
        int numeroRandom = random.nextInt(5) + 1; 
        int dano = 0;
        boolean critico = false;
        if(numeroRandom == 1){
            // si es critico no importa la defensa (invento mio xd)
            dano += this.fuerza * 2;
            this.bendicion += 15;
            critico = true;  
        }else{
            dano += this.fuerza - enemigo.defensa;
            this.bendicion += 10;
        }
        if(this.arma != null){
            dano += this.arma.getDanioExtra();
            System.out.println("Daño extra causado: " + this.arma.getDanioExtra());
        }
        if(critico){
            System.out.println("Daño CRITICO!!!");
        }
        System.out.println("Daño total causado: " + dano);
        enemigo.vida -= dano;
    }
    
    public boolean estaVivo(){
        return this.vida > 0;
    }
}
