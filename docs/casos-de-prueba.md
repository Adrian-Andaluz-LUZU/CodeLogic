# Matriz de Casos de Prueba — CodeLogic

| ID | Módulo / Funcionalidad | Tipo de caso | Datos de entrada | Resultado esperado | Resultado obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| CP-01 | Práctica Edad | Normal | `20` | Indica que es mayor de edad | Pendiente de probar en local | Pendiente |
| CP-02 | Práctica Edad | Normal | `12` | Indica que es menor de edad | Pendiente de probar en local | Pendiente |
| CP-03 | Práctica Edad | Límite | `18` | Indica que es mayor de edad (límite exacto) | Pendiente de probar en local | Pendiente |
| CP-04 | Práctica Edad | Inválido | `-5` | Rechaza o advierte edad inválida | Pendiente de probar en local | Pendiente |
| CP-05 | Práctica Ciclos | Normal | `5` | Genera la serie esperada hasta 5 | Pendiente de probar en local | Pendiente |
| CP-06 | Práctica Ciclos | Límite | `1` | Genera el primer elemento de la serie | Pendiente de probar en local | Pendiente |
| CP-07 | Práctica Ciclos | Límite | `0` | Maneja el cero sin error | Pendiente de probar en local | Pendiente |
| CP-08 | Práctica Ciclos | Inválido | `-3` | Indica número inválido o no permitido | Pendiente de probar en local | Pendiente |
| CP-09 | Validación de Nota | Normal | `16` | Nota válida y aprobada (dentro de 0 a 20) | Pendiente de probar en local | Pendiente |
| CP-10 | Validación de Nota | Límite | `0` y `20` | Acepta 0 y 20 como extremos válidos del rango | Pendiente de probar en local | Pendiente |
| CP-11 | Validación de Nota | Inválido | `25` | Rechaza nota mayor a 20 | Pendiente de probar en local | Pendiente |
| CP-12 | Validación de Nota | Inválido | `-1` o vacío | Rechaza nota negativa o campo vacío | Pendiente de probar en local | Pendiente |
