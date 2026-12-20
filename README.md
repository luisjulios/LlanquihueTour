![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 LlanquihueTour — Semana 9: Evaluación Final Transversal

## 1. Descripción del proyecto

LlanquihueTour es un prototipo académico de gestión de recursos turísticos desarrollado en Java 21 y Java Swing
para la Evaluación Final Transversal de Desarrollo Orientado a Objetos I, Duoc UC. El caso de estudio plantea la
digitalización progresiva de una agencia de turismo de la Región de Los Lagos, cuya información y reservas se
gestionaban mediante procesos manuales.

La aplicación permite registrar y consultar guías, vehículos, colaboradores externos, clientes y reservas de
servicios turísticos. Conserva la gestión de empleados y el catálogo de servicios mediante consola.

Las entidades registradas en la interfaz gráfica se mantienen en memoria durante la sesión. La GUI comienza sin
registros y utiliza un catálogo ficticio creado por código. La consola carga empleados desde un archivo TXT externo.
El prototipo no incluye persistencia de registros, autenticación, pagos, gestión de itinerarios ni control de
disponibilidad o cupos de reservas.

## 2. Objetivo académico

La EFT integra los fundamentos de programación orientada a objetos mediante ejemplos del dominio turístico:

- **Encapsulamiento y validación:** los modelos mantienen atributos privados; constructores y setters aplican
  reglas como `Persona.validarEmail()` y `Reserva.validarFechaReserva()`.
- **Herencia:** `Empleado` extiende `Persona`, `GuiaTuristico` extiende `Empleado`, y `Cliente` y
  `ColaboradorExterno` extienden `Persona`.
- **Abstracción:** `ServicioTuristico` define `getTipo()` y `obtenerInformacion()` como operaciones abstractas.
  `FormularioEntidad` establece la estructura común de los formularios.
- **Composición de objetos:** `Persona` contiene una `Direccion`; `Reserva` relaciona un `Cliente` con un
  `ServicioTuristico`. Estas referencias pueden compartirse; no implican propiedad exclusiva.
- **Interfaces y polimorfismo:** `Registrable.mostrarResumen()` permite consultar entidades heterogéneas.
  `GestorEntidades.obtenerResumenes()` invoca ese método mediante referencias al contrato común.
- **Sobrescritura:** las entidades implementan `mostrarResumen()` con `@Override`; las especializaciones del
  catálogo sobrescriben `getTipo()` y `obtenerInformacion()`.
- **Colecciones genéricas:** `GestorEntidades` mantiene `List<Registrable>` mediante `ArrayList` y entrega una copia
  no modificable con `obtenerEntidades()`. `instanceof` con pattern matching permite consultar tipos específicos.
- **Excepciones:** `CampoVacioException` expresa entradas obligatorias ausentes; `FinEntradaException` permite
  finalizar la consola ante EOF. Los formularios informan errores sin descartar los datos introducidos.
- **Archivos externos:** `LectorEmpleados.leerEmpleados()` lee el TXT, convierte las filas en `Empleado` y
  `Direccion`, y omite registros inválidos con una advertencia.
- **Separación de responsabilidades:** modelos validan, gestores mantienen datos, servicios realizan consultas y
  vistas/componentes presentan información. `toString()` representa el estado de forma compacta;
  `mostrarResumen()` proporciona texto descriptivo para el usuario.

### Template Method y componentes visuales

`FormularioEntidad.construir()` es un método final que configura el panel y encabezado, incorpora
`crearContenido()` y prepara las acciones. Los cinco formularios concretos implementan `crearContenido()`,
`registrar()` y `limpiarFormulario()`; reutilizan `crearSeccion()` y el gestor compartido. La construcción se
invoca desde cada subclase cuando sus atributos ya están inicializados, sin llamadas sobrescribibles desde el
constructor abstracto.

`FormularioDireccion` permanece como componente independiente. Los paneles componen las vistas; componentes como
`CampoFormulario`, `BotonRedondeado`, `TablaEntidades` y `DialogoDetalleEntidad` concentran tareas visuales
reutilizables. `TemaVisual` centraliza colores, tipografías y espaciados. La GUI se inicia en el EDT de Swing.

## 3. Funcionalidades implementadas

- **Registro gráfico:** formularios para guías turísticos (datos personales, dirección y antecedentes profesionales),
  vehículos (identificación, capacidad y disponibilidad), colaboradores externos (datos personales, dirección,
  especialidad, empresa, tarifa y disponibilidad) y clientes (datos personales y dirección). Incluyen validación, mensajes de resultado y limpieza de campos.
- **Reservas:** selección de un cliente registrado y un servicio del catálogo, fecha actual o futura y cantidad
  entera positiva de participantes. El selector de clientes se actualiza al entrar al formulario y conserva la
  selección disponible. El precio por participante y el total se actualizan al cambiar servicio o cantidad.
  `Reserva.calcularTotal()` multiplica el precio vigente del servicio por los participantes usando `long`.
- **Panel de inicio:** cinco indicadores: clientes registrados, reservas registradas, guías activos, capacidad de
  transporte disponible y colaboradores disponibles. Se actualizan al volver a Inicio, junto con el contador total.
- **Tabla de entidades:** cuatro columnas —Tipo de entidad, Identificación, Información principal y Estado—,
  no editables y con los registros más recientes primero. El doble clic abre un diálogo personalizado con el
  resultado de `mostrarResumen()`. Puede cerrarse con Cerrar, Escape o el control nativo de la ventana.
- **Navegación gráfica:** acceso a Inicio y Registrar entidad, con selección del tipo de formulario.
- **Empleados:** resumen, listado completo, búsqueda parcial por nombre o ciudad y filtrado por estado activo/inactivo.
- **Servicios turísticos:** listado, búsqueda parcial por nombre y filtrado por categoría.
- **Entrada:** validación de textos y opciones, con reintentos ante valores inválidos; retorno y salida mediante `0`.
- **Presentación:** fichas obtenidas polimórficamente mediante `InformacionServicio` y mostradas por
  `PresentadorServicioTuristico`, con bordes, etiquetas alineadas y colores ANSI, según el soporte del terminal. El
  precio y la duración usan formato chileno, con coma y dos decimales para las horas, independientemente de la
  configuración regional de la JVM.
- **Demostración y ayuda:** `--catalogo` muestra los seis servicios y finaliza; `--help` presenta las instrucciones de
  uso. Ninguno requiere el TXT ni solicita entrada.
- **Finalización:** validación de argumentos, manejo controlado del fin de entrada (EOF) y códigos de salida que
  distinguen finalización normal, errores de lectura y argumentos inválidos.

Las búsquedas ignoran mayúsculas y espacios exteriores. Si no hay coincidencias, la aplicación lo informa en consola.

**Archivo de empleados:** `resources/empleados.txt`, en UTF-8, con encabezado y nueve columnas separadas por punto y coma: nombre completo, email,
teléfono, calle, número, ciudad, región, fecha de ingreso y estado activo. Contiene 12 empleados: ocho activos y cuatro
inactivos. Las fechas usan `AAAA-MM-DD` y el estado se expresa como `true` o `false`.

La aplicación valida los datos y maneja las excepciones de carga: omite los registros inválidos y registra el problema.
Si no puede leer el TXT, informa el error y no inicia los menús.

**Catálogo:** dos servicios por categoría: Sabores de Puerto Varas y Dulces de Frutillar; Lago Todos los Santos y
Navegación Llanquihue; Historia de Frutillar y Patrimonio de Puerto Varas. Cada servicio incluye nombre, duración,
precio y los datos específicos de su categoría, validados al crear o modificar sus atributos.

La siguiente imagen se conserva como captura de referencia de una versión anterior, previa a los menús; no representa
necesariamente la presentación actual.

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

### Interfaz gráfica

Las siguientes capturas corresponden a la versión final de LlanquihueTour para la Evaluación Final Transversal (EFT).

#### Panel de inicio

<p align="center">
  <img src="docs/images/dashboard.png" alt="Panel de inicio con cinco indicadores, acceso al registro y tabla de siete entidades registradas." width="850">
</p>

El dashboard reúne los indicadores dinámicos y la tabla de entidades de la sesión.

#### Registro de clientes

<p align="center">
  <img src="docs/images/formulario-cliente.png" alt="Formulario de cliente con nombre, correo y teléfono, seguido de los campos calle, número, ciudad y región." width="850">
</p>

Los campos del cliente se organizan en información personal y dirección.

#### Registro de reservas

<p align="center">
  <img src="docs/images/formulario-reserva.png" alt="Formulario de reserva con cliente y servicio seleccionados, fecha, tres participantes y un total calculado de 90.000 pesos chilenos." width="850">
</p>

La reserva muestra la selección de cliente y servicio, los participantes y el resumen económico.

#### Detalle de entidades

<p align="center">
  <img src="docs/images/detalle-entidad.png.png" alt="Diálogo personalizado de detalle de una reserva sobre el dashboard, con cliente, servicio, fecha, participantes, total y botón Cerrar." width="850">
</p>

El doble clic en una fila permite consultar el resumen de la entidad en un diálogo personalizado.

## 4. Estructura de paquetes

```text
LlanquihueTour/
├── docs/
│   └── images/
│       ├── catalogo-servicios.png
│       ├── dashboard.png
│       ├── formulario-cliente.png
│       ├── formulario-reserva.png
│       └── detalle-entidad.png.png
├── resources/empleados.txt
├── src/cl/duoc/llanquihuetour/
│   ├── data/
│   │   ├── GestorEntidades.java
│   │   ├── GestorServicios.java
│   │   └── LectorEmpleados.java
│   ├── exceptions/
│   ├── model/
│   │   ├── Persona.java
│   │   ├── Direccion.java
│   │   ├── Cliente.java
│   │   ├── Reserva.java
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
│   │       │   ├── FormularioEntidad.java
│   │       │   ├── FormularioCliente.java
│   │       │   ├── FormularioReserva.java
│   │       │   ├── FormularioGuiaTuristico.java
│   │       │   ├── FormularioVehiculo.java
│   │       │   ├── FormularioColaboradorExterno.java
│   │       │   └── FormularioDireccion.java
│   │       ├── componentes/
│   │       │   ├── TablaEntidades.java
│   │       │   ├── DialogoDetalleEntidad.java
│   │       │   └── (otros componentes compartidos)
│   │       ├── navegacion/
│   │       └── tema/
│   │           ├── TemaVisual.java
│   │           └── ConfiguracionVisual.java
│   └── utils/
│       ├── ColorConsola.java
│       └── Validador.java
├── pom.xml
└── README.md
```

El árbol muestra los archivos principales. `model` contiene las entidades y contratos; `data` gestiona registros y carga
datos; `service` realiza las consultas de consola; `ui` organiza los modos de presentación; `utils` centraliza
validaciones y colores; `exceptions` define las excepciones propias. Dentro de `ui/gui` se separan vistas, formularios,
componentes compartidos, navegación y tema visual. `Main` selecciona el modo de ejecución.

### Clases principales

| Clase o grupo | Responsabilidad |
|---|---|
| `Cliente` y `Reserva` | Datos del cliente y asociación de cliente, servicio, fecha y participantes; cálculo del importe |
| `Registrable` y `GestorEntidades` | Contrato de resumen, colección heterogénea, consultas por tipo e indicadores |
| `GestorServicios` | Construcción del catálogo de demostración utilizado por consola y reservas |
| `ServicioTuristico` y subclases | Datos y validaciones comunes; especializaciones gastronómica, lacustre y cultural |
| `FormularioEntidad` | Template Method de construcción y acciones comunes |
| `FormularioDireccion` | Captura y validación reutilizable de la dirección |
| `FormularioCliente` y `FormularioReserva` | Captura, validación, registro y limpieza de los nuevos tipos |
| `PanelInicio` y `PanelRegistro` | Composición del dashboard y navegación entre formularios |
| `TablaEntidades` | Filas, selección, estilos y apertura del detalle; recibe entidades sin conocer al gestor |
| `DialogoDetalleEntidad` | Presentación modal del resumen con título e icono por tipo |
| `TemaVisual` | Constantes del sistema de diseño |

`TipoServicio` identifica las categorías del catálogo; `TipoEntidad` selecciona los formularios y `Vista` las
vistas principales. Los records `InformacionServicio` y `AtributoServicio` transportan la información del catálogo
al presentador de consola.

## 5. Diagramas UML

### Modelo de dominio

Se muestran atributos y operaciones relevantes; se omiten constructores y métodos de acceso para facilitar la lectura.
Las asociaciones con dirección, cliente y servicio no expresan propiedad exclusiva: el código almacena referencias
compartibles. La multiplicidad 1 indica una referencia validada como no nula.

```mermaid
classDiagram
    class Persona {
        -String nombreCompleto
        -String email
        -String telefono
        +mostrarResumen() String
        +toString() String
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
    class Cliente {
        +mostrarResumen() String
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
    class Reserva {
        -LocalDate fechaReserva
        -int cantidadParticipantes
        +calcularTotal() long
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
        +obtenerClientes() List~Cliente~
        +obtenerReservas() List~Reserva~
        +obtenerResumenes() List~String~
    }
    class ServicioTuristico {
        <<abstract>>
        -String nombre
        -double duracionHoras
        -int precio
        +getTipo() TipoServicio
        +obtenerInformacion() InformacionServicio
    }
    class RutaGastronomica {
        -int numeroDeParadas
    }
    class PaseoLacustre {
        -String tipoEmbarcacion
    }
    class ExcursionCultural {
        -String lugarHistorico
    }
    Persona <|-- Empleado
    Persona <|-- Cliente
    Persona <|-- ColaboradorExterno
    Empleado <|-- GuiaTuristico
    Persona --> "1" Direccion : direccion
    Registrable <|.. Cliente
    Registrable <|.. Reserva
    Registrable <|.. GuiaTuristico
    Registrable <|.. ColaboradorExterno
    Registrable <|.. Vehiculo
    GestorEntidades --> "0..*" Registrable : entidades
    Reserva --> "1" Cliente : cliente
    Reserva --> "1" ServicioTuristico : servicio
    ServicioTuristico <|-- RutaGastronomica
    ServicioTuristico <|-- PaseoLacustre
    ServicioTuristico <|-- ExcursionCultural
```

`getTipo()` devuelve el enum `TipoServicio`; `obtenerInformacion()` devuelve un record con los datos comunes y una
lista no modificable de `AtributoServicio`. `PresentadorServicioTuristico` usa esos datos para generar las fichas
de consola.

### Arquitectura gráfica y Template Method

Las flechas discontinuas indican uso o creación; las continuas, referencias almacenadas. La composición de
`PanelInicio` con su tabla representa el componente creado y mantenido internamente por esa vista.
`construir()` es final; las tres operaciones específicas son abstractas.

```mermaid
classDiagram
    class FormularioEntidad {
        <<abstract>>
        #GestorEntidades gestorEntidades
        #construir(String titulo, String descripcion, Tipo icono, String textoBoton) void
        #crearContenido() JComponent
        #registrar() void
        #limpiarFormulario() void
    }
    VentanaPrincipal --> GestorEntidades : comparte
    VentanaPrincipal --> PanelInicio
    VentanaPrincipal ..> PanelRegistro : crea
    PanelInicio --> GestorEntidades : consulta
    PanelInicio *-- TablaEntidades
    TablaEntidades ..> DialogoDetalleEntidad : abre
    DialogoDetalleEntidad ..> Registrable : mostrarResumen
    PanelRegistro --> GestorEntidades
    PanelRegistro ..> FormularioEntidad : crea formularios concretos
    FormularioEntidad --> GestorEntidades
    FormularioEntidad <|-- FormularioGuiaTuristico
    FormularioEntidad <|-- FormularioVehiculo
    FormularioEntidad <|-- FormularioColaboradorExterno
    FormularioEntidad <|-- FormularioCliente
    FormularioEntidad <|-- FormularioReserva
    FormularioCliente --> FormularioDireccion
    FormularioGuiaTuristico --> FormularioDireccion
    FormularioColaboradorExterno --> FormularioDireccion
```

El parámetro `Tipo` de `construir()` corresponde a `IconoVectorial.Tipo`.
`Main` crea el catálogo mediante `GestorServicios` y lo entrega a `VentanaPrincipal`; esta lo comparte con
`PanelRegistro` y `FormularioReserva`. Los componentes gráficos reutilizan las constantes de `TemaVisual`.

## 6. Requisitos y pasos de ejecución

Se requiere **JDK 21** y un entorno de escritorio para ejecutar la interfaz gráfica Swing. La aplicación utiliza
únicamente la biblioteca estándar de Java. Puede compilarse directamente con `javac` o mediante Maven con el `pom.xml`
incluido.

Clona el [repositorio GitHub](https://github.com/luisjulios/LlanquihueTour.git):

```sh
git clone https://github.com/luisjulios/LlanquihueTour.git
cd LlanquihueTour
```

1. Abre la carpeta del proyecto en IntelliJ IDEA e importa su `pom.xml` como proyecto Maven.
2. En **Project Structure**, selecciona JDK 21, nivel de lenguaje 21 y `src` como **Sources Root**. Utiliza el SDK del
   proyecto en el módulo y bytecode objetivo 21.
3. Compila con **Build → Build Project**.
4. Ejecuta `cl.duoc.llanquihuetour.ui.Main` desde `src/cl/duoc/llanquihuetour/ui/Main.java`.
5. En **Run → Edit Configurations**, selecciona la configuración de `Main` y establece la raíz del proyecto como
   **Working directory**. En **Program arguments**, deja el campo vacío o escribe `--gui` para la interfaz gráfica; usa `--consola` para
   la consola o utiliza `--catalogo` o `--help`. Introduce un solo argumento por ejecución.
6. Ejecuta la configuración. En la interfaz gráfica, utiliza Inicio y Registrar entidad; en consola, selecciona las
   opciones numéricas y utiliza `0` para volver o salir.

| Argumentos     | Modo                                                                               |
|----------------|------------------------------------------------------------------------------------|
| `--gui`        | Abre la interfaz gráfica de registro y el panel de inicio.                         |
| Sin argumentos | Abre la interfaz gráfica de forma predeterminada. |
| `--consola` | Menús interactivos de empleados y servicios turísticos. |
| `--catalogo`   | Muestra los seis servicios mediante el recorrido polimórfico de `Main` y finaliza. |
| `--help`       | Muestra las instrucciones de uso y finaliza.                                       |

Únicamente el modo interactivo de consola requiere `resources/empleados.txt` y debe ejecutarse desde la raíz del
proyecto: el archivo se lee del sistema de archivos, no del classpath. Los argumentos desconocidos o las combinaciones
de varios argumentos muestran un error y la ayuda.

### Ejecución desde terminal

Con JDK 21 disponible en `PATH`, ejecuta desde la raíz del proyecto estos comandos en una terminal compatible con `sh`
(por ejemplo, bash o zsh en Linux/macOS):

```sh
mkdir -p out/terminal
find src -name '*.java' -print > out/terminal/fuentes.txt
javac --release 21 -Xlint:all -Werror -encoding UTF-8 -d out/terminal @out/terminal/fuentes.txt
```

El directorio `out/` está excluido de Git. Una vez compilado, elige uno de los modos:

```sh
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --gui
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --consola
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --catalogo
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --help
```

### Ejecución con Maven

Con Maven instalado y configurado para usar JDK 21 (`mvn -version`), ejecuta desde la raíz del proyecto:

```sh
mvn package
java -jar target/llanquihuetour-1.0.0.jar
```

La ejecución sin argumentos abre la GUI. Los modos explícitos son:

```sh
java -jar target/llanquihuetour-1.0.0.jar --gui
java -jar target/llanquihuetour-1.0.0.jar --consola
java -jar target/llanquihuetour-1.0.0.jar --catalogo
java -jar target/llanquihuetour-1.0.0.jar --help
```

El TXT de empleados permanece como
archivo externo: para usar los menús de consola, ejecuta el JAR desde la raíz del proyecto, donde está
`resources/empleados.txt`.

### Códigos de salida

| Código | Significado                                                    |
|--------|----------------------------------------------------------------|
| 0      | Finalización exitosa, incluido EOF normal.                     |
| 1      | Error de ejecución relacionado con lectura de datos o consola. |
| 2      | Argumentos inválidos.                                          |

## 7. Navegación por los menús

En la interfaz gráfica, selecciona **Registrar entidad**, elige Guía turístico, Vehículo, Colaborador externo, Cliente o Reserva y
completa el formulario. Tras registrar, vuelve a **Inicio** para consultar los indicadores y la tabla actualizados. Haz doble clic en una fila para abrir su detalle.
Para crear una reserva, registra primero un cliente y selecciona un servicio del catálogo.
Cerrar la ventana finaliza la sesión y descarta los registros en memoria.

En consola se mantienen las siguientes opciones:

- **Principal:** `1` empleados, `2` servicios turísticos, `0` salir.
- **Empleados:** `1` resumen, `2` listado, `3` nombre, `4` estado, `5` ciudad, `0` volver.
- **Estado:** `1` activos, `2` inactivos, `0` cancelar y volver a empleados.
- **Servicios turísticos:** `1` listado, `2` nombre, `3` categoría, `0` volver.
- **Categoría:** `1` rutas gastronómicas, `2` paseos lacustres, `3` excursiones culturales, `0` cancelar y volver a
  servicios.

Utiliza `0` para salir desde el menú principal. Cuando termina el flujo de entrada (EOF), la aplicación también finaliza
de forma controlada, incluso desde un submenú o durante una solicitud de texto.

## 8. Consideraciones académicas

El proyecto evolucionó desde la lectura de empleados y la consulta polimórfica de servicios en consola hasta una
interfaz gráfica modular. En la EFT incorporé clientes y reservas reutilizando la jerarquía de personas, el catálogo,
las validaciones y la colección de entidades registrables.

Apliqué Template Method para compartir la estructura de los cinco formularios y mantuve separadas la composición
del dashboard, la tabla y el diálogo de detalle. Esta evolución integra encapsulamiento, composición de objetos,
herencia, abstracción, interfaces, colecciones y manejo de eventos Swing, conservando las funcionalidades anteriores.

El alcance sigue siendo académico: registrar y consultar información durante la sesión, con reglas de dominio
explícitas y componentes reutilizables como base para futuras extensiones.

## 9. Autor

- **Nombre:** Luis Antonio Julio Saurith.
- **Sección:** PRY2202-004A.
- **Carrera:** Analista Programador Computacional.
- **Sede:** Online.

**Asignatura:** Desarrollo Orientado a Objetos I — Evaluación Final Transversal (EFT), Semana 9.
