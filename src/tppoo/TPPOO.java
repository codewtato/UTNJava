
package tppoo;

/**
 * @author code
 */
public class TPPOO {
    public static void main(String[] args) {
        
        System.out.println("--- EJERCICIO 1: REGISTRO DE ESTUDIANTES ---");
        Estudiante estudiante1 = new Estudiante("Juan", "Perez", "Programacion II", 7.5);
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(1.5);
        estudiante1.bajarCalificacion(0.5);
        estudiante1.mostrarInfo();
        
        Estudiante estudiante2 = new Estudiante("Maria", "Garcia", "Base de Datos", 8.0);
        estudiante2.mostrarInfo();
        System.out.println();
        
        System.out.println("--- EJERCICIO 2: REGISTRO DE MASCOTAS ---");
        Mascota mascota1 = new Mascota("Rex", "Perro", 3);
        mascota1.mostrarInfo();
        System.out.println("--- Simulando el paso del tiempo ---");
        mascota1.cumplirAnios();
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
        
        Mascota mascota2 = new Mascota("Michi", "Gato", 2);
        mascota2.mostrarInfo();
        mascota2.cumplirAnios();
        System.out.println();
        
        System.out.println("--- EJERCICIO 3: ENCAPSULAMIENTO CON LIBRO ---");
        Libro libro1 = new Libro("Cien anios de soledad", "Gabriel Garcia Marquez", 1967);
        libro1.mostrarInfo();
        System.out.println("Antiguedad del libro: " + libro1.calcularAntiguedad() + " anios");
        
        System.out.println("--- Intentando cambiar anio con valor invalido ---");
        libro1.setAnioPublicacion(2030); // Valor inválido
        System.out.println("--- Intentando cambiar anio con valor valido ---");
        libro1.setAnioPublicacion(2020); // Valor válido
        libro1.mostrarInfo();
        
        Libro libro2 = new Libro("Don Quijote", "Miguel de Cervantes", 1605);
        libro2.mostrarInfo();
        System.out.println();
        
        System.out.println("--- EJERCICIO 4: GESTION DE GALLINAS ---");
        Gallina gallina1 = new Gallina(1, 2);
        Gallina gallina2 = new Gallina(2, 1);
        
        System.out.println("--- Estado inicial ---");
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        System.out.println("--- Simulando acciones ---");
        gallina1.ponerHuevo();
        gallina1.ponerHuevo();
        gallina1.envejecer();
        System.out.println("Gallina 1 en edad productiva? " + gallina1.estaEnEdadProductiva());
        
        gallina2.ponerHuevo();
        gallina2.envejecer();
        gallina2.ponerHuevo();
        
        System.out.println("--- Estado final ---");
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        System.out.println("--- Recolectando huevos ---");
        int huevosGallina1 = gallina1.recolectarHuevos();
        int huevosGallina2 = gallina2.recolectarHuevos();
        System.out.println("Total huevos recolectados: " + (huevosGallina1 + huevosGallina2));
        System.out.println();
        
        System.out.println("--- EJERCICIO 5: SIMULACION DE NAVE ESPACIAL ---");
        NaveEspacial nave1 = new NaveEspacial("UTN3000", 50);
        
        System.out.println("--- Estado inicial ---");
        nave1.mostrarEstado();
        nave1.despegar();
        
        System.out.println("--- Intentando avanzar sin suficiente combustible ---");
        nave1.avanzar(60);
        
        System.out.println("--- Aterrizando para recargar ---");
        nave1.aterrizar();
        nave1.recargarCombustible(30);
        
        System.out.println("--- Despegando nuevamente ---");
        nave1.despegar();
        
        System.out.println("--- Avanzando correctamente ---");
        nave1.avanzar(25);
        nave1.avanzar(15);
        
        System.out.println("--- Verificando si puede hacer otro viaje ---");
        System.out.println("Puede viajar 20 km? " + nave1.puedeViajar(20));
        
        nave1.avanzar(10);
        nave1.aterrizar();
        
        System.out.println("--- Estado final ---");
        nave1.mostrarEstado();
        
    }
}
