package model;

/**
 * Clase base que representa un servicio turístico genérico
 * ofrecido por la agencia Llanquihue Tour.
 *
 * **Contiene los atributos comunes nombre y duracionHoras,
 * y define el método mostrarInformacion() que las subclases
 * deben sobrescribir para aplicar polimorfismo. Además implementa
 * Registrable, incorporando el servicio turístico al mismo contrato
 * común que comparten las nuevas entidades de la agencia (guías,
 * vehículos y colaboradores externos).**
 *
 * @author Nicolás Vargas
 * 
 */
public class ServicioTuristico implements Registrable {

    // 1.0 Atributos privados de la superclase
    /** 1.1 Nombre del servicio turístico */
    private String nombre;

    /** 1.2 Duración del servicio en horas */
    private int duracionHoras;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre        Nombre del servicio
     * @param duracionHoras Duración en horas
     */
    public ServicioTuristico(String nombre, int duracionHoras) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar duración
        this.duracionHoras = duracionHoras;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public ServicioTuristico() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.duracionHoras = 0;
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el nombre del servicio.
     *
     * @return Nombre del servicio
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 3.2 Retorna la duración del servicio.
     *
     * @return Duración en horas
     */
    public int getDuracionHoras() {
        return duracionHoras;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el nombre del servicio.
     *
     * @param nombre Nombre del servicio
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * 4.2 Establece la duración del servicio.
     *
     * @param duracionHoras Duración en horas
     */
    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    // =========================================================
    // 5.0 Método mostrarInformacion - base para polimorfismo
    // =========================================================

    /**
     * 5.1 Muestra la información básica del servicio por consola.
     *
     * **Las subclases sobrescriben este método con @Override
     * para mostrar información específica de cada tipo de servicio.
     * Al invocar este método desde una referencia de tipo
     * ServicioTuristico, Java ejecuta automáticamente la versión
     * correcta según el objeto real → polimorfismo.**
     */
    public void mostrarInformacion() {
        // 5.1.1 Mostrar datos base del servicio
        System.out.println("Servicio: " + nombre
                         + " | Duracion: " + duracionHoras + " horas");
    }

    // =========================================================
    // 6.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 6.1 Implementación base de mostrarResumen() exigida por la
     * interfaz Registrable.
     *
     * **Se apoya en mostrarInformacion(), que cada subclase sobrescribe
     * con su propio comportamiento. Así, al invocar mostrarResumen()
     * desde una referencia Registrable, Java ejecuta en tiempo de
     * ejecución la versión de mostrarInformacion() correspondiente al
     * tipo real del objeto → polimorfismo.**
     */
    @Override
    public void mostrarResumen() {
        // 6.1.1 Delegar en mostrarInformacion() para reutilizar la lógica ya sobrescrita
        mostrarInformacion();
    }

    // =========================================================
    // 7.0 Método toString
    // =========================================================

    /**
     * 7.1 Retorna una representación legible del servicio.
     *
     * @return Cadena con nombre y duración
     */
    @Override
    public String toString() {
        // 7.1.1 Formato base heredable por las subclases
        return "Nombre: " + nombre
             + " | Duracion: " + duracionHoras + " horas";
    }
}
