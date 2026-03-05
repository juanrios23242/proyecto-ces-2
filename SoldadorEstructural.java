package Parte1_Interfaz;

public class SoldadorEstructural implements ISoldador {
    
    @Override
    public String realizarSoldadura() {
        return "🔧 SOLDADOR ESTRUCTURAL:\n" +
               "   - Preparando vigas de acero\n" +
               "   - Aplicando soldadura de filete\n" +
               "   - Verificando resistencia\n" +
               "   - Cumpliendo normas AWS D1.1\n" +
               "   ✅ Estructura soldada correctamente";
    }
    
    @Override
    public String getTipo() {
        return "Soldador Estructural";
    }
}