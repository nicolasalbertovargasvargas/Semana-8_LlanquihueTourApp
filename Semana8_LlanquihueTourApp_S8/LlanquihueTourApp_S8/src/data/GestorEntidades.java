package data;

import model.ColaboradorExterno;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;
import model.Vehiculo;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de gestionar la colección polimórfica de entidades
 * de la agencia Llanquihue Tour: servicios turísticos, guías,
 * vehículos y colaboradores externos.
 *
 * **Declara una colección genérica de tipo List con Registrable como
 * tipo parametrizado. Como todas las entidades del sistema implementan
 * Registrable, pueden convivir en la misma colección sin importar su
 * jerarquía de origen. Al recorrerla se usa instanceof para identificar
 * el tipo real de cada objeto y aplicar lógica diferenciada.**
 *
 * @author Nicolás Vargas
 */
public class GestorEntidades {

    // 1.0 Colección genérica de entidades registrables
    /**
     * 1.1 Lista de tipo List con Registrable que almacena objetos de
     * cualquier clase que implemente la interfaz.
     */
    private List<Registrable> entidades;

    // =========================================================
    // 2.0 Constructor
    // =========================================================

    /**
     * 2.1 Constructor de GestorEntidades.
     * Inicializa la colección y la carga con objetos de prueba.
     */
    public GestorEntidades() {
        // 2.1.1 Crear el ArrayList vacío con tipo genérico Registrable
        this.entidades = new ArrayList<>();
        // 2.1.2 Cargar los objetos de prueba
        cargarEntidadesIniciales();
    }

    // =========================================================
    // 3.0 Carga inicial de entidades de prueba
    // =========================================================

    /**
     * 3.1 Crea instancias combinando las distintas clases del sistema
     * y las agrega a la colección genérica.
     */
    private void cargarEntidadesIniciales() {

        // 3.1.1 Agregar servicios turísticos ya existentes
        entidades.add(new RutaGastronomica("Ruta del Queso y la Cerveza Artesanal", 4, 5));
        entidades.add(new PaseoLacustre("Paseo Lago Llanquihue", 2, "Lancha a Motor"));
        entidades.add(new ExcursionCultural("Historia de Llanquihue", 5, "Museo Municipal"));

        // 3.1.2 Agregar guías turísticos
        entidades.add(new GuiaTuristico("Marcela Soto", "+56 9 1234 5678", "Español", 6));
        entidades.add(new GuiaTuristico("John Smith", "+56 9 8765 4321", "Ingles", 3));

        // 3.1.3 Agregar vehículos
        entidades.add(new Vehiculo("HJKL-23", "Van", 12));

        // 3.1.4 Agregar colaboradores externos
        entidades.add(new ColaboradorExterno("Restaurante El Fogon", "+56 65 234 5678",
                "El Fogon Ltda.", "Gastronomia"));
    }

    // =========================================================
    // 4.0 Agregar nuevas entidades a la colección
    // =========================================================

    /**
     * 4.1 Agrega una nueva entidad a la colección genérica.
     *
     * @param entidad Objeto que implementa Registrable
     */
    public void agregarEntidad(Registrable entidad) {
        // 4.1.1 Agregar el objeto recibido a la lista
        entidades.add(entidad);
    }

    // =========================================================
    // 5.0 Recorrido polimórfico con instanceof
    // =========================================================

    /**
     * 5.1 Recorre la colección con un bucle for-each, invoca
     * mostrarResumen() en cada objeto y usa instanceof para aplicar
     * una línea adicional de lógica diferenciada según el tipo real.
     *
     * **Aunque "entidad" es de tipo Registrable, instanceof permite
     * identificar en tiempo de ejecución si el objeto real es un
     * GuiaTuristico, un Vehiculo, un ColaboradorExterno, etc., y así
     * aplicar un comportamiento extra específico de ese tipo.**
     */
    public void mostrarTodasLasEntidades() {

        System.out.println("==================================================");
        System.out.println("   REGISTRO GENERAL - LLANQUIHUE TOUR             ");
        System.out.println("==================================================\n");

        // 5.1.1 Recorrer la colección con for-each
        for (Registrable entidad : entidades) {

            // 5.1.2 Invocar el método polimórfico común a todas las entidades
            entidad.mostrarResumen();

            // 5.1.3 Usar instanceof para diferenciar el tipo real del objeto
            if (entidad instanceof GuiaTuristico) {
                System.out.println("   -> Tipo: Guia Turistico (personal de la agencia)");

            } else if (entidad instanceof Vehiculo) {
                System.out.println("   -> Tipo: Vehiculo (recurso de transporte)");

            } else if (entidad instanceof ColaboradorExterno) {
                System.out.println("   -> Tipo: Colaborador Externo (proveedor asociado)");

            } else if (entidad instanceof ExcursionCultural) {
                System.out.println("   -> Tipo: Excursion Cultural (servicio turistico)");

            } else if (entidad instanceof PaseoLacustre) {
                System.out.println("   -> Tipo: Paseo Lacustre (servicio turistico)");

            } else if (entidad instanceof RutaGastronomica) {
                System.out.println("   -> Tipo: Ruta Gastronomica (servicio turistico)");
            }

            System.out.println();
        }

        System.out.println("==================================================");
        System.out.println("   FIN DEL REGISTRO                              ");
        System.out.println("==================================================");
    }

    // =========================================================
    // 6.0 Getter de la colección
    // =========================================================

    /**
     * 6.1 Retorna la colección completa de entidades.
     *
     * @return List con todos los objetos Registrable
     */
    public List<Registrable> getEntidades() {
        return entidades;
    }
}
