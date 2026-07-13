package model;

/**
 * Subclase que representa un paseo lacustre.
 * Hereda de ServicioTuristico y sobrescribe mostrarInformacion()
 * con información específica del tipo.
 *
 * @author Nicolás Vargas
 * @see ServicioTuristico
 */
public class PaseoLacustre extends ServicioTuristico {

    // 1.0 Atributo privado propio
    /** 1.1 Tipo de embarcación utilizada en el paseo */
    private String tipoEmbarcacion;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar atributos heredados.
     *
     * @param nombre          Nombre del paseo
     * @param duracionHoras   Duración en horas
     * @param tipoEmbarcacion Tipo de embarcación
     */
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        // 2.1.1 Llamar al constructor de la superclase
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public PaseoLacustre() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.tipoEmbarcacion = "";
    }

    // =========================================================
    // 3.0 Getter y Setter
    // =========================================================

    /**
     * 3.1 Retorna el tipo de embarcación.
     *
     * @return Tipo de embarcación
     */
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    /**
     * 3.2 Establece el tipo de embarcación.
     *
     * @param tipoEmbarcacion Tipo de embarcación
     */
    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // =========================================================
    // 4.0 Sobrescritura de mostrarInformacion - polimorfismo
    // =========================================================

    /**
     * 4.1 Sobrescribe mostrarInformacion() de la superclase.
     *
     * **Al llamar este método desde una referencia ServicioTuristico
     * que apunta a un objeto PaseoLacustre, Java ejecuta esta
     * versión automaticamente → polimorfismo en accion.**
     */
    @Override
    public void mostrarInformacion() {
        // 4.1.1 Mostrar información específica del paseo lacustre
        System.out.println("[PASEO LACUSTRE] "
                         + super.toString()
                         + " | Embarcacion: " + tipoEmbarcacion);
    }

    // =========================================================
    // 5.0 Implementación explícita del contrato Registrable
    // =========================================================

    /**
     * 5.1 Sobrescribe mostrarResumen() heredado de ServicioTuristico
     * para personalizar el resumen del paseo lacustre.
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
     * @return Cadena con información completa del paseo
     */
    @Override
    public String toString() {
        // 6.1.1 Usar toString() del padre y agregar atributo propio (sin repetir la etiqueta de tipo)
        return super.toString()
             + " | Embarcacion: " + tipoEmbarcacion;
    }
}
