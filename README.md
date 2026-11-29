![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Semana 6: Creando jerarquías de clases con herencia simple – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Luis Antonio Julio Saurith
- **Sección:** PRY2202-004A
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## Índice de contenidos

- [Descripción y objetivo](#descripcion-y-objetivo)
- [Tecnologías utilizadas](#tecnologias-utilizadas)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Clases y responsabilidades](#clases-y-responsabilidades)
- [Jerarquía de clases y conceptos de POO](#jerarquía-de-clases-y-conceptos-de-poo)
- [Polimorfismo y colecciones](#polimorfismo-y-colecciones)
- [Validaciones y manejo de excepciones](#validaciones-y-manejo-de-excepciones)
- [Catálogo de servicios turísticos](#catálogo-de-servicios-turísticos)
- [Presentación en consola](#presentación-en-consola)
- [Lectura de empleados y estructura del CSV](#lectura-de-empleados-y-estructura-del-csv)
- [Operaciones de ServicioEmpleados](#operaciones-de-servicioempleados)
- [Evolución del proyecto](#evolución-del-proyecto)
- [Compilar y ejecutar en IntelliJ IDEA](#compilar-y-ejecutar-en-intellij-idea)
- [Logging del módulo de empleados](#logging-del-módulo-de-empleados)
- [Cumplimiento de la rúbrica de la Semana 6](#cumplimiento-de-la-rúbrica-de-la-semana-6)

<a name="descripcion-y-objetivo"></a>

## 📘 Descripción y objetivo

LlanquihueTour es una aplicación de consola que evoluciona desde las actividades anteriores de Desarrollo Orientado a Objetos I. Esta entrega corresponde a la **actividad formativa individual de la Semana 6: «Creando jerarquías de clases con herencia simple»** de Duoc UC.

El objetivo es representar distintos servicios turísticos mediante herencia simple, una superclase abstracta, reutilización de atributos y métodos, especialización mediante subclases, sobrescritura, polimorfismo y encapsulamiento con validación de atributos. El flujo actual genera seis servicios y muestra sus características en consola.

Se conserva el módulo de empleados de las semanas anteriores: representa personas, direcciones y empleados, permite leer un CSV y consultar colecciones en memoria. Sus clases siguen disponibles, pero la ejecución actual de `Main` está dedicada al catálogo turístico.

<a name="tecnologias-utilizadas"></a>

## ⚙️ Tecnologías utilizadas

- Java 21 y su biblioteca estándar: colecciones, `java.time`, `java.nio.file`, `java.text.NumberFormat`, `java.util.Locale` y `java.util.logging` (JUL).
- IntelliJ IDEA para compilar y ejecutar.
- Git para el control de versiones.

No utiliza dependencias externas, frameworks, Maven ni Gradle. El repositorio no incluye pruebas automatizadas.

<a name="estructura-del-proyecto"></a>

## 🧱 Estructura del proyecto

```plaintext
LlanquihueTour/
├── docs/
│   └── images/
│       └── catalogo-servicios.png
├── src/cl/duoc/llanquihuetour/
│   ├── data/
│   │   ├── GestorServicios.java
│   │   └── LectorEmpleados.java
│   ├── exceptions/CampoVacioException.java
│   ├── model/
│   │   ├── Direccion.java
│   │   ├── Empleado.java
│   │   ├── ExcursionCultural.java
│   │   ├── PaseoLacustre.java
│   │   ├── Persona.java
│   │   ├── RutaGastronomica.java
│   │   └── ServicioTuristico.java
│   ├── service/ServicioEmpleados.java
│   ├── ui/
│   │   ├── Consola.java
│   │   └── Main.java
│   └── utils/
│       ├── ColorConsola.java
│       └── Validador.java
├── resources/empleados.csv
├── .gitignore
└── README.md
```

El árbol muestra las fuentes, el recurso y los archivos principales del proyecto. La configuración local de IntelliJ (`.idea/`, `*.iml`) y los archivos compilados están excluidos del control de versiones. El punto de entrada pertenece al paquete `ui`.

## Clases y responsabilidades

| Clase                 | Responsabilidad                                                                                                                                                                    |
| --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ServicioTuristico`   | Superclase abstracta que encapsula `nombre` (`String`), `duracionHoras` (`double`) y `precio` (`int`); valida asignaciones y proporciona la representación común con `toString()`. |
| `RutaGastronomica`    | Extender `ServicioTuristico` con `numeroDeParadas` (`int`) y sobrescribir `toString()`.                                                                                            |
| `PaseoLacustre`       | Extender `ServicioTuristico` con `tipoEmbarcacion` (`String`) y sobrescribir `toString()`.                                                                                         |
| `ExcursionCultural`   | Extender `ServicioTuristico` con `lugarHistorico` (`String`) y sobrescribir `toString()`.                                                                                          |
| `GestorServicios`     | Generar las seis instancias iniciales mediante `crearServicios()`, que devuelve `List<ServicioTuristico>`.                                                                         |
| `Main`                | Punto de entrada actual: mostrar la bienvenida, obtener los servicios y recorrerlos para imprimirlos.                                                                              |
| `Consola`             | Centralizar `System.out.println()` mediante `imprimir(String mensaje)` e `imprimir(String mensaje, String color)`.                                                                 |
| `ColorConsola`        | Centralizar constantes ANSI y reutilizar el coloreado mediante `colorear(String texto, String color)`, que añade `RESET` al final.                                                 |
| `LectorEmpleados`     | Leer líneas, separar las nueve columnas, construir empleados y omitir registros inválidos con una advertencia.                                                                     |
| `Persona`             | Encapsular nombre, email, teléfono y dirección; validar sus asignaciones.                                                                                                          |
| `Empleado`            | Extender `Persona` con fecha de ingreso y estado activo.                                                                                                                           |
| `Direccion`           | Encapsular calle, número, ciudad y región.                                                                                                                                         |
| `Validador`           | Validar textos obligatorios, convertir el estado booleano de forma estricta y validar números positivos `int` y `double`.                                                          |
| `CampoVacioException` | Representar un texto obligatorio nulo, vacío o compuesto solo por espacios; hereda de `IllegalArgumentException`.                                                                  |
| `ServicioEmpleados`   | Contar empleados activos y consultar empleados por nombre, estado o ciudad.                                                                                                        |

## Jerarquía de clases y conceptos de POO

```mermaid
classDiagram
    class ServicioTuristico {
        <<abstract>>
        -String nombre
        -double duracionHoras
        -int precio
        #ServicioTuristico(String nombre, double duracionHoras, int precio)
        +getNombre() String
        +setNombre(String nombre) void
        +getDuracionHoras() double
        +setDuracionHoras(double duracionHoras) void
        +getPrecio() int
        +setPrecio(int precio) void
        +toString() String
    }
    class RutaGastronomica {
        -int numeroDeParadas
        +RutaGastronomica(String nombre, double duracionHoras, int precio, int numeroDeParadas)
        +getNumeroDeParadas() int
        +setNumeroDeParadas(int numeroDeParadas) void
        +toString() String
    }
    class PaseoLacustre {
        -String tipoEmbarcacion
        +PaseoLacustre(String nombre, double duracionHoras, int precio, String tipoEmbarcacion)
        +getTipoEmbarcacion() String
        +setTipoEmbarcacion(String tipoEmbarcacion) void
        +toString() String
    }
    class ExcursionCultural {
        -String lugarHistorico
        +ExcursionCultural(String nombre, double duracionHoras, int precio, String lugarHistorico)
        +getLugarHistorico() String
        +setLugarHistorico(String lugarHistorico) void
        +toString() String
    }
    ServicioTuristico <|-- RutaGastronomica
    ServicioTuristico <|-- PaseoLacustre
    ServicioTuristico <|-- ExcursionCultural
```

Cada subclase utiliza `extends ServicioTuristico`, por lo que tiene una única superclase directa. Su constructor llama a `super(nombre, duracionHoras, precio)` para inicializar y validar el estado común antes de asignar el atributo específico mediante su setter.

`ServicioTuristico` es abstracta porque representa una categoría general que sirve de base a servicios concretos y no se instancia directamente. Su constructor es `protected`. No declara métodos abstractos: implementa getters, setters y `toString()` compartidos. Esta decisión permite añadir nuevos tipos mediante subclases que reutilicen las reglas comunes y especialicen sus propios datos y presentación.

`@Override` indica al compilador que se sobrescribe un método heredado. En cada subclase, `toString()` incorpora `super.toString().stripTrailing()` para reutilizar la presentación común, retirar el espacio final y añadir el encabezado y atributo específico.

Los atributos del modelo son privados y se accede a ellos mediante getters y setters. En el módulo anterior, `Empleado extends Persona` reutiliza los datos de la persona y su `toString()`; además, `Persona` contiene una referencia a `Direccion`, modelando la composición de sus datos de ubicación.

## Polimorfismo y colecciones

En `GestorServicios.crearServicios()` se declara `List<ServicioTuristico> servicios = new ArrayList<>();`. La interfaz `List` actúa como contrato de colección ordenada y `ArrayList` es la implementación concreta utilizada para almacenar los elementos. Declarar la variable y el retorno mediante la interfaz evita que quienes consumen el método dependan del tipo concreto de lista.

Una misma lista de la superclase almacena instancias de `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`. `Main` recorre esa lista con `forEach` e invoca `servicio.toString()`: Java resuelve dinámicamente la versión sobrescrita según la clase real de cada objeto. Así se muestra cada especialización sin seleccionar manualmente su tipo.

En el módulo de empleados se utiliza `List<Empleado>` en variables y métodos, y `ArrayList<Empleado>` para almacenar empleados y resultados de consultas. `leerLineas()` devuelve `List<String>`. Las consultas crean listas de resultados sin modificar la lista recibida; contienen referencias a los mismos empleados, no copias.

Estas colecciones mantienen información en memoria y no proporcionan persistencia. El catálogo se crea nuevamente en cada ejecución; el módulo de empleados lee un CSV, pero no implementa la escritura de cambios al archivo.

## Validaciones y manejo de excepciones

`Validador` centraliza métodos estáticos reutilizados por el modelo:

| Método                                       | Regla implementada                                                                                                                                            |
| -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `validarTexto(String texto, String tipo)`    | Rechaza `null`, cadenas vacías y textos en blanco mediante `isBlank()`; lanza `CampoVacioException`. Devuelve el texto original, sin recortarlo.              |
| `validarPositivo(int valor, String tipo)`    | Rechaza valores negativos o iguales a cero con `IllegalArgumentException`; devuelve el entero positivo.                                                       |
| `validarPositivo(double valor, String tipo)` | Rechaza valores negativos, cero, `NaN` e infinitos mediante `Double.isFinite()` y la comparación con cero; lanza `IllegalArgumentException`.                  |
| `validarBooleano(String valor)`              | Rechaza `null` y cualquier texto distinto de `true` o `false` con `IllegalArgumentException`; admite mayúsculas y espacios en los extremos mediante `trim()`. |

Las dos versiones de `validarPositivo()` son sobrecargas: Java selecciona la apropiada según el tipo del argumento. Los parámetros numéricos son primitivos, por lo que no admiten `null`.

| Atributo de servicio | Validación aplicada por su setter               |
| -------------------- | ----------------------------------------------- |
| `nombre`             | Texto obligatorio mediante `validarTexto()`.    |
| `duracionHoras`      | `double` finito y estrictamente mayor que cero. |
| `precio`             | `int` estrictamente mayor que cero.             |
| `numeroDeParadas`    | `int` estrictamente mayor que cero.             |
| `tipoEmbarcacion`    | Texto obligatorio mediante `validarTexto()`.    |
| `lugarHistorico`     | Texto obligatorio mediante `validarTexto()`.    |

Los constructores llaman a estos setters, de modo que las mismas reglas se aplican al crear y al modificar los objetos. `CampoVacioException` hereda de `IllegalArgumentException`. En el flujo turístico no hay captura de estas excepciones en `Main`; los datos iniciales definidos en `GestorServicios` cumplen las validaciones.

En el módulo de empleados, `Persona` exige nombre, email y teléfono no vacíos, que el email contenga `@` y que la dirección no sea `null`. No realiza una validación completa del email ni del formato telefónico. `Direccion` exige calle, número, ciudad y región no vacíos; el número es un `String`. `Empleado` exige una fecha no nula y no posterior a `LocalDate.now()`. Las búsquedas por nombre o ciudad rechazan criterios nulos o en blanco mediante `IllegalArgumentException`.

Al leer el CSV, una cantidad incorrecta de columnas o una validación del modelo fallida produce `IllegalArgumentException` (incluida `CampoVacioException`). Una fecha que no se puede convertir produce `DateTimeParseException` antes de construir el empleado. El lector captura ambos casos, registra una advertencia con el número de línea, omite el registro y continúa. Los errores de acceso al archivo se propagan como `IOException` al código que invoque el lector; `Main` actualmente no lo invoca ni gestiona errores de lectura.

## Catálogo de servicios turísticos

`GestorServicios.crearServicios()` genera dos instancias por subclase, en el siguiente orden. Todos los valores corresponden a **datos ficticios de demostración académica**.

| Categoría          | Nombre                     | Duración  | Precio (CLP) | Atributo específico                           |
| ------------------ | -------------------------- | --------- | ------------ | --------------------------------------------- |
| Ruta gastronómica  | Sabores de Puerto Varas    | 2,5 horas | $25.000      | `numeroDeParadas`: 3                          |
| Ruta gastronómica  | Dulces de Frutillar        | 3 horas   | $30.000      | `numeroDeParadas`: 5                          |
| Paseo lacustre     | Lago Todos los Santos      | 4 horas   | $45.000      | `tipoEmbarcacion`: Catamarán                  |
| Paseo lacustre     | Navegación Llanquihue      | 2 horas   | $35.000      | `tipoEmbarcacion`: Lancha                     |
| Excursión cultural | Historia de Frutillar      | 3 horas   | $15.000      | `lugarHistorico`: Museo Colonial Alemán       |
| Excursión cultural | Patrimonio de Puerto Varas | 2 horas   | $12.000      | `lugarHistorico`: Iglesia del Sagrado Corazón |

## Presentación en consola

`ColorConsola` centraliza los códigos ANSI. `colorear(texto, color)` antepone el color y añade `RESET` al final para restablecer el estilo. `Consola.imprimir()` permite imprimir texto simple o coloreado.

| Color    | Uso actual                                           |
| -------- | ---------------------------------------------------- |
| Cian     | Mensaje de bienvenida.                               |
| Amarillo | Encabezados y separadores de rutas gastronómicas.    |
| Azul     | Encabezados y separadores de paseos lacustres.       |
| Magenta  | Encabezados y separadores de excursiones culturales. |
| Verde    | Precios de todos los servicios.                      |

La utilidad también define `ROJO` y `NEGRITA`, aunque el flujo actual no los utiliza. La visualización de colores depende del soporte ANSI del terminal o de la consola del entorno de ejecución.

`ServicioTuristico.toString()` crea un `NumberFormat` mediante `NumberFormat.getCurrencyInstance(Locale.of("es", "CL"))`, que presenta el precio en pesos chilenos con símbolo monetario y separadores locales. Los bloques de texto usan `String.formatted()`: `%-20s` alinea las etiquetas a la izquierda en un ancho mínimo de 20 caracteres, `%.2f` muestra dos decimales para la duración y `%d` presenta el número de paradas. El separador decimal de la duración depende del locale predeterminado de la JVM, ya que `formatted()` no recibe el locale chileno del formato monetario.

Ejemplo representativo del inicio de la salida, sin secuencias ANSI y con coma decimal en la duración; a continuación se imprimen los otros cinco servicios:

```text
¡Bienvenido a Llanquihue Tour!
══════ RUTA GASTRONÓMICA ══════
Nombre               : Sabores de Puerto Varas
Duración             : 2,50 horas
Precio               : $25.000
Paradas              : 3
════════════════════════════════
```

### Evidencia de ejecución

![Ejecución del catálogo con dos rutas gastronómicas, dos paseos lacustres y dos excursiones culturales, sus nombres, duraciones, precios en pesos chilenos y atributos específicos, con colores ANSI por categoría.](docs/images/catalogo-servicios.png)

La captura muestra la ejecución del catálogo con sus seis instancias de servicios turísticos. La presentación específica de cada subclase refleja el polimorfismo mediante la sobrescritura de `toString()`, con colores ANSI para distinguir las categorías y destacar los precios. El ejemplo textual anterior se conserva como referencia accesible.

## Lectura de empleados y estructura del CSV

El recurso conservado es `resources/empleados.csv`. Para utilizar este módulo, se puede invocar `new LectorEmpleados().leerEmpleados("resources/empleados.csv")` desde código que gestione `IOException`, con la raíz del proyecto como directorio de trabajo. Se lee desde el sistema de archivos, no desde el classpath. Esta carga no forma parte del flujo actual de `Main`. `LectorEmpleados.leerLineas()` usa `Files.readAllLines()` con UTF-8. `leerEmpleados()` omite la primera línea, considerada el encabezado, y procesa las siguientes en orden.

Cada registro se divide mediante `split(";", -1)`, que conserva las columnas vacías, y debe tener exactamente nueve campos:

| Posición | Columna          | Contenido y validación                                                                        |
| -------- | ---------------- | --------------------------------------------------------------------------------------------- |
| 1        | `nombreCompleto` | Texto obligatorio.                                                                            |
| 2        | `email`          | Texto obligatorio que debe contener `@`.                                                      |
| 3        | `telefono`       | Texto obligatorio; no se valida un formato telefónico.                                        |
| 4        | `calle`          | Texto obligatorio de la dirección.                                                            |
| 5        | `numero`         | Texto obligatorio; se almacena como `String`.                                                 |
| 6        | `ciudad`         | Texto obligatorio utilizado en la búsqueda por ciudad.                                        |
| 7        | `region`         | Texto obligatorio de la dirección.                                                            |
| 8        | `fechaIngreso`   | Fecha ISO, por ejemplo `2020-04-01`, convertida con `LocalDate.parse()`; no puede ser futura. |
| 9        | `activo`         | `true` o `false`; admite mayúsculas y espacios al principio o al final.                       |

El lector separa por punto y coma; no implementa escape de separadores ni campos entrecomillados. El archivo actual contiene 12 empleados válidos: 8 activos y 4 inactivos.

## Operaciones de ServicioEmpleados

| Método                                | Comportamiento                                                 |
| ------------------------------------- | -------------------------------------------------------------- |
| `contarEmpleadosActivos(empleados)`   | Cuenta los elementos obtenidos al filtrar por estado activo.   |
| `buscarPorNombre(empleados, nombre)`  | Busca coincidencias parciales en el nombre.                    |
| `filtrarPorEstado(empleados, activo)` | Devuelve los empleados cuyo estado coincide con el solicitado. |
| `buscarPorCiudad(empleados, ciudad)`  | Busca coincidencias parciales en la ciudad de la dirección.    |

Las búsquedas por nombre y ciudad eliminan espacios de los extremos del criterio e ignoran mayúsculas mediante `Locale.ROOT`. Conservan el orden original y devuelven una lista vacía si no encuentran coincidencias.

## Evolución del proyecto

| Entrega  | Avances                                                                                                                                                     |
| -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Semana 5 | Organización modular, carga de archivos CSV, colecciones, validaciones y consultas de empleados.                                                            |
| Semana 6 | Jerarquía de servicios turísticos, clase abstracta, herencia simple, sobrescritura, polimorfismo y presentación en consola con colores y formato monetario. |

La demostración anterior de empleados contemplaba siete casos: resumen general, listado completo, búsqueda de `Usagi`, activos, inactivos, búsqueda de `Puerto Montt` y búsqueda de `NombreInexistente`. El CSV contiene una coincidencia para `Usagi` y ninguna para esos dos últimos criterios. Estas consultas siguen siendo posibles mediante `ServicioEmpleados`, pero ya no se ejecutan automáticamente desde `Main`.

## Compilar y ejecutar en IntelliJ IDEA

1. Instala un JDK 21 y abre la carpeta `LlanquihueTour` en IntelliJ IDEA. Para obtener el repositorio, puedes utilizar `git clone https://github.com/luisjulios/LlanquihueTour.git`.
2. En **File → Project Structure → Project**, selecciona JDK 21 como SDK y nivel de lenguaje 21. En **Modules**, utiliza el SDK del proyecto.
3. Marca `src` como **Sources Root** si IntelliJ no reconoce las clases. Si no existe un módulo Java, créalo a partir de las fuentes existentes y selecciona `src` como carpeta de fuentes.
4. En **Settings → Build, Execution, Deployment → Compiler → Java Compiler**, verifica que el bytecode objetivo sea 21.
5. Ejecuta **Build → Build Project** y comprueba que finalice sin errores.
6. Abre `src/cl/duoc/llanquihuetour/ui/Main.java` y ejecuta `main` desde el icono junto al método. La clase principal es **`cl.duoc.llanquihuetour.ui.Main`**.
7. En **Run → Edit Configurations**, verifica la clase principal, JDK 21 y la raíz `LlanquihueTour` como directorio de trabajo.
8. Revisa la consola: aparece la bienvenida en cian y se generan y muestran los seis servicios, con dos instancias de cada subclase en el orden del catálogo. La aplicación termina después del listado.

La ejecución actual no requiere leer el CSV ni solicita datos por teclado. No hay un menú interactivo implementado.

## Logging del módulo de empleados

`LectorEmpleados` utiliza JUL sin dependencias ni configuración adicional. El formato estándar incluye fecha, origen, nivel y mensaje; cuando se adjunta una excepción también muestra su traza.

- **INFO:** informa cuántos empleados fueron aceptados al completar la carga.
- **WARNING:** informa que se omitió una línea inválida. Para validaciones se adjunta la excepción, cuyos mensajes describen reglas o campos sin incluir valores personales. Para fechas se indica `DateTimeParseException` y el formato esperado, sin adjuntar el texto recibido que esa excepción contiene.

Los logs del lector no incluyen nombres, correos, teléfonos, direcciones ni registros CSV completos. `Main` conserva una declaración de logger, pero no la utiliza en su flujo actual. La salida turística se realiza mediante `Consola` y `System.out.println()`.

## Cumplimiento de la rúbrica de la Semana 6

| Requisito académico                                      | Implementación o evidencia disponible                                                                                                                       |
| -------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| 1. Jerarquía con herencia y atributos específicos.       | `ServicioTuristico` abstracta y tres subclases con `numeroDeParadas`, `tipoEmbarcacion` y `lugarHistorico`.                                                 |
| 2. Uso de `super(...)` y sobrescritura de `toString()`.  | Los tres constructores invocan al constructor común; los tres `toString()` usan `@Override` y reutilizan `super.toString()`.                                |
| 3. Organización en paquetes según responsabilidades.     | Modelos en `model`, generación de datos en `data`, presentación en `ui` y utilidades en `utils`; se conservan `service` y `exceptions` del módulo anterior. |
| 4. Al menos dos instancias por subclase y visualización. | `crearServicios()` genera seis objetos; `Main` recorre `List<ServicioTuristico>` e imprime cada servicio.                                                   |
| 5. Documentación y preparación del repositorio.          | README actualizado con estructura, UML, validaciones, catálogo e instrucciones; `.gitignore` excluye configuración local y compilados.                      |

Esta relación describe la evidencia disponible en el proyecto; no constituye una evaluación docente ni acredita publicación o envío a AVA.

---

**Repositorio GitHub:** https://github.com/luisjulios/LlanquihueTour.git

**Actividad:** Formativa individual — Semana 6: «Creando jerarquías de clases con herencia simple»

**Asignatura:** Desarrollo Orientado a Objetos I — Duoc UC

© Duoc UC | Escuela de Informática y Telecomunicaciones | Formativa Semana 6
