package tppoo;

/**
 * Clase que representa una nave espacial con gestión de combustible y navegación
 * @author code
 */
public class NaveEspacial {
    private String nombre;
    private double combustible;
    private final double COMBUSTIBLE_MAXIMO = 100.0;
    private final double CONSUMO_POR_KM = 1.0;
    private double distanciaRecorrida;
    private boolean enVuelo;
    
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = Math.min(combustible, COMBUSTIBLE_MAXIMO);
        this.distanciaRecorrida = 0.0;
        this.enVuelo = false;
    }
    
    public void despegar() {
        if (combustible > 0) {
            enVuelo = true;
            System.out.println("La nave " + nombre + " ha despegado exitosamente!");
        } else {
            System.out.println("No hay suficiente combustible para despegar.");
        }
    }
    
    public void aterrizar() {
        if (enVuelo) {
            enVuelo = false;
            System.out.println("La nave " + nombre + " ha aterrizado exitosamente.");
        } else {
            System.out.println("La nave " + nombre + " ya está en tierra.");
        }
    }
    
    public void avanzar(double distancia) {
        if (!enVuelo) {
            System.out.println("La nave debe despegar antes de avanzar.");
            return;
        }
        
        double combustibleNecesario = distancia * CONSUMO_POR_KM;
        
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            distanciaRecorrida += distancia;
            System.out.println("La nave " + nombre + " avanzo " + distancia + " km.");
            System.out.println("Distancia total recorrida: " + distanciaRecorrida + " km.");
            System.out.println("Combustible restante: " + combustible + " unidades.");
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " km.");
            System.out.println("Combustible disponible: " + combustible + " unidades.");
            System.out.println("Combustible necesario: " + combustibleNecesario + " unidades.");
        }
    }
    
    public void recargarCombustible(double cantidad) {
        if (enVuelo) {
            System.out.println("No se puede recargar combustible mientras la nave esta en vuelo.");
            return;
        }
        
        double combustibleAnterior = combustible;
        combustible += cantidad;
        
        if (combustible > COMBUSTIBLE_MAXIMO) {
            combustible = COMBUSTIBLE_MAXIMO;
            System.out.println("ATENCION: Se alcanzi el limite maximo de combustible (" + COMBUSTIBLE_MAXIMO + " unidades).");
        }
        
        double recargaReal = combustible - combustibleAnterior;
        System.out.println("Se recargaron " + recargaReal + " unidades de combustible.");
        System.out.println("Combustible actual: " + combustible + " unidades.");
    }
    
    // Método para mostrar estado
    public void mostrarEstado() {
        System.out.println("--- ESTADO DE LA NAVE ESPACIAL ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + COMBUSTIBLE_MAXIMO + " unidades");
        System.out.println("Distancia recorrida: " + distanciaRecorrida + " km");
        System.out.println("Estado: " + (enVuelo ? "En vuelo" : "En tierra"));
        System.out.println("-------------------------------------------------");
    }
    
    public boolean puedeViajar(double distancia) {
        return combustible >= (distancia * CONSUMO_POR_KM);
    }
    
    // Getters
    public String getNombre() {
        return nombre;
    }
    
    public double getCombustible() {
        return combustible;
    }
    
    public double getDistanciaRecorrida() {
        return distanciaRecorrida;
    }
    
    public boolean isEnVuelo() {
        return enVuelo;
    }
    
    public double getCombustibleMaximo() {
        return COMBUSTIBLE_MAXIMO;
    }
}
