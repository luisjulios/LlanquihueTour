![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTour — Semana 6: Creando jerarquías de clases con herencia simple

## 1. Descripción del proyecto

LlanquihueTour es una aplicación de consola en Java 21 que permite consultar empleados y servicios turísticos mediante menús interactivos. Continúa el trabajo de las semanas anteriores de Desarrollo Orientado a Objetos I de Duoc UC.

Los datos se mantienen en memoria: los empleados se cargan desde un CSV y el catálogo se crea con datos ficticios de demostración.

## 2. Objetivo académico

La actividad formativa individual de la Semana 6 aplica herencia simple, clases abstractas, encapsulamiento, validación de atributos y polimorfismo. `ServicioTuristico` concentra nombre, duración y precio; `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` agregan sus atributos específicos y sobrescriben `toString()` reutilizando `super`.

Se conserva el módulo de empleados de la Semana 5: organización modular, carga de archivos, colecciones, validaciones y consultas.

## 3. Funcionalidades implementadas

- **Empleados:** resumen, listado completo, búsqueda parcial por nombre o ciudad y filtrado por estado activo/inactivo.
- **Servicios turísticos:** listado, búsqueda parcial por nombre y filtrado por categoría.
- **Entrada:** validación de textos y opciones, con reintentos ante valores inválidos; retorno y salida mediante `0`.
- **Presentación:** fichas polimórficas, precios en pesos chilenos, etiquetas alineadas y colores ANSI, según el soporte del terminal.

Las búsquedas ignoran mayúsculas y espacios exteriores. Si no hay coincidencias, la aplicación lo informa en consola.

**Archivo de empleados:** `resources/empleados.csv`, en UTF-8, con encabezado y nueve columnas: nombre completo, email, teléfono, calle, número, ciudad, región, fecha de ingreso y estado activo. Contiene 12 empleados: ocho activos y cuatro inactivos. Las fechas usan `AAAA-MM-DD` y el estado se expresa como `true` o `false`.

La aplicación valida los datos y maneja las excepciones de carga: omite los registros inválidos y registra el problema. Si no puede leer el CSV, informa el error y no inicia los menús.

**Catálogo:** dos servicios por categoría: Sabores de Puerto Varas y Dulces de Frutillar; Lago Todos los Santos y Navegación Llanquihue; Historia de Frutillar y Patrimonio de Puerto Varas. Cada servicio incluye nombre, duración, precio y los datos específicos de su categoría, validados al crear o modificar sus atributos.

La captura muestra las seis fichas del catálogo y sus colores, en la versión anterior a los menús.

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
│   ├── exceptions/CampoVacioException.java
│   ├── model/
│   │   ├── Direccion.java
│   │   ├── Empleado.java
│   │   ├── ExcursionCultural.java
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
│   │   └── MenuServicios.java
│   └── utils/
│       ├── ColorConsola.java
│       └── Validador.java
├── .gitignore
└── README.md
```

`model` contiene entidades y reglas; `data` carga o crea datos; `service` consulta colecciones; `ui` coordina entrada, navegación y salida; `utils` centraliza validaciones y colores; `exceptions` define el error de texto obligatorio. `Main` construye e inyecta las dependencias una sola vez. La configuración local de IntelliJ (`.idea/`, `*.iml`), los compilados y logs están excluidos mediante `.gitignore`.

## 5. Diagramas UML

### Jerarquía de clases y modelos

`ServicioTuristico` es abstracta; sus tres especializaciones sobrescriben `toString()` para presentar sus datos propios junto con los comunes.

```mermaid
classDiagram
    class ServicioTuristico {
        <<abstract>>
        -String nombre
        -double duracionHoras
        -int precio
        +toString() String
    }
    class RutaGastronomica {
        -int numeroDeParadas
        +toString() String
    }
    class PaseoLacustre {
        -String tipoEmbarcacion
        +toString() String
    }
    class ExcursionCultural {
        -String lugarHistorico
        +toString() String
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
```

### Arquitectura y dependencias

Relaciones principales: las flechas continuas representan colaboradores almacenados y las discontinuas indican uso o creación.

```mermaid
classDiagram
    Main ..> LectorEmpleados : carga empleados
    Main ..> GestorServicios : genera catálogo
    Main ..> MenuPrincipal : inicia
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
    MenuEmpleados ..> Consola
    MenuServicios ..> Consola
    LectorConsola ..> Validador
    Consola ..> ColorConsola
```

## 6. Requisitos y pasos de ejecución

Se requiere **JDK 21**. El proyecto utiliza únicamente la biblioteca estándar, sin Maven, Gradle ni dependencias externas.

1. Clona el [repositorio GitHub](https://github.com/luisjulios/LlanquihueTour.git) y abre la carpeta en IntelliJ IDEA.
2. En **Project Structure**, selecciona JDK 21, nivel de lenguaje 21 y `src` como **Sources Root**. Utiliza el SDK del proyecto en el módulo y bytecode objetivo 21.
3. Compila con **Build → Build Project**.
4. Ejecuta `cl.duoc.llanquihuetour.ui.Main` desde `src/cl/duoc/llanquihuetour/ui/Main.java`.
5. Configura la raíz del proyecto como directorio de trabajo: `resources/empleados.csv` se lee del sistema de archivos, no del classpath.
6. Selecciona las opciones en consola; la aplicación permanece abierta hasta elegir `0` en el menú principal.

## 7. Navegación por los menús

- **Principal:** `1` empleados, `2` servicios turísticos, `0` salir.
- **Empleados:** `1` resumen, `2` listado, `3` nombre, `4` estado, `5` ciudad, `0` volver.
- **Estado:** `1` activos, `2` inactivos, `0` cancelar y volver a empleados.
- **Servicios turísticos:** `1` listado, `2` nombre, `3` categoría, `0` volver.
- **Categoría:** `1` rutas gastronómicas, `2` paseos lacustres, `3` excursiones culturales, `0` cancelar y volver a servicios.

Utiliza `0` para salir normalmente: el fin de la entrada (EOF) todavía provoca una excepción no controlada.

## 8. Consideraciones académicas

La actividad solicita una jerarquía con atributos específicos, uso de `extends` y `super(...)`, sobrescritura de `toString()`, organización por paquetes y al menos dos instancias por categoría mostradas en consola. La lista `List<ServicioTuristico>` permite visualizar las especializaciones mediante polimorfismo. Los datos son ficticios.

Como parte de la evolución del proyecto, incorporé menús interactivos por consola considerando el feedback recibido del profesor en la evaluación anterior. Esta mejora permite realizar búsquedas y consultas con datos ingresados por el usuario, incorpora validaciones de entrada y mantiene la arquitectura previamente desarrollada. Adicionalmente, extendí esta funcionalidad al catálogo de servicios turísticos.

Los menús y su extensión al catálogo son mejoras adicionales a la jerarquía solicitada en la Semana 6.

## 9. Autor

- **Nombre:** Luis Antonio Julio Saurith.
- **Sección:** PRY2202-004A.
- **Carrera:** Analista Programador Computacional.
- **Sede:** Online.

**Asignatura:** Desarrollo Orientado a Objetos I — Actividad formativa individual, Semana 6.
