/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desafio3valinotti;

/**
 *
 * @author Alumno
 */
public class Villano extends Personaje{
    public Villano(String nombre, int vida, int fuerza, int defensa){
        super(nombre, vida, fuerza, defensa);
    }
    
    public void invocarArma(){
        if(this.bendicion >= 15 && this.bendicion < 30){
            if(this.arma == null){
                Arma armaInvocada = new HozVenenosa();
                this.arma = armaInvocada;
            }
        }else if(this.bendicion >= 30 && this.bendicion < 50){
            if(this.arma.nombre != "Hoz Oxidada"){
                Arma armaInvocada = new HozOxidada();
                this.arma = armaInvocada;
            }
        }else if(this.bendicion >= 50){
            if(this.arma.nombre != "Hoz Mortifera"){
                Arma armaInvocada = new HozMortifera();
                this.arma = armaInvocada;
            }
        }
    }
    
    public void atacar(Personaje Enemigo){
        this.invocarArma();
        super.atacar(Enemigo);
    }
}
