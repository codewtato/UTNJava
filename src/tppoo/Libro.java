package tppoo;

/**
 * @author code
 */
public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    
    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion);
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAñoPublicacion() {
        return anioPublicacion;
    }
    
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            System.out.println("El titulo no puede estar vacio.");
        }
    }
    
    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor;
        } else {
            System.out.println("El autor no puede estar vacio.");
        }
    }
    
    public void setAnioPublicacion(int anio) {
        if (anio > 0 && anio <= 2025) {
            this.anioPublicacion = anio;
            System.out.println("Anio de publicacion actualizado correctamente: " + anio);
        } else {
            System.out.println("Anio invalido (" + anio + "). Debe estar entre 1 y 2025.");
        }
    }
    
    public void mostrarInfo() {
        System.out.println("--- INFORMACION DEL LIBRO ---");
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio de Publicacion: " + anioPublicacion);
        System.out.println("-----------------------------------------------");
    }
    
    public int calcularAntiguedad() {
        return 2025 - anioPublicacion;
    }
}

