package model;

/**
 * Subclase que representa a un guía turístico de la agencia.
 * Hereda de Persona y además implementa Registrable, aplicando
 * el mismo contrato común que comparten los servicios turísticos,
 * los vehículos y los colaboradores externos.
 *
 * @author Nicolás Vargas
 * @see Persona
 * @see Registrable
 */
public class GuiaTuristico extends Persona implements Registrable {

    // 1.0 Atributos privados propios
    /** 1.1 Idioma principal en que el guía atiende a los turistas */
    private String idioma;

    /** 1.2 Años de experiencia del guía en la agencia */
    private int aniosExperiencia;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos heredados de Persona.
     *
     * @param nombre           Nombre del guía
     * @param telefono         Teléfono de contacto
     * @param idioma           Idioma principal de atención
     * @param aniosExperiencia Años de experiencia
     */
    public GuiaTuristico(String nombre, String telefono, String idioma, int aniosExperiencia) {
        // 2.1.1 Llamar al constructor de la superclase Persona
        super(nombre, telefono);
        // 2.1.2 Asignar atributos propios
        this.idioma = idioma;
        this.aniosExperiencia = aniosExperiencia;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public GuiaTuristico() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.idioma = "";
        this.aniosExperiencia = 0;
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /**
     * 3.1 Retorna el idioma principal del guía.
     *
     * @return Idioma de atención
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * 3.2 Establece el idioma principal del guía.
     *
     * @param idioma Idioma de atención
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * 3.3 Retorna los años de experiencia del guía.
     *
     * @return Años de experiencia
     */
    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    /**
     * 3.4 Establece los años de experiencia del guía.
     *
     * @param aniosExperiencia Años de experiencia
     */
    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa mostrarResumen() exigido por Registrable.
     *
     * **Cada tipo de entidad personaliza este método según su propia
     * naturaleza. Aquí se combina la información heredada de Persona
     * (nombre, teléfono) con los atributos propios del guía.**
     */
    @Override
    public void mostrarResumen() {
        // 4.1.1 Mostrar información específica del guía turístico
        System.out.println("[GUIA TURISTICO] " + super.toString()
                         + " | Idioma: " + idioma
                         + " | Experiencia: " + aniosExperiencia + " anios");
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa del guía
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributos propios (sin repetir la etiqueta de tipo)
        return super.toString()
             + " | Idioma: " + idioma
             + " | Experiencia: " + aniosExperiencia + " anios";
    }
}
