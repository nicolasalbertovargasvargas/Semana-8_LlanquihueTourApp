package ui;

import data.GestorEntidades;
import data.GestorServicios;
import javax.swing.SwingUtilities;

/**
 * Clase principal del sistema LlanquihueTourApp - Semana 8.
 *
 * **Punto de entrada del programa. Primero muestra por consola el
 * catalogo de servicios turisticos (Semana 7, GestorServicios) y el
 * registro general de entidades usando la coleccion generica de
 * Registrable con instanceof (GestorEntidades). Luego lanza la
 * interfaz grafica (VentanaEntidades) para que el personal
 * administrativo pueda ingresar y visualizar entidades de forma
 * interactiva.**
 *
 * @author Nicolás Vargas
 */
public class Main {

    /**
     * Metodo principal que ejecuta el sistema.
     *
     * @param args Argumentos de linea de comandos (no utilizados)
     */
    public static void main(String[] args) {

        // 1.0 Mostrar el catalogo de servicios turisticos (Semana 7)
        GestorServicios gestorServicios = new GestorServicios();
        gestorServicios.mostrarTodos();

        System.out.println();

        // 2.0 Crear el gestor de entidades y mostrar el registro completo por consola
        GestorEntidades gestorEntidades = new GestorEntidades();
        gestorEntidades.mostrarTodasLasEntidades();

        // 3.0 Lanzar la interfaz grafica sobre el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaRegistro ventana = new VentanaRegistro(gestorEntidades);
            ventana.setVisible(true);
        });
    }
}
