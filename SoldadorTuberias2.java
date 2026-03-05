package Parte2_Abstracta;

public class SoldadorTuberias2 extends SoldadorBase {
    
    private String diametro;
    private String material;
    
    public SoldadorTuberias2(String nombre, String cert, int exp, 
                             String diametro, String material) {
        super(nombre, cert, exp);
        this.diametro = diametro;
        this.material = material;
    }
    
    @Override
    public String realizarSoldadura() {
        return "🛢️ SOLDADURA DE TUBERÍAS:\n" +
               "   Operario: " + nombre + "\n" +
               "   Tubería: " + diametro + " - " + material + "\n" +
               "   - Bisel en extremos\n" +
               "   - Pase de raíz GTAW\n" +
               "   - Pases con SMAW\n" +
               "   ✅ " + diametro + " certificada - API 1104";
    }
}