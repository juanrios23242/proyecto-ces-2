package Parte1_Interfaz;

public class SoldadorSubmarino implements ISoldador {
    
    @Override
    public String realizarSoldadura() {
        return "🔧 SOLDADOR SUBMARINO:\n" +
               "   - Equipando traje de buceo\n" +
               "   - Descendiendo a 30 metros\n" +
               "   - Soldadura húmeda especial\n" +
               "   - Reparando plataforma offshore\n" +
               "   ✅ Soldadura submarina - Norma DNV";
    }
    
    @Override
    public String getTipo() {
        return "Soldador Submarino";
    }
}