# Matriz de Casos de Prueba — CodeLogic

Pruebas ejecutadas el 2 de diciembre de 2026 sobre la aplicación en `http://localhost:8080`
(navegador Chromium) y con las pruebas automáticas de `ApplicationTests` (`mvnw test`).

> Nota sobre la consola: la consola de las lecciones y de las prácticas **no compila ni ejecuta**
> el código. Revisa la estructura del código con reglas (expresiones regulares), da una pista en
> la primera regla que no se cumple y, si todas se cumplen, muestra la salida que produciría el programa.

| ID | Módulo / Funcionalidad | Tipo de caso | Datos de entrada | Resultado esperado | Resultado obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| CP-01 | Lección 1 · Consola | Inválido | Código inicial sin cambios | Pista: usar `System.out.println(...)` | Muestra la pista en la consola | Aprobado |
| CP-02 | Lección 1 · Consola | Normal | `System.out.println("Hola, CodeLogic");` dentro de `main` | Consola en verde con salida `Hola, CodeLogic` | Salida `Hola, CodeLogic` | Aprobado |
| CP-03 | Lección · Navegación | Límite | `/leccion?id=99` | Muestra la lección del módulo 1 sin error | Muestra el módulo 1 | Aprobado |
| CP-04 | Lección 6 · Navegación | Normal | Botón al final del módulo 6 | Muestra `Ir a práctica` | Botón `Ir a práctica` | Aprobado |
| CP-05 | Práctica · Reto 2 (C++) | Inválido | `String nombre = "Ana";` | Pista: en C++ es `string` en minúscula; quedan 2 intentos | Pista correcta, `Intento 2 de 3` | Aprobado |
| CP-06 | Práctica · Reto 2 (C++) | Límite | Tres respuestas incorrectas | Se bloquea el editor y se muestra la solución | Solución visible y botón deshabilitado | Aprobado |
| CP-07 | Práctica · Reto 7 (Java) | Normal | `for (int i = 1; i <= 5; i++) { System.out.println(i); }` | Correcto en el primer intento, salida `1 2 3 4 5` y solución | Correcto y salida esperada | Aprobado |
| CP-08 | Práctica · Reintentar | Normal | Botón `Reintentar este reto` | Contador vuelve a `Intento 1 de 3` | `Intento 1 de 3` | Aprobado |
| CP-09 | Práctica · Comentarios | Inválido | Solución escrita dentro de un comentario `//` | No se acepta como correcta | Rechazada | Aprobado |
| CP-10 | Evaluación · Navegación | Normal | Responder la pregunta 1 y pulsar `Anterior` | Vuelve a `Pregunta 1 de 10` | `Pregunta 1 de 10` | Aprobado |
| CP-11 | Evaluación · Calificación | Normal | Responder las 10 preguntas | Nota sobre 10, aprobado/no aprobado y revisión de las 10 | Nota, estado y 10 revisiones | Aprobado |
| CP-12 | Evaluación · Validación | Inválido | Pulsar `Siguiente` sin elegir opción | Pide seleccionar una opción | El navegador y el servidor lo impiden | Aprobado |
| CP-13 | Evaluación · Reiniciar | Normal | Botón `Reiniciar evaluación` | Vuelve a la pregunta 1 | Pregunta 1 de 10 | Aprobado |
| CP-14 | Glosario · Búsqueda | Normal | `cout` | 1 de 15 conceptos | 1 de 15 conceptos | Aprobado |
| CP-15 | Glosario · Filtro | Normal | Filtro `C++` | Conceptos de C++ (incluye «Java y C++») | 3 de 15 conceptos | Aprobado |
| CP-16 | Diseño responsive | Límite | Ancho de 390 px (móvil) | Sin desplazamiento horizontal | Ancho de página 390 px | Aprobado |
