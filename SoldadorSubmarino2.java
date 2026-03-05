package Parte2_Abstracta;

public class SoldadorSubmarino2 extends SoldadorBase {
    
    private int profundidad;
    private String metodo;
    
    public SoldadorSubmarino2(String nombre, String cert, int exp, 
                              int profundidad, String metodo) {
        super(nombre, cert, exp);
        this.profundidad = profundidad;
        this.metodo = metodo;
    }
    
    @Override
    public String realizarSoldadura() {
        return "🌊 SOLDADURA SUBMARINA:\n" +
               "   Operario: " + nombre + "\n" +
               "   Profundidad: " + profundidad + " metros\n" +
               "   Método: " + metodo + "\n" +
               "   - Equipo de buceo verificado\n" +
               "   - Descenso con campana\n" +
               "   - Soldadura DC\n" +
               "   ✅ " + profundidad + "m completada - DNV";
    }
}