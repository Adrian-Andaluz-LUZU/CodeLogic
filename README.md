# CodeLogic
Aplicativo didáctico web de Fundamentos de Programación en Java

---


##  1. Información General del Proyecto
* **Asignatura:** Fundamentos de Programación / Lógica de Programación
* **Institución:** Universidad Técnica de Ambato
* **Estado del Proyecto:** Entrega Final – Implementación y Documentación

---

##   Equipo de Trabajo e Integrantes
| Nombre y Apellido | Rol en el Proyecto | Usuario GitHub |
| :--- | :--- | :--- |
| **Adrián Andaluz** | Líder de Proyecto / Desarrollador Backend | `@Adrian-Andaluz-LUZU` |
| **Paulo Escobar** | Desarrollador Frontend / Diseñador UI | `@Paulo-cmd661` |
| **Mateo Salazar** | Diseñador de Lógica / Analista | `@J-mateore` |
| **Ariel Chanatasig** | Documentador / Tester | `@Ariel_Gxo` |

---

##   Justificación y Propósito
* **Problema detectado:** Estudiantes de primeros semestres enfrentan dificultades para comprender conceptos abstractos de lógica, estructuras condicionales, iterativas y sintaxis en Java.
* **Usuario Objetivo:** Estudiantes universitarios de ingeniería/tecnología que inician su aprendizaje en programación.
* **Objetivo:** Proporcionar un entorno interactivo con lecciones estructuradas, ejemplos prácticos e interactivos para consolidar el aprendizaje paso a paso.

---

##  Tecnologías Utilizadas
* **Lenguaje Principal:** Java (JDK 21)
* **Framework Backend:** Spring Boot
* **Motor de Plantillas:** Thymeleaf
* **Frontend:** HTML5, CSS3, JavaScript
* **Gestor de Dependencias:** Maven
* **IDE Recomendado:** Visual Studio Code / IntelliJ IDEA
* **Control de Versiones:** Git & GitHub

---

##  Estructura de Documentación (`/docs`)
Toda la documentación arquitectónica, bosquejos a mano, diagramas de flujo y pruebas de escritorio se encuentran centralizadas en la carpeta [`/docs`](./docs/).

---

## Funcionalidades
* **Inicio:** portada con accesos rápidos y la ruta de aprendizaje.
* **Módulos (6):** Introducción a Java, Variables y tipos de datos, Operadores, Estructuras condicionales, Estructuras repetitivas y Arreglos y colecciones. Cada uno muestra nivel, duración, temas, objetivos y contenido.
* **Lecciones:** una lección por módulo con ejemplos en Java y C++, errores comunes y una consola para escribir y comprobar un ejercicio.
* **Prácticas:** 8 retos en Java y C++ con un máximo de 3 intentos, pistas al fallar y la solución explicada al acertar o agotar los intentos.
* **Evaluación:** 10 preguntas de opción múltiple, una a la vez, con calificación sobre 10, revisión y opción de reiniciar.
* **Glosario:** 15 conceptos de lógica, Java y C++ con búsqueda y filtro por categoría.

> La consola no compila el código: revisa su estructura con reglas y muestra la salida que produciría el programa.

## Cómo Ejecutar el Proyecto Localmente
1. Clonar o descargar el repositorio desde GitHub.
2. Tener instalado Java 17 o superior (no hace falta instalar Maven: el proyecto incluye el Maven Wrapper).
3. Ejecutar la aplicación:
   * Windows: `.\mvnw.cmd spring-boot:run`
   * Mac / Linux: `sh mvnw spring-boot:run`
   * O ejecutar la clase `codelogic.Application` desde VS Code o IntelliJ.
4. Ingresar desde el navegador a `http://localhost:8080`.
5. Para correr las pruebas automáticas: `.\mvnw.cmd test` (Windows) o `sh mvnw test`.

## Documentación en `docs/`
- `glosario.md`: Glosario de 15 conceptos básicos de programación.
- `casos_de_prueba.md`: Matriz con 16 casos de prueba (normales, límites e inválidos) y sus resultados.
