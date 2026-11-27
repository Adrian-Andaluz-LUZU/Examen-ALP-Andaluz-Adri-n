# Casos de prueba - Sistema AulaLogic

**Estudiante:** Adrian Andaluz  
**Asignatura:** Algoritmos y Lógica de Programación  
**Variante asignada:** A  
**Promedio mínimo de aprobación:** 11 puntos

## Matriz de casos de prueba

| Caso | Situación comprobada | Resultado esperado | Resultado obtenido según la implementación | Estado |
|---|---|---|---|---|
| CP01 | Registro correcto de un estudiante. | El estudiante se registra con sus datos y calificaciones. | El sistema permite registrar estudiantes y almacenarlos en la lista académica. | Implementado |
| CP02 | Intento de registrar un código duplicado. | El sistema rechaza el código repetido. | Se comprueba si el código ya existe antes de registrar al estudiante. | Implementado |
| CP03 | Ingreso de una calificación fuera del rango permitido. | Se solicita nuevamente una calificación entre 0 y 20. | El sistema valida el rango y vuelve a solicitar la nota cuando es incorrecta. | Implementado |
| CP04 | Registro de un estudiante con promedio igual a 11. | El estudiante debe aparecer como APROBADO. | El estado académico se determina comparando el promedio con el límite de aprobación de la variante A. | Implementado |
| CP05 | Búsqueda de un estudiante existente. | Se muestra su información académica. | El sistema busca por código y presenta los datos del estudiante encontrado. | Implementado |
| CP06 | Búsqueda de un estudiante inexistente. | Se muestra un mensaje informativo. | El sistema informa que no se encontró el estudiante solicitado. | Implementado |
| CP07 | Generación de reporte sin estudiantes registrados. | Se informa que no existen registros y se evita dividir para cero. | El método de reporte contempla la lista vacía y muestra un mensaje informativo. | Implementado |
| CP08 | Guardado y recuperación de estudiantes. | Los registros deben conservarse después de reiniciar el programa. | El sistema dispone de métodos para guardar los registros en un archivo y recuperarlos al iniciar. | Implementado |

## Observaciones

El sistema AulaLogic incorpora los procedimientos necesarios para atender los ocho casos de prueba establecidos en el examen práctico integrador.

La variante A utiliza 11 puntos como promedio mínimo de aprobación. Por lo tanto, un estudiante cuyo promedio sea exactamente 11 se considera aprobado.

Los resultados descritos corresponden al comportamiento previsto según la implementación del código fuente.