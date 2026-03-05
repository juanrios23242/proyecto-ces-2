package Parte1_Interfaz;

import java.util.ArrayList;
import java.util.List;

public class MainParte1 {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  POLIMORFISMO CON INTERFACES");
        System.out.println("  Juan José Ríos García - Soldador");
        System.out.println("=".repeat(60));
        
        List<ISoldador> equipo = new ArrayList<>();
        equipo.add(new SoldadorEstructural());
        equipo.add(new SoldadorTuberias());
        equipo.add(new SoldadorSubmarino());
        
        int num = 1;
        for (ISoldador s : equipo) {
            System.out.println("\n📋 OPERARIO #" + num);
            System.out.println("Tipo: " + s.getTipo());
            System.out.println("-".repeat(60));
            System.out.println(s.realizarSoldadura());
            num++;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ Todos completaron sus tareas");
        System.out.println("=".repeat(60));
    }
}