/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio3valinotti;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Desafio3Valinotti {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        // Crear personajes
        Heroe heroe = new Heroe("Lucas", 120, 18, 12);
        Villano villano = new Villano("Villano", 100, 22, 8);
        
        boolean turnoHeroe = true;
        
        System.out.println("=========================================");
        System.out.println("     ⚔️ BIENVENIDO A LA BATALLA ÉPICA ⚔️  ");
        System.out.println("=========================================");

        
        mostrarEstadoInicial(heroe, villano);
        
        while (heroe.estaVivo() && villano.estaVivo()) {
            // Pausa hasta que el jugador presione Enter
            System.out.println("👉 Presiona ENTER para continuar con el siguiente turno...");
            scanner.nextLine();

            System.out.println("-----------------------------------------");
            if (turnoHeroe) {
                System.out.println("🔥 TURNO DEL HÉROE 🔥");
                atacar(heroe, villano);
                if (checkWin(heroe, villano)) {
                    break;
                }
            } else {
                System.out.println("💀 TURNO DEL VILLANO 💀");
                atacar(villano, heroe);
                if (checkWin(villano, heroe)) {
                    break;
                }
            }
            turnoHeroe = !turnoHeroe;

            mostrarEstado(heroe, villano);
        }
        
        
        scanner.close();
        
      
    }
    
    private static void atacar(Personaje atacante, Personaje defensor){
        atacante.atacar(defensor);
    }
    
    private static boolean checkWin(Personaje atacante, Personaje defensor) {
        if (!defensor.estaVivo()) {
            System.out.println("\n=========================================");
            System.out.println(" 🏆 GANADOR: " + atacante.getNombre().toUpperCase() + " 🏆");
            System.out.println("=========================================");
            return true;
        }
        return false;
    }
    
    private static void mostrarEstadoInicial(Personaje heroe, Personaje villano) {
        System.out.println("✨ ESTADO INICIAL ✨");
        mostrarEstado(heroe, villano);
    }

    private static void mostrarEstado(Personaje heroe, Personaje villano) {
        System.out.println("📊 ESTADO DE BATALLA:");
        System.out.println("HÉROE:   ❤️ Vida: " + heroe.getVida() + " | ⚡ Bendición: " + heroe.bendicion);
        System.out.println("VILLANO: 💀 Vida: " + villano.getVida() + " | ⚡ Bendición: " + villano.bendicion);
        System.out.println("-----------------------------------------");
    }
    
}
