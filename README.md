![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTour — Semana 8: Evaluación sumativa de Programación Orientada a Objetos

## 1. Descripción del proyecto

LlanquihueTour es una aplicación en Java 21 para el registro de entidades turísticas y la consulta de empleados y servicios turísticos. Incorpora una interfaz gráfica con Swing para registrar guías turísticos, vehículos y colaboradores externos, además de conservar los menús de consola y la demostración del catálogo de las semanas anteriores de Desarrollo Orientado a Objetos I de Duoc UC.

Los datos se mantienen en memoria. La consola carga empleados desde un CSV y crea un catálogo ficticio de demostración. La interfaz gráfica comienza sin entidades registradas y conserva los registros únicamente durante la sesión, sin guardarlos en archivos ni en una base de datos.

## 2. Objetivo académico

La evaluación sumativa de la Semana 8 integra los conceptos de Programación Orientada a Objetos en una aplicación con registro, validación y consulta de entidades mediante una interfaz gráfica.

- **Encapsulamiento:** los atributos privados se consultan mediante métodos de acceso y se modifican aplicando validaciones. El gestor entrega una copia no modificable de su colección.
- **Herencia:** `Empleado` extiende `Persona`, `GuiaTuristico` extiende `Empleado` y `ColaboradorExterno` extiende `Persona`. Los servicios turísticos mantienen sus tres especializaciones.
- **Abstracción:** `ServicioTuristico` reúne los datos comunes y declara los métodos abstractos `getTipo()` y `obtenerInformacion()`.
- **Interfaces:** `Registrable` define `mostrarResumen()` para guías, vehículos y colaboradores externos, aunque pertenezcan a distintas jerarquías.
- **Polimorfismo:** `GestorEntidades` obtiene los resúmenes mediante referencias `Registrable`; el catálogo invoca `obtenerInformacion()` mediante referencias `ServicioTuristico`.
- **ArrayList:** el gestor almacena las entidades en una colección dinámica `List<Registrable>` implementada con `ArrayList`.
- **instanceof:** el gestor identifica cada tipo de entidad y consulta su estado para contar guías activos y colaboradores disponibles, y sumar la capacidad de los vehículos disponibles.

## 3. Funcionalidades implementadas

- **Registro gráfico:** formularios para guías turísticos (datos personales, dirección y antecedentes profesionales), vehículos (identificación, capacidad y disponibilidad) y colaboradores externos (datos personales, dirección, especialidad, empresa, tarifa y disponibilidad). Incluyen validación, mensajes de resultado y limpieza de campos.
- **Panel de inicio:** cantidad de guías activos, capacidad total de pasajeros de los vehículos disponibles, cantidad de colaboradores disponibles, total de entidades y sus resúmenes. El contenido se actualiza al volver a Inicio.
- **Navegación gráfica:** acceso a Inicio y Registrar entidad, con selección del tipo de formulario.
- **Empleados:** resumen, listado completo, búsqueda parcial por nombre o ciudad y filtrado por estado activo/inactivo.
- **Servicios turísticos:** listado, búsqueda parcial por nombre y filtrado por categoría.
- **Entrada:** validación de textos y opciones, con reintentos ante valores inválidos; retorno y salida mediante `0`.
- **Presentación:** fichas obtenidas polimórficamente mediante `InformacionServicio` y mostradas por `PresentadorServicioTuristico`, con bordes, etiquetas alineadas y colores ANSI, según el soporte del terminal. El precio y la duración usan formato chileno, con coma y dos decimales para las horas, independientemente de la configuración regional de la JVM.
- **Demostración y ayuda:** `--catalogo` muestra los seis servicios y finaliza; `--help` presenta las instrucciones de uso. Ninguno requiere el CSV ni solicita entrada.
- **Finalización:** validación de argumentos, manejo controlado del fin de entrada (EOF) y códigos de salida que distinguen finalización normal, errores de lectura y argumentos inválidos.

Las búsquedas ignoran mayúsculas y espacios exteriores. Si no hay coincidencias, la aplicación lo informa en consola.

**Archivo de empleados:** `resources/empleados.csv`, en UTF-8, con encabezado y nueve columnas: nombre completo, email, teléfono, calle, número, ciudad, región, fecha de ingreso y estado activo. Contiene 12 empleados: ocho activos y cuatro inactivos. Las fechas usan `AAAA-MM-DD` y el estado se expresa como `true` o `false`.

La aplicación valida los datos y maneja las excepciones de carga: omite los registros inválidos y registra el problema. Si no puede leer el CSV, informa el error y no inicia los menús.

**Catálogo:** dos servicios por categoría: Sabores de Puerto Varas y Dulces de Frutillar; Lago Todos los Santos y Navegación Llanquihue; Historia de Frutillar y Patrimonio de Puerto Varas. Cada servicio incluye nombre, duración, precio y los datos específicos de su categoría, validados al crear o modificar sus atributos.

La siguiente imagen se conserva como captura de referencia de una versión anterior, previa a los menús; no representa necesariamente la presentación actual.

![Seis servicios turísticos con nombres, duraciones, precios, atributos específicos y colores ANSI.](docs/images/catalogo-servicios.png)

Ejemplo textual de una ficha, sin secuencias ANSI:

```text
══════ RUTA GASTRONÓMICA ══════
Nombre               : Sabores de Puerto Varas
Duración             : 2,50 horas
Precio               : $25.000
Paradas              : 3
════════════════════════════════
```

## 4. Estructura de paquetes

```text
LlanquihueTour/
├── docs/images/catalogo-servicios.png
├── resources/empleados.csv
├── src/cl/duoc/llanquihuetour/
│   ├── data/
│   │   ├── GestorEntidades.java
│   │   ├── GestorServicios.java
│   │   └── LectorEmpleados.java
│   ├── exceptions/
│   ├── model/
│   │   ├── Persona.java
│   │   ├── Direccion.java
│   │   ├── Empleado.java
│   │   ├── GuiaTuristico.java
│   │   ├── ColaboradorExterno.java
│   │   ├── Vehiculo.java
│   │   ├── Registrable.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   ├── ExcursionCultural.java
│   │   ├── TipoServicio.java
│   │   ├── InformacionServicio.java
│   │   └── AtributoServicio.java
│   ├── service/
│   │   ├── ServicioCatalogoTuristico.java
│   │   └── ServicioEmpleados.java
│   ├── ui/
│   │   ├── Main.java
│   │   ├── MenuPrincipal.java
│   │   ├── MenuEmpleados.java
│   │   ├── MenuServicios.java
│   │   ├── PresentadorServicioTuristico.java
│   │   └── gui/
│   │       ├── VentanaPrincipal.java
│   │       ├── vistas/
│   │       │   ├── PanelInicio.java
│   │       │   └── PanelRegistro.java
│   │       ├── formularios/
│   │       │   ├── FormularioGuiaTuristico.java
│   │       │   ├── FormularioVehiculo.java
│   │       │   ├── FormularioColaboradorExterno.java
│   │       │   └── FormularioDireccion.java
│   │       ├── componentes/
│   │       ├── navegacion/
│   │       └── tema/
│   └── utils/
│       ├── ColorConsola.java
│       └── Validador.java
├── pom.xml
└── README.md
```

El árbol muestra los archivos principales. `model` contiene las entidades y contratos; `data` gestiona registros y carga datos; `service` realiza las consultas de consola; `ui` organiza los modos de presentación; `utils` centraliza validaciones y colores; `exceptions` define las excepciones propias. Dentro de `ui/gui` se separan vistas, formularios, componentes compartidos, navegación y tema visual. `Main` selecciona el modo de ejecución.

## 5. Diagramas UML

### Jerarquía de clases y modelos

Los diagramas resumen las relaciones del dominio y sus operaciones principales; omiten constructores y métodos de acceso. Las entidades registrables comparten un contrato para generar resúmenes y se almacenan juntas en `GestorEntidades`.

```mermaid
classDiagram
    class Persona {
        -String nombreCompleto
        -String email
        -String telefono
    }
    class Direccion {
        -String calle
        -String numero
        -String ciudad
        -String region
    }
    class Empleado {
        -LocalDate fechaIngreso
        -boolean activo
    }
    class GuiaTuristico {
        -String especialidad
        -List~String~ idiomas
        -int aniosExperiencia
        +mostrarResumen() String
    }
    class ColaboradorExterno {
        -String especialidad
        -String empresa
        -int tarifaPorServicio
        -boolean disponible
        +mostrarResumen() String
    }
    class Vehiculo {
        -String patente
        -String marca
        -String modelo
        -int capacidadPasajeros
        -boolean disponible
        +mostrarResumen() String
    }
    class Registrable {
        <<interface>>
        +mostrarResumen() String
    }
    class GestorEntidades {
        -List~Registrable~ entidades
        +agregarEntidad(Registrable entidad) void
        +obtenerEntidades() List~Registrable~
        +obtenerResumenes() List~String~
        +contarGuiasActivos() int
        +calcularCapacidadTransporteDisponible() int
        +contarColaboradoresDisponibles() int
    }
    Persona <|-- Empleado
    Empleado <|-- GuiaTuristico
    Persona <|-- ColaboradorExterno
    Persona --> "1" Direccion : direccion
    Registrable <|.. GuiaTuristico
    Registrable <|.. ColaboradorExterno
    Registrable <|.. Vehiculo
    GestorEntidades --> "0..*" Registrable : entidades
    GestorEntidades ..> GuiaTuristico : cuenta activos
    GestorEntidades ..> Vehiculo : suma capacidad disponible
    GestorEntidades ..> ColaboradorExterno : cuenta disponibles
```

El catálogo conserva una jerarquía independiente. `getTipo()` devuelve el enum `TipoServicio`; `obtenerInformacion()` devuelve un record con los datos comunes y una lista inmutable de `AtributoServicio`. El presentador utiliza esos datos para generar las fichas de consola.

```mermaid
classDiagram
    class ServicioTuristico {
        <<abstract>>
        -String nombre
        -double duracionHoras
        -int precio
        +getTipo() TipoServicio*
        +obtenerInformacion() InformacionServicio*
        +toString() String
    }
    class RutaGastronomica {
        -int numeroDeParadas
        +getTipo() TipoServicio
        +obtenerInformacion() InformacionServicio
    }
    class PaseoLacustre {
        -String tipoEmbarcacion
        +getTipo() TipoServicio
        +obtenerInformacion() InformacionServicio
    }
    class ExcursionCultural {
        -String lugarHistorico
        +getTipo() TipoServicio
        +obtenerInformacion() InformacionServicio
    }
    class TipoServicio {
        <<enumeration>>
        RUTA_GASTRONOMICA
        PASEO_LACUSTRE
        EXCURSION_CULTURAL
        +getEtiqueta() String
    }
    class InformacionServicio {
        <<record>>
        -TipoServicio tipo
        -String nombre
        -double duracionHoras
        -int precio
        -List~AtributoServicio~ atributosEspecificos
    }
    class AtributoServicio {
        <<record>>
        -String nombre
        -String valor
    }
    ServicioTuristico <|-- RutaGastronomica
    ServicioTuristico <|-- PaseoLacustre
    ServicioTuristico <|-- ExcursionCultural
    ServicioTuristico ..> TipoServicio : retorna
    ServicioTuristico ..> InformacionServicio : retorna
    InformacionServicio --> "1" TipoServicio : tipo
    InformacionServicio --> "0..*" AtributoServicio : atributosEspecificos
```

### Arquitectura y dependencias

Relaciones principales: las flechas continuas representan colaboradores almacenados y las discontinuas indican uso o creación. La ventana comparte un gestor entre el panel de inicio y los formularios de registro. Se omiten los componentes gráficos auxiliares.

```mermaid
classDiagram
    Main ..> VentanaPrincipal : inicia con --gui
    VentanaPrincipal --> GestorEntidades
    VentanaPrincipal --> PanelInicio
    VentanaPrincipal ..> PanelRegistro : crea
    PanelInicio --> GestorEntidades
    PanelRegistro --> GestorEntidades
    PanelRegistro ..> FormularioGuiaTuristico : crea
    PanelRegistro ..> FormularioVehiculo : crea
    PanelRegistro ..> FormularioColaboradorExterno : crea
    FormularioGuiaTuristico --> GestorEntidades
    FormularioVehiculo --> GestorEntidades
    FormularioColaboradorExterno --> GestorEntidades
    FormularioGuiaTuristico ..> GuiaTuristico : registra
    FormularioVehiculo ..> Vehiculo : registra
    FormularioColaboradorExterno ..> ColaboradorExterno : registra
    Main ..> LectorEmpleados : carga CSV
    Main ..> GestorServicios : crea catálogo
    Main ..> MenuPrincipal : inicia consola
    Main ..> MenuEmpleados : crea
    Main ..> MenuServicios : crea
    Main ..> ServicioEmpleados : crea
    Main ..> ServicioCatalogoTuristico : crea
    Main ..> PresentadorServicioTuristico : muestra catálogo
    MenuPrincipal --> MenuEmpleados
    MenuPrincipal --> MenuServicios
    MenuEmpleados --> ServicioEmpleados
    MenuServicios --> ServicioCatalogoTuristico
    MenuEmpleados --> "0..*" Empleado
    MenuServicios --> "0..*" ServicioTuristico
    LectorEmpleados ..> Empleado : crea
    GestorServicios ..> ServicioTuristico : devuelve lista
    ServicioEmpleados ..> Empleado : consulta
    ServicioCatalogoTuristico ..> ServicioTuristico : consulta
    ServicioCatalogoTuristico ..> TipoServicio : filtra categoría
    MenuServicios ..> PresentadorServicioTuristico
    PresentadorServicioTuristico ..> InformacionServicio : presenta
```

## 6. Requisitos y pasos de ejecución

Se requiere **JDK 21** y un entorno de escritorio para ejecutar la interfaz gráfica Swing. La aplicación utiliza únicamente la biblioteca estándar de Java. Puede compilarse directamente con `javac` o mediante Maven con el `pom.xml` incluido.

1. Clona el [repositorio GitHub](https://github.com/luisjulios/LlanquihueTour.git) y abre la carpeta en IntelliJ IDEA.
2. En **Project Structure**, selecciona JDK 21, nivel de lenguaje 21 y `src` como **Sources Root**. Utiliza el SDK del proyecto en el módulo y bytecode objetivo 21.
3. Compila con **Build → Build Project**.
4. Ejecuta `cl.duoc.llanquihuetour.ui.Main` desde `src/cl/duoc/llanquihuetour/ui/Main.java`.
5. En **Run → Edit Configurations**, selecciona la configuración de `Main` y establece la raíz del proyecto como **Working directory**. En **Program arguments**, escribe `--gui` para la interfaz gráfica, deja el campo vacío para la consola o utiliza `--catalogo` o `--help`. Introduce un solo argumento por ejecución.
6. Ejecuta la configuración. En la interfaz gráfica, utiliza Inicio y Registrar entidad; en consola, selecciona las opciones numéricas y utiliza `0` para volver o salir.

| Argumentos | Modo |
|---|---|
| `--gui` | Abre la interfaz gráfica de registro y el panel de inicio. |
| Sin argumentos | Menús interactivos de empleados y servicios turísticos. |
| `--catalogo` | Muestra los seis servicios mediante el recorrido polimórfico de `Main` y finaliza. |
| `--help` | Muestra las instrucciones de uso y finaliza. |

Únicamente el modo interactivo de consola requiere `resources/empleados.csv` y debe ejecutarse desde la raíz del proyecto: el archivo se lee del sistema de archivos, no del classpath. Los argumentos desconocidos o las combinaciones de varios argumentos muestran un error y la ayuda.

### Ejecución desde terminal

Con JDK 21 disponible en `PATH`, ejecuta desde la raíz del proyecto estos comandos en una terminal compatible con `sh` (por ejemplo, bash o zsh en Linux/macOS):

```sh
mkdir -p out/terminal
find src -name '*.java' -print > out/terminal/fuentes.txt
javac --release 21 -Xlint:all -Werror -encoding UTF-8 -d out/terminal @out/terminal/fuentes.txt
```

El directorio `out/` está excluido de Git. Una vez compilado, elige uno de los modos:

```sh
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --gui
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --catalogo
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --help
```

### Ejecución con Maven

Con Maven instalado y configurado para usar JDK 21 (`mvn -version`), ejecuta desde la raíz del proyecto:

```sh
mvn package
java -jar target/llanquihuetour-1.0.0.jar --gui
```

El JAR admite también `--catalogo`, `--help` o ningún argumento para la consola. El CSV de empleados permanece como archivo externo: para usar los menús de consola, ejecuta el JAR desde la raíz del proyecto, donde está `resources/empleados.csv`.

### Códigos de salida

| Código | Significado |
|---|---|
| 0 | Finalización exitosa, incluido EOF normal. |
| 1 | Error de ejecución relacionado con lectura de datos o consola. |
| 2 | Argumentos inválidos. |

## 7. Navegación por los menús

En la interfaz gráfica, selecciona **Registrar entidad**, elige Guía turístico, Vehículo o Colaborador externo y completa el formulario. Tras registrar, vuelve a **Inicio** para consultar los indicadores y resúmenes actualizados. Cerrar la ventana finaliza la sesión y descarta los registros en memoria.

En consola se mantienen las siguientes opciones:

- **Principal:** `1` empleados, `2` servicios turísticos, `0` salir.
- **Empleados:** `1` resumen, `2` listado, `3` nombre, `4` estado, `5` ciudad, `0` volver.
- **Estado:** `1` activos, `2` inactivos, `0` cancelar y volver a empleados.
- **Servicios turísticos:** `1` listado, `2` nombre, `3` categoría, `0` volver.
- **Categoría:** `1` rutas gastronómicas, `2` paseos lacustres, `3` excursiones culturales, `0` cancelar y volver a servicios.

Utiliza `0` para salir desde el menú principal. Cuando termina el flujo de entrada (EOF), la aplicación también finaliza de forma controlada, incluso desde un submenú o durante una solicitud de texto.

## 8. Consideraciones académicas

En la Semana 8 integré el registro gráfico con una colección común de entidades. La interfaz `Registrable` me permitió obtener resúmenes mediante polimorfismo, mientras que `instanceof` me permitió consultar los atributos específicos necesarios para calcular los indicadores del panel de inicio.

Mantuve las validaciones en el modelo y separé los formularios de la gestión de la colección. Con ello reforcé la aplicación de encapsulamiento, herencia, abstracción, interfaces y colecciones genéricas, junto con el manejo de eventos de Swing.

Como continuidad del trabajo anterior y del feedback recibido del profesor, conservé la separación entre los datos del catálogo y su presentación en consola. El alcance de esta entrega se centra en registrar y consultar entidades durante la sesión, manteniendo las funcionalidades de las semanas anteriores.

## 9. Autor

- **Nombre:** Luis Antonio Julio Saurith.
- **Sección:** PRY2202-004A.
- **Carrera:** Analista Programador Computacional.
- **Sede:** Online.

**Asignatura:** Desarrollo Orientado a Objetos I — Evaluación sumativa, Semana 8.
