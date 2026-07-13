package model;

/**
 * Subclase que representa una ruta gastronómica.
 * Hereda de ServicioTuristico y sobrescribe mostrarInformacion()
 * con información específica del tipo.
 *
 * @author Nicolás Vargas
 * @see ServicioTuristico
 */
public class RutaGastronomica extends ServicioTuristico {

    // 1.0 Atributo privado propio
    /** 1.1 Número de paradas gastronómicas de la ruta */
    private int numeroDeParadas;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar atributos heredados.
     *
     * @param nombre          Nombre de la ruta
     * @param duracionHoras   Duración en horas
     * @param numeroDeParadas Número de paradas
     */
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        // 2.1.1 Llamar al constructor de la superclase
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.numeroDeParadas = numeroDeParadas;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public RutaGastronomica() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.numeroDeParadas = 0;
    }

    // =========================================================
    // 3.0 Getter y Setter
    // =========================================================

    /**
     * 3.1 Retorna el número de paradas.
     *
     * @return Número de paradas
     */
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    /**
     * 3.2 Establece el número de paradas.
     *
     * @param numeroDeParadas Número de paradas
     */
    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    // =========================================================
    // 4.0 Sobrescritura de mostrarInformacion - polimorfismo
    // =========================================================

    /**
     * 4.1 Sobrescribe mostrarInformacion() de la superclase.
     *
     * **Al llamar este método desde una referencia ServicioTuristico
     * que apunta a un objeto RutaGastronomica, Java ejecuta esta
     * versión automaticamente → polimorfismo en accion.**
     */
    @Override
    public void mostrarInformacion() {
        // 4.1.1 Mostrar información específica de la ruta gastronómica
        System.out.println("[RUTA GASTRONOMICA] "
                         + super.toString()
                         + " | Paradas: " + numeroDeParadas);
    }

    // =========================================================
    // 5.0 Implementación explícita del contrato Registrable
    // =========================================================

    /**
     * 5.1 Sobrescribe mostrarResumen() heredado de ServicioTuristico
     * para personalizar el resumen de la ruta gastronómica.
     */
    @Override
    public void mostrarResumen() {
        // 5.1.1 Reutilizar la lógica ya definida en mostrarInformacion()
        mostrarInformacion();
    }

    // =========================================================
    // 6.0 Método toString
    // =========================================================

    /**
     * 6.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa de la ruta
     */
    @Override
    public String toString() {
        // 6.1.1 Usar toString() del padre y agregar atributo propio (sin repetir la etiqueta de tipo)
        return super.toString()
             + " | Paradas: " + numeroDeParadas;
    }
}
