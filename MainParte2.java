package Parte2_Abstracta;

import java.util.ArrayList;
import java.util.List;

public class MainParte2 {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  POLIMORFISMO CON CLASES ABSTRACTAS");
        System.out.println("  Juan José Ríos García - Soldador");
        System.out.println("=".repeat(60));
        
        List<SoldadorBase> equipo = new ArrayList<>();
        
        equipo.add(new SoldadorEstructural2(
            "Carlos Mendoza", "AWS CWI", 8, "Puente Vehicular"
        ));
        
        equipo.add(new SoldadorTuberias2(
            "Ana Martínez", "API 1104", 12, "12 pulgadas", "Acero"
        ));
        
        equipo.add(new SoldadorSubmarino2(
            "Roberto Silva", "ADCI", 15, 50, "Soldadura Húmeda"
        ));
        
        int num = 1;
        for (SoldadorBase s : equipo) {
            System.out.println("\n📋 OPERARIO #" + num);
            System.out.println(s.getInfo());
            System.out.println("Certificado: " + (s.estaCertificado() ? "✅ Sí" : "❌ No"));
            System.out.println("-".repeat(60));
            System.out.println(s.realizarSoldadura());
            num++;
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ Equipo completó todas las operaciones");
        System.out.println("Total: " + equipo.size() + " soldadores");
        System.out.println("=".repeat(60));
    }
}