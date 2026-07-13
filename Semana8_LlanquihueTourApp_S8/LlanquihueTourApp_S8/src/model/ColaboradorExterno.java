package model;

/**
 * Subclase que representa a un colaborador externo que presta
 * servicios puntuales a la agencia (por ejemplo, proveedores o
 * empresas asociadas). Hereda de Persona e implementa Registrable.
 *
 * @author Nicolás Vargas
 * @see Persona
 * @see Registrable
 */
public class ColaboradorExterno extends Persona implements Registrable {

    // 1.0 Atributos privados propios
    /** 1.1 Nombre de la empresa que representa el colaborador */
    private String empresa;

    /** 1.2 Especialidad o rubro del colaborador */
    private String especialidad;

    // =========================================================
    // 2.0 Constructores
    // =========================================================

    /**
     * 2.1 Constructor CON parámetros.
     * Usa super() para inicializar los atributos heredados de Persona.
     *
     * @param nombre       Nombre del colaborador
     * @param telefono     Teléfono de contacto
     * @param empresa      Empresa que representa
     * @param especialidad Especialidad o rubro
     */
    public ColaboradorExterno(String nombre, String telefono, String empresa, String especialidad) {
        // 2.1.1 Llamar al constructor de la superclase Persona
        super(nombre, telefono);
        // 2.1.2 Asignar atributos propios
        this.empresa = empresa;
        this.especialidad = especialidad;
    }

    /**
     * 2.2 Constructor SIN parámetros.
     */
    public ColaboradorExterno() {
        // 2.2.1 Llamar al constructor vacío del padre
        super();
        this.empresa = "";
        this.especialidad = "";
    }

    // =========================================================
    // 3.0 Getters y Setters
    // =========================================================

    /**
     * 3.1 Retorna la empresa del colaborador.
     *
     * @return Nombre de la empresa
     */
    public String getEmpresa() {
        return empresa;
    }

    /**
     * 3.2 Establece la empresa del colaborador.
     *
     * @param empresa Nombre de la empresa
     */
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /**
     * 3.3 Retorna la especialidad del colaborador.
     *
     * @return Especialidad o rubro
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * 3.4 Establece la especialidad del colaborador.
     *
     * @param especialidad Especialidad o rubro
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // =========================================================
    // 4.0 Implementación del contrato Registrable
    // =========================================================

    /**
     * 4.1 Implementa mostrarResumen() exigido por Registrable.
     */
    @Override
    public void mostrarResumen() {
        // 4.1.1 Mostrar información específica del colaborador externo
        System.out.println("[COLABORADOR EXTERNO] " + super.toString()
                         + " | Empresa: " + empresa
                         + " | Especialidad: " + especialidad);
    }

    // =========================================================
    // 5.0 Método toString
    // =========================================================

    /**
     * 5.1 Sobrescribe toString() de la superclase.
     *
     * @return Cadena con información completa del colaborador
     */
    @Override
    public String toString() {
        // 5.1.1 Usar toString() del padre y agregar atributos propios (sin repetir la etiqueta de tipo)
        return super.toString()
             + " | Empresa: " + empresa
             + " | Especialidad: " + especialidad;
    }
}
