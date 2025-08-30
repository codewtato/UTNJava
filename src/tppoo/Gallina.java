package tppoo;

/**
 * @author code
 */
public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("La gallina #" + idGallina + " puso un huevo. Total: " + huevosPuestos + " huevos.");
    }
    
    public void envejecer() {
        edad++;
        System.out.println("La gallina #" + idGallina + " envejecio. Ahora tiene " + edad + " años.");
    }
    
    public void mostrarEstado() {
        System.out.println("--- ESTADO DE LA GALLINA ---");
        System.out.println("ID: " + idGallina);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("Huevos puestos: " + huevosPuestos);
        System.out.println("---------------------------------------------");
    }
    
    public int recolectarHuevos() {
        int huevosRecolectados = huevosPuestos;
        huevosPuestos = 0;
        System.out.println("Se recolectaron " + huevosRecolectados + " huevos de la gallina #" + idGallina);
        return huevosRecolectados;
    }
    
    // Getters
    public int getIdGallina() {
        return idGallina;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public int getHuevosPuestos() {
        return huevosPuestos;
    }
    
    public boolean estaEnEdadProductiva() {
        return edad >= 1 && edad <= 8;
    }
}
