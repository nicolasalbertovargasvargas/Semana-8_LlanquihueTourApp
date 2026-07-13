package model;

/**
 * Clase base que representa a una persona vinculada a la operación
 * de la agencia Llanquihue Tour.
 *
 * **Concentra los atributos comunes (nombre y teléfono) que
 * comparten las distintas personas que trabajan con la agencia.
 * Las subclases GuiaTuristico y ColaboradorExterno heredan de esta
 * clase y además implementan Registrable para integrarse a la
 * colección polimórfica del sistema.**
 *
 * @author Nicolás Vargas
 */
public class Persona {

    // 1.0 Atributos privados de la superclase
    /** 1.1 Nombre completo de la persona */
    private String nombre;

    /** 1.2 Teléfono de contacto de la persona */
    private String telefono;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     *
     * @param nombre   Nombre completo
     * @param telefono Teléfono de contacto
     */
    public Persona(String nombre, String telefono) {
        // 2.1.1 Asignar nombre
        this.nombre = nombre;
        // 2.1.2 Asignar teléfono
        this.telefono = telefono;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public Persona() {
        // 2.2.1 Valores por defecto
        this.nombre = "";
        this.telefono = "";
    }

    // =========================================================
    // 3.0 Getters
    // =========================================================

    /**
     * 3.1 Retorna el nombre de la persona.
     *
     * @return Nombre completo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * 3.2 Retorna el teléfono de la persona.
     *
     * @return Teléfono de contacto
     */
    public String getTelefono() {
        return telefono;
    }

    // =========================================================
    // 4.0 Setters
    // =========================================================

    /**
     * 4.1 Establece el nombre de la persona.
     *
     * @param nombre Nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * 4.2 Establece el teléfono de la persona.
     *
     * @param telefono Teléfono de contacto
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Retorna una representación legible de la persona.
     *
     * @return Cadena con nombre y teléfono
     */
    @Override
    public String toString() {
        // 5.1.1 Formato base heredable por las subclases
        return "Nombre: " + nombre + " | Telefono: " + telefono;
    }
}
