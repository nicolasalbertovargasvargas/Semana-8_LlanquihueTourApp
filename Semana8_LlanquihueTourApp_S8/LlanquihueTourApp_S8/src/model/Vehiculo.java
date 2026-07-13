package model;

/**
 * Clase que representa un vehículo utilizado por la agencia para
 * trasladar turistas (por ejemplo, vans o minibuses). No extiende
 * de Persona porque no representa a una persona, pero sí implementa
 * Registrable para integrarse a la misma colección polimórfica que
 * el resto de las entidades del sistema.
 *
 * @author Nicolás Vargas
 * @see Registrable
 */
public class Vehiculo implements Registrable {

    // 1.0 Atributos privados
    /** 1.1 Patente del vehículo */
    private String patente;

    /** 1.2 Tipo de vehículo (van, minibus, etc.) */
    private String tipoVehiculo;

    /** 1.3 Capacidad de pasajeros del vehículo */
    private int capacidad;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param patente      Patente del vehículo
     * @param tipoVehiculo Tipo de vehículo
     * @param capacidad    Capacidad de pasajeros
     */
    public Vehiculo(String patente, String tipoVehiculo, int capacidad) {
        // 2.1.1 Asignar patente
        this.patente = patente;
        // 2.1.2 Asignar tipo de vehículo
        this.tipoVehiculo = tipoVehiculo;
        // 2.1.3 Asignar capacidad
        this.capacidad = capacidad;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Vehiculo() {
        // 2.2.1 Valores por defecto
        this.patente = "";
        this.tipoVehiculo = "";
        this.capacidad = 0;
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /**
     * 3.1 Retorna la patente del vehículo.
     *
     * @return Patente
     */
    public String getPatente() {
        return patente;
    }

    /**
     * 3.2 Establece la patente del vehículo.
     *
     * @param patente Patente
     */
    public void setPatente(String patente) {
        this.patente = patente;
    }

    /**
     * 3.3 Retorna el tipo de vehículo.
     *
     * @return Tipo de vehículo
     */
    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    /**
     * 3.4 Establece el tipo de vehículo.
     *
     * @param tipoVehiculo Tipo de vehículo
     */
    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    /**
     * 3.5 Retorna la capacidad de pasajeros.
     *
     * @return Capacidad de pasajeros
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * 3.6 Establece la capacidad de pasajeros.
     *
     * @param capacidad Capacidad de pasajeros
     */
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa mostrarResumen() exigido por Registrable.
     */
    @Override
    public void mostrarResumen() {
        // 4.1.1 Mostrar información específica del vehículo
        System.out.println("[VEHICULO] Patente: " + patente
                         + " | Tipo: " + tipoVehiculo
                         + " | Capacidad: " + capacidad + " pasajeros");
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible del vehículo.
     *
     * @return Cadena con la información del vehículo
     */
    @Override
    public String toString() {
        // 5.1.1 Formato con todos los atributos del vehículo (sin repetir la etiqueta de tipo)
        return "Patente: " + patente
             + " | Tipo: " + tipoVehiculo
             + " | Capacidad: " + capacidad + " pasajeros";
    }
}
