package Parte1_Interfaz;

public class SoldadorTuberias implements ISoldador {
    
    @Override
    public String realizarSoldadura() {
        return "🔧 SOLDADOR DE TUBERÍAS:\n" +
               "   - Alineando tuberías de 6 pulgadas\n" +
               "   - Realizando pase de raíz\n" +
               "   - Completando pases de relleno\n" +
               "   - Inspeccionando con penetrantes\n" +
               "   ✅ Tubería sin fugas - API 1104";
    }
    
    @Override
    public String getTipo() {
        return "Soldador de Tuberías";
    }
}