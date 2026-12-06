# sistemaEmpresarial

Gestor empresarial por consola en Java: personas, nóminas y proyectos guardados en MySQL (JDBC), con exportación e importación a ficheros de texto. Proyecto de Acceso a Datos, 2.º DAM.

> *Console business manager in Java: people, payroll and projects stored in MySQL via JDBC, with export and import to text files. Data Access course, 2nd year of DAM.*

Es la **primera versión** de un mismo programa que reconstruí tres veces, cada una organizada de una forma distinta:

| | Versión | Qué añade |
|:-:|---|---|
| ① | **sistemaEmpresarial** · *estás aquí* | Consola en Java + MySQL/JDBC + ficheros |
| ② | [sistemaEmpresarial_maven](https://github.com/sthefanyvillafranca/sistemaEmpresarial_maven) | + Maven y 91 tests con JUnit 5 |
| ③ | [sistemaEmpresarial_mvc](https://github.com/sthefanyvillafranca/sistemaEmpresarial_mvc) | + Arquitectura MVC: modelo, vista y controlador |

## Qué hace

Así se ve el menú principal en la consola:

```text
==================================================
           SISTEMA EMPRESARIAL
==================================================
              MENÚ PRINCIPAL
--------------------------------------------------
  [1] Gestión de personal
  [2] Gestión de proyectos
  [3] Gestión de nóminas
  [4] Asignar persona a proyecto
  [5] Mostrar personas asignadas a proyectos
  [6] Eliminar vinculo de una persona a proyecto
  [7] Mostrar cuántas nónimas tiene cada persona
  [8] Abrir menú de exportación e importación
  [9] Mostrar nombres obtenidos de la API
--------------------------------------------------
  [0] Salir del sistema
==================================================
```

- **CRUD** de personas, proyectos y nóminas.
- **Relaciones:** asignar una persona a un proyecto, ver quién está en cada uno y deshacer el vínculo.
- **Consulta agrupada** (`GROUP BY`): cuántas nóminas tiene cada persona.
- **Ficheros:** exportar los datos a `personas.txt`, `nominas.txt` y `proyectos.txt`, e importarlos de vuelta.
- **API:** leer nombres desde un `personas.json` servido en local con Apache (`htdocs`).

## Los datos

```mermaid
erDiagram
    PERSONA ||--o{ NOMINA : "tiene"
    PERSONA ||--o{ PERSONA_PROYECTO : "participa"
    PROYECTO ||--o{ PERSONA_PROYECTO : "reúne"
    PERSONA {
        int id
        string nombre
        string apellidos
        string direccion
        string cargo
    }
    NOMINA {
        int id
        decimal importeFinal
        string mes
        int year
        int id_persona
    }
    PROYECTO {
        int id
        string nombre
        date deadline
        string descripcion
        boolean terminado
    }
    PERSONA_PROYECTO {
        int id_persona
        int id_proyecto
    }
```

- **Persona y nómina, 1:N.** La clave foránea `id_persona` está en `nomina`. Una persona puede existir sin nóminas, pero una nómina no existe sin su persona.
- **Persona y proyecto, M:N**, a través de la tabla intermedia `persona_proyecto`. Para borrar a una persona o un proyecto hay que eliminar antes su vínculo.

## Cómo está organizado

Cada capa tiene una sola responsabilidad. El controlador es el centro: recibe lo que pide la consola y decide a qué servicio llamar.

```mermaid
flowchart TB
    U([Usuario]) <--> V["vista<br/>Consola · Lector"]
    V <--> C["controlador<br/>ControladorMaestro + uno por entidad"]
    C --> S["servicio<br/>ServicioSql · ServicioPersona · ServicioMaestro…"]
    S --> R["repositorio<br/>BaseDeDatos · Fichero · ConexionApi"]
    R --> DB[(MySQL)]
    R --> F[/"ficheros .txt"/]
    R --> A[["personas.json en localhost"]]
```

Los objetos de `modelo` (`Persona`, `Nomina`, `Proyecto`) son los que viajan entre capas.

## Cómo ejecutarlo

1. Necesitas MySQL con las tablas `persona`, `nomina`, `proyecto` y `persona_proyecto`.
2. Copia `conexion.properties.example` como `conexion.properties` y rellena la URL, el usuario y la contraseña. El archivo real no se sube a GitHub.
3. Abre el proyecto en IntelliJ IDEA. El driver de MySQL está en `driver/` y ya está añadido como librería.
4. Ejecuta `Main`.

## Notas de calidad

Probé el CRUD de personas con una IA, sobre una copia de la base de datos, para encontrar sus grietas. Lo que falla y las posibles soluciones (consultas parametrizadas con `PreparedStatement`, validar los datos antes de guardarlos, pedir confirmación antes de borrar) están en [docs/qa_persona_ia.md](docs/qa_persona_ia.md). Las dejé sin aplicar porque aún no las habíamos visto en clase.

Las reglas de las relaciones están en [docs/explicaciones.md](docs/explicaciones.md).
