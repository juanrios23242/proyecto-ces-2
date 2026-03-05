package Parte2_Abstracta;

public class SoldadorEstructural2 extends SoldadorBase {
    
    private String tipoEstructura;
    
    public SoldadorEstructural2(String nombre, String cert, int exp, String tipo) {
        super(nombre, cert, exp);
        this.tipoEstructura = tipo;
    }
    
    @Override
    public String realizarSoldadura() {
        return "🏗️ SOLDADURA ESTRUCTURAL:\n" +
               "   Operario: " + nombre + "\n" +
               "   Estructura: " + tipoEstructura + "\n" +
               "   - Uniones de vigas IPR\n" +
               "   - Soldadura SMAW\n" +
               "   - Control de temperatura\n" +
               "   ✅ " + tipoEstructura + " - AWS D1.1";
    }
}