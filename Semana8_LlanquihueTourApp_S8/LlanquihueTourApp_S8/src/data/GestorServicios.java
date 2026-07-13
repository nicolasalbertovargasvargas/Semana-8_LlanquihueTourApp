package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de gestionar la colección polimórfica de servicios
 * turísticos de la agencia Llanquihue Tour.
 *
 * **Declara una colección de tipo List con ServicioTuristico como tipo
 * genérico, lo que permite almacenar objetos de cualquier subclase.
 * Al recorrer la lista e invocar mostrarInformacion(), Java determina
 * en tiempo de ejecución qué versión del método ejecutar según el
 * tipo real del objeto → esto es polimorfismo.**
 *
 * @author Nicolás Vargas
 * 
 */
public class GestorServicios {

    // 1.0 Colección polimórfica de servicios turísticos
    /**
     * 1.1 Lista de tipo List con ServicioTuristico que almacena
     * objetos de distintas subclases en una misma colección.
     */
    private List<ServicioTuristico> servicios;

    // =========================================================
    // 2.0 Constructor
    // =========================================================

    /**
     * 2.1 Constructor de GestorServicios.
     * Inicializa la colección y la carga con objetos de prueba.
     */
    public GestorServicios() {
        // 2.1.1 Crear el ArrayList vacío con tipo genérico ServicioTuristico
        this.servicios = new ArrayList<>();
        // 2.1.2 Cargar los objetos de prueba
        cargarServicios();
    }

    // =========================================================
    // 3.0 Carga de objetos en la colección polimórfica
    // =========================================================

    /**
     * 3.1 Crea al menos 5 instancias combinando las distintas subclases
     * y las agrega a la colección List con ServicioTuristico.
     *
     * **Aunque la lista es de tipo ServicioTuristico, puede almacenar
     * objetos de RutaGastronomica, PaseoLacustre y ExcursionCultural
     * porque todas heredan de ServicioTuristico → polimorfismo.**
     */
    private void cargarServicios() {

        // 3.1.1 Agregar objetos RutaGastronomica a la colección
        servicios.add(new RutaGastronomica(
            "Ruta del Queso y la Cerveza Artesanal", 4, 5));

        servicios.add(new RutaGastronomica(
            "Sabores de Frutillar", 3, 4));

        // 3.1.2 Agregar objetos PaseoLacustre a la colección
        servicios.add(new PaseoLacustre(
            "Paseo Lago Llanquihue", 2, "Lancha a Motor"));

        servicios.add(new PaseoLacustre(
            "Recorrido Isla Huar", 3, "Bote de Remos"));

        // 3.1.3 Agregar objetos ExcursionCultural a la colección
        servicios.add(new ExcursionCultural(
            "Historia de Llanquihue", 5, "Museo Municipal"));

        servicios.add(new ExcursionCultural(
            "Raices Coloniales de Puerto Octay", 6, "Casco Historico Puerto Octay"));
    }

    // =========================================================
    // 4.0 Recorrido polimórfico de la colección
    // =========================================================

    /**
     * 4.1 Recorre la colección con un bucle for-each e invoca
     * mostrarInformacion() desde referencias de tipo ServicioTuristico.
     *
     * **Java resuelve en tiempo de ejecución qué versión del método
     * mostrarInformacion() ejecutar según el tipo real de cada objeto
     * de la lista. Esto es el principio de polimorfismo.**
     */
    public void mostrarTodos() {

        System.out.println("==============================================");
        System.out.println("   CATALOGO DE SERVICIOS - LLANQUIHUE TOUR   ");
        System.out.println("==============================================\n");

        // 4.1.1 Recorrer la lista con for-each
        // 4.1.2 La variable "s" es de tipo ServicioTuristico (referencia al padre)
        for (ServicioTuristico s : servicios) {
            // 4.1.3 Java decide qué mostrarInformacion() ejecutar según el objeto real
            s.mostrarInformacion();
        }

        System.out.println("\n==============================================");
        System.out.println("   FIN DEL CATALOGO                          ");
        System.out.println("==============================================");
    }

    // =========================================================
    // 5.0 Getter de la colección
    // =========================================================

    /**
     * 5.1 Retorna la colección completa de servicios.
     *
     * @return List con todos los objetos ServicioTuristico
     */
    public List<ServicioTuristico> getServicios() {
        return servicios;
    }
}
