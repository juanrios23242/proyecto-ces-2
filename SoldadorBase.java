package Parte2_Abstracta;

public abstract class SoldadorBase {
    
    protected String nombre;
    protected String certificacion;
    protected int experiencia;
    
    public SoldadorBase(String nombre, String certificacion, int experiencia) {
        this.nombre = nombre;
        this.certificacion = certificacion;
        this.experiencia = experiencia;
    }
    
    public abstract String realizarSoldadura();
    
    public String getInfo() {
        return String.format("👤 %s | Cert: %s | Exp: %d años", 
                           nombre, certificacion, experiencia);
    }
    
    public boolean estaCertificado() {
        return certificacion != null && !certificacion.isEmpty();
    }
}