# LlanquihueTourApp – Semana 8

## Nombre del proyecto

**LlanquihueTourApp** – Sistema de gestión para la agencia de turismo Llanquihue Tour.

## Descripción del sistema actualizado

Esta semana el proyecto evoluciona para integrar **interfaces, polimorfismo y validación de tipos con `instanceof`**, además de una **interfaz gráfica básica** para el ingreso y visualización de datos.

Se incorporó la interfaz `Registrable`, que define el contrato común `mostrarResumen()`. Tanto la jerarquía de servicios turísticos (Semana 7) como las nuevas entidades de la agencia — guías turísticos, vehículos y colaboradores externos — implementan esta interfaz, lo que permite gestionarlas todas desde una **misma colección genérica**, sin importar su jerarquía de origen.

Se agregó también una nueva jerarquía de personas (`Persona` → `GuiaTuristico`, `ColaboradorExterno`) y una clase independiente (`Vehiculo`) que implementa `Registrable` directamente. La clase `GestorEntidades` recorre la colección `List<Registrable>` usando `instanceof` para diferenciar el tipo real de cada objeto y aplicar lógica adicional según corresponda. Finalmente, se construyó una GUI simple con `JFrame` y `JOptionPane` (`VentanaEntidades`) que permite ingresar guías turísticos y vehículos, y visualizar el resumen de todo lo registrado.

---

## Clases e interfaces utilizadas

### Paquete `model`

| Clase / Interfaz | Descripción |
|---|---|
| `Registrable` | Interfaz que declara `mostrarResumen()`. Contrato común de todas las entidades gestionables. |
| `ServicioTuristico` | Superclase de servicios turísticos. Implementa `Registrable`. |
| `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Subclases de `ServicioTuristico`. Sobrescriben `mostrarInformacion()` y `mostrarResumen()`. |
| `Persona` | Nueva superclase con atributos comunes (nombre, teléfono). |
| `GuiaTuristico`, `ColaboradorExterno` | Subclases de `Persona` que implementan `Registrable`. |
| `Vehiculo` | Clase que implementa `Registrable` directamente (no extiende `Persona`). |

### Paquete `data`

| Clase | Descripción |
|---|---|
| `GestorServicios` | (Semana 7) Colección `List<ServicioTuristico>` con polimorfismo puro. |
| `GestorEntidades` | (Semana 8) Colección genérica `List<Registrable>` que integra todas las entidades del sistema y usa `instanceof` para diferenciar tipos al recorrerla. |

### Paquete `ui`

| Clase | Descripción |
|---|---|
| `Main` | Punto de entrada. Ejecuta ambos gestores por consola y luego lanza la GUI. |
| `VentanaRegistro` | **JFrame Form** creado con el diseñador visual de NetBeans (incluye `VentanaRegistro.form`). Permite ingresar `GuiaTuristico` y `Vehiculo`, y visualizar el registro general con etiquetas específicas por tipo de entidad (Guía Turístico, Vehículo, Colaborador Externo, Excursión Cultural, Paseo Lacustre, Ruta Gastronómica). |

---

## Estructura del proyecto

```
LlanquihueTourApp_S8/
└── src/
    ├── model/
    │   ├── Registrable.java
    │   ├── ServicioTuristico.java
    │   ├── RutaGastronomica.java
    │   ├── PaseoLacustre.java
    │   ├── ExcursionCultural.java
    │   ├── Persona.java
    │   ├── GuiaTuristico.java
    │   ├── ColaboradorExterno.java
    │   └── Vehiculo.java
    ├── data/
    │   ├── GestorServicios.java
    │   └── GestorEntidades.java
    └── ui/
        ├── Main.java
        ├── VentanaRegistro.java
        └── VentanaRegistro.form
```

---

## Instrucciones para compilar y ejecutar

### En NetBeans

1. Abre NetBeans IDE.
2. Ve a **File → Open Project** y selecciona la carpeta `LlanquihueTourApp_S8`.
3. Haz clic derecho sobre el proyecto → **Build** (`F11`).
4. Haz clic derecho sobre el proyecto → **Run** (`F6`) o ejecuta la clase `ui.Main`.
5. La consola de NetBeans mostrará el catálogo de servicios y el registro de entidades; luego se abrirá la ventana gráfica.

### Desde línea de comandos

```bash
# Compilar
javac -d out src/model/*.java src/data/*.java src/ui/*.java

# Ejecutar
java -cp out ui.Main
```

---

## Autor

- **Nombre:** Nicolás Vargas
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Institución:** DuocUC Online
- **Semana:** 8 – Experiencia 3
