package model;

/**
 * Interfaz que define el contrato de comportamiento común para todas
 * las entidades gestionables del sistema Llanquihue Tour.
 *
 * **Cualquier clase que implemente Registrable se compromete a
 * proveer una versión propia de mostrarResumen(). Gracias a esto,
 * el sistema puede tratar de forma unificada objetos de clases muy
 * distintas (servicios turísticos, guías, vehículos, colaboradores)
 * dentro de una misma colección, aplicando polimorfismo.**
 *
 * @author Nicolás Vargas
 */
public interface Registrable {

    /**
     * 1.0 Muestra un resumen representativo de la entidad.
     *
     * Cada clase que implemente esta interfaz debe definir su propia
     * lógica para mostrar la información relevante de ese tipo de
     * entidad.
     */
    void mostrarResumen();
}
