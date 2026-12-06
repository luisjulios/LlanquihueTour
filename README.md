![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTour — Semana 7: Aplicando polimorfismo y colecciones genéricas

## 1. Descripción del proyecto

LlanquihueTour es una aplicación de consola en Java 21 para la gestión y consulta de empleados y un catálogo de servicios turísticos. Ofrece un modo interactivo con menús y un modo independiente de demostración del catálogo. Continúa el trabajo de las semanas anteriores de Desarrollo Orientado a Objetos I de Duoc UC.

Los datos se mantienen en memoria: los empleados se cargan desde un CSV y el catálogo se crea con datos ficticios de demostración.

## 2. Objetivo académico

La actividad formativa individual de la Semana 7 aplica polimorfismo mediante referencias de la superclase `ServicioTuristico`. Sus especializaciones sobrescriben `getTipo()` y `mostrarInformacion()` mediante `@Override`. Una colección genérica `List<ServicioTuristico>` reúne los servicios y se recorre mediante `for-each`, invocando polimórficamente `mostrarInformacion()`.

Cada servicio devuelve un record `InformacionServicio` con sus datos; `PresentadorServicioTuristico` se encarga de mostrarlos en consola. Esta separación mantiene el modelo independiente de la presentación y permite incorporar nuevas especializaciones sin cambiar el recorrido.

Se conservan la herencia, el encapsulamiento y las validaciones desarrolladas anteriormente, junto con el módulo de empleados de la Semana 5: carga de archivos, colecciones y consultas.

## 3. Funcionalidades implementadas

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
├── docs/
│   └── images/catalogo-servicios.png
├── resources/empleados.csv
├── src/cl/duoc/llanquihuetour/
│   ├── data/
│   │   ├── GestorServicios.java
│   │   └── LectorEmpleados.java
│   ├── exceptions/
│   │   ├── CampoVacioException.java
│   │   └── FinEntradaException.java
│   ├── model/
│   │   ├── Direccion.java
│   │   ├── Empleado.java
│   │   ├── ExcursionCultural.java
│   │   ├── InformacionServicio.java
│   │   ├── PaseoLacustre.java
│   │   ├── Persona.java
│   │   ├── RutaGastronomica.java
│   │   └── ServicioTuristico.java
│   ├── service/
│   │   ├── ServicioCatalogoTuristico.java
│   │   └── ServicioEmpleados.java
│   ├── ui/
│   │   ├── Consola.java
│   │   ├── LectorConsola.java
│   │   ├── Main.java
│   │   ├── MenuEmpleados.java
│   │   ├── MenuPrincipal.java
│   │   ├── MenuServicios.java
│   │   └── PresentadorServicioTuristico.java
│   └── utils/
│       ├── ColorConsola.java
│       └── Validador.java
├── .gitignore
└── README.md
```

Los 23 archivos Java se distribuyen por responsabilidad: `model` contiene las entidades, sus validaciones y el record de información; `data` carga empleados o crea el catálogo; `service` consulta las colecciones; `ui` coordina entrada, menús y presentación; `utils` centraliza validaciones y códigos de color; `exceptions` define el error de texto obligatorio y la señal de EOF. `Main` selecciona el modo de ejecución y construye las dependencias necesarias. Los compilados y las configuraciones locales están excluidos mediante `.gitignore`.

## 5. Diagramas UML

### Jerarquía de clases y modelos

`ServicioTuristico` declara los métodos abstractos `getTipo()` y `mostrarInformacion()`. Sus tres especializaciones devuelven datos comunes y específicos mediante `InformacionServicio`; `toString()` conserva una representación textual sin colores ni bordes. El record es inmutable, rechaza componentes de texto nulos y recibe los valores numéricos del modelo previamente validado.

```mermaid
classDiagram
    class ServicioTuristico {
        <<abstract>>
        -String nombre
        -double duracionHoras
        -int precio
        +getTipo() String*
        +mostrarInformacion() InformacionServicio*
        +toString() String
    }
    class RutaGastronomica {
        -int numeroDeParadas
        +getTipo() String
        +mostrarInformacion() InformacionServicio
        +toString() String
    }
    class PaseoLacustre {
        -String tipoEmbarcacion
        +getTipo() String
        +mostrarInformacion() InformacionServicio
        +toString() String
    }
    class ExcursionCultural {
        -String lugarHistorico
        +getTipo() String
        +mostrarInformacion() InformacionServicio
        +toString() String
    }
    class InformacionServicio {
        <<record>>
        -String tipo
        -String nombre
        -double duracionHoras
        -int precio
        -String atributoEspecifico
        -String valorEspecifico
    }
    class Persona {
        -String nombreCompleto
        -String email
        -String telefono
    }
    class Empleado {
        -LocalDate fechaIngreso
        -boolean activo
    }
    class Direccion {
        -String calle
        -String numero
        -String ciudad
        -String region
    }
    ServicioTuristico <|-- RutaGastronomica
    ServicioTuristico <|-- PaseoLacustre
    ServicioTuristico <|-- ExcursionCultural
    Persona <|-- Empleado
    Persona --> "1" Direccion : direccion
    ServicioTuristico ..> InformacionServicio : retorna
    RutaGastronomica ..> InformacionServicio : crea
    PaseoLacustre ..> InformacionServicio : crea
    ExcursionCultural ..> InformacionServicio : crea
```

### Arquitectura y dependencias

Relaciones principales: las flechas continuas representan colaboradores almacenados y las discontinuas indican uso o creación.

```mermaid
classDiagram
    Main ..> LectorEmpleados : carga empleados
    Main ..> GestorServicios : genera catálogo
    Main ..> MenuPrincipal : inicia
    Main ..> MenuEmpleados : crea
    Main ..> MenuServicios : crea
    Main ..> ServicioTuristico : recorre catálogo
    Main ..> PresentadorServicioTuristico : muestra fichas
    Main ..> FinEntradaException : captura EOF
    Main ..> Consola : mensajes y ayuda
    GestorServicios ..> ServicioTuristico : devuelve lista
    GestorServicios ..> RutaGastronomica : crea
    GestorServicios ..> PaseoLacustre : crea
    GestorServicios ..> ExcursionCultural : crea
    Main ..> LectorConsola : crea lector compartido
    Main ..> ServicioEmpleados : crea
    Main ..> ServicioCatalogoTuristico : crea
    MenuPrincipal --> MenuEmpleados
    MenuPrincipal --> MenuServicios
    MenuPrincipal --> LectorConsola
    MenuEmpleados --> LectorConsola
    MenuServicios --> LectorConsola
    MenuEmpleados --> ServicioEmpleados
    MenuServicios --> ServicioCatalogoTuristico
    MenuEmpleados --> "0..*" Empleado : empleados
    MenuServicios --> "0..*" ServicioTuristico : servicios
    LectorEmpleados ..> Empleado : crea
    LectorEmpleados ..> Direccion : crea
    LectorEmpleados ..> Validador
    ServicioEmpleados ..> Empleado : consulta
    ServicioCatalogoTuristico ..> ServicioTuristico : consulta
    ServicioCatalogoTuristico ..> Validador
    MenuPrincipal ..> Consola
    MenuServicios ..> PresentadorServicioTuristico : muestra fichas
    MenuServicios ..> ColorConsola : opciones de categorías
    ServicioTuristico ..> InformacionServicio : retorna
    PresentadorServicioTuristico ..> InformacionServicio : recibe datos
    PresentadorServicioTuristico ..> Consola : imprime
    PresentadorServicioTuristico ..> ColorConsola : aplica colores
    MenuEmpleados ..> Consola
    MenuServicios ..> Consola
    LectorConsola ..> Validador
    LectorConsola ..> Consola
    LectorConsola ..> FinEntradaException : señala EOF
    Consola ..> ColorConsola
```

## 6. Requisitos y pasos de ejecución

Se requiere **JDK 21**. El proyecto utiliza únicamente la biblioteca estándar, sin Maven, Gradle ni dependencias externas.

1. Clona el [repositorio GitHub](https://github.com/luisjulios/LlanquihueTour.git) y abre la carpeta en IntelliJ IDEA.
2. En **Project Structure**, selecciona JDK 21, nivel de lenguaje 21 y `src` como **Sources Root**. Utiliza el SDK del proyecto en el módulo y bytecode objetivo 21.
3. Compila con **Build → Build Project**.
4. Ejecuta `cl.duoc.llanquihuetour.ui.Main` desde `src/cl/duoc/llanquihuetour/ui/Main.java`.
5. En **Run → Edit Configurations**, selecciona la configuración de `Main` y establece la raíz del proyecto como **Working directory**. En **Program arguments**, deja el campo vacío para el modo interactivo o escribe únicamente `--catalogo` o `--help`.
6. Ejecuta la configuración. En modo interactivo, selecciona las opciones en consola y utiliza `0` para volver o salir.

| Argumentos | Modo |
|---|---|
| Sin argumentos | Menús interactivos de empleados y servicios turísticos. |
| `--catalogo` | Muestra los seis servicios mediante el recorrido polimórfico de `Main` y finaliza. |
| `--help` | Muestra las instrucciones de uso y finaliza. |

Únicamente el modo interactivo requiere `resources/empleados.csv` y debe ejecutarse desde la raíz del proyecto: el archivo se lee del sistema de archivos, no del classpath. Los argumentos desconocidos o las combinaciones de varios argumentos muestran un error y la ayuda.

### Ejecución desde terminal

Con JDK 21 disponible en `PATH`, ejecuta desde la raíz del proyecto estos comandos en una terminal compatible con `sh` (por ejemplo, bash o zsh en Linux/macOS):

```sh
mkdir -p out/terminal
find src -name '*.java' -print > out/terminal/fuentes.txt
javac --release 21 -encoding UTF-8 -d out/terminal @out/terminal/fuentes.txt
```

El directorio `out/` está excluido de Git. Una vez compilado, elige uno de los modos:

```sh
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --catalogo
java -cp out/terminal cl.duoc.llanquihuetour.ui.Main --help
```

### Códigos de salida

| Código | Significado |
|---|---|
| 0 | Finalización exitosa, incluido EOF normal. |
| 1 | Error de ejecución relacionado con lectura de datos o consola. |
| 2 | Argumentos inválidos. |

## 7. Navegación por los menús

- **Principal:** `1` empleados, `2` servicios turísticos, `0` salir.
- **Empleados:** `1` resumen, `2` listado, `3` nombre, `4` estado, `5` ciudad, `0` volver.
- **Estado:** `1` activos, `2` inactivos, `0` cancelar y volver a empleados.
- **Servicios turísticos:** `1` listado, `2` nombre, `3` categoría, `0` volver.
- **Categoría:** `1` rutas gastronómicas, `2` paseos lacustres, `3` excursiones culturales, `0` cancelar y volver a servicios.

Utiliza `0` para salir desde el menú principal. Cuando termina el flujo de entrada (EOF), la aplicación también finaliza de forma controlada, incluso desde un submenú o durante una solicitud de texto.

## 8. Consideraciones académicas

La implementación de la Semana 7 sobrescribe `mostrarInformacion()` en `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`. `GestorServicios` crea seis instancias, dos de cada especialización, dentro de una colección genérica `List<ServicioTuristico>`. En el modo `--catalogo`, `Main` recorre la colección mediante `for-each` e invoca el método usando referencias de la superclase. Se mantiene la organización por paquetes.

Una nueva especialización puede incorporarse a la colección implementando `getTipo()` y `mostrarInformacion()`, sin modificar el recorrido ni el presentador: una categoría desconocida utiliza el color predeterminado. El menú de filtrado conserva sus tres categorías explícitas.

Como parte de la evolución del proyecto, y considerando el feedback recibido del profesor en la actividad anterior, separé la información de los servicios turísticos de su presentación en consola. Para ello, incorporé un record que contiene los datos de cada servicio y un presentador encargado de aplicar los colores, bordes y formatos. Esto me permitió mantener las clases del modelo independientes de la presentación y aprovechar el polimorfismo para mostrar los diferentes tipos de servicios.

Se conservan los menús interactivos incorporados en la Semana 6. La ayuda, la validación de argumentos, el manejo de EOF, los códigos de salida y el formato regional uniforme son mejoras técnicas adicionales que acompañan los requisitos de polimorfismo y colecciones genéricas.

## 9. Autor

- **Nombre:** Luis Antonio Julio Saurith.
- **Sección:** PRY2202-004A.
- **Carrera:** Analista Programador Computacional.
- **Sede:** Online.

**Asignatura:** Desarrollo Orientado a Objetos I — Actividad formativa individual, Semana 7.
