package model;

/**
 * Subclase que representa una excursión cultural.
 * Hereda de ServicioTuristico y sobrescribe mostrarInformacion()
 * con información específica del tipo.
 *
 * @author Nicolás Vargas
 * @see ServicioTuristico
 */
public class ExcursionCultural extends ServicioTuristico {

    // 1.0 Atributo privado propio
    /** 1.1 Lugar histórico que se visita en la excursión */
    private String lugarHistorico;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar atributos heredados.
     *
     * @param nombre         Nombre de la excursión
     * @param duracionHoras  Duración en horas
     * @param lugarHistorico Lugar histórico visitado
     */
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        // 2.1.1 Llamar al constructor de la superclase
        super(nombre, duracionHoras);
        // 2.1.2 Asignar atributo propio
        this.lugarHistorico = lugarHistorico;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public ExcursionCultural() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.lugarHistorico = "";
    }

    // =========================================================
    // 3.0 Getter y Setter
    // =========================================================

    /**
     * 3.1 Retorna el lugar histórico.
     *
     * @return Lugar histórico
     */
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    /**
     * 3.2 Establece el lugar histórico.
     *
     * @param lugarHistorico Lugar histórico
     */
    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    // =========================================================
    // 4.0 Sobrescritura de mostrarInformacion - polimorfismo
    // =========================================================

    /**
     * 4.1 Sobrescribe mostrarInformacion() de la superclase.
     *
     * **Al llamar este método desde una referencia ServicioTuristico
     * que apunta a un objeto ExcursionCultural, Java ejecuta esta
     * versión automaticamente → polimorfismo en accion.**
     */
    @Override
    public void mostrarInformacion() {
        // 4.1.1 Mostrar información específica de la excursión cultural
        System.out.println("[EXCURSION CULTURAL] "
                         + super.toString()
                         + " | Lugar Historico: " + lugarHistorico);
    }

    // =========================================================
    // 5.0 Implementación explícita del contrato Registrable
    // =========================================================

    /**
     * 5.1 Sobrescribe mostrarResumen() heredado de ServicioTuristico
     * para personalizar el resumen de la excursión cultural.
     *
     * **Aunque ServicioTuristico ya delega mostrarResumen() en
     * mostrarInformacion(), aquí se sobrescribe explícitamente para
     * dejar claro que ExcursionCultural cumple el contrato Registrable
     * con su propio comportamiento.**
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
     * @return Cadena con información completa de la excursión
     */
    @Override
    public String toString() {
        // 6.1.1 Usar toString() del padre y agregar atributo propio (sin repetir la etiqueta de tipo)
        return super.toString()
             + " | Lugar Historico: " + lugarHistorico;
    }
}
