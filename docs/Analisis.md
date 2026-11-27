# Análisis del sistema AulaLogic

## 1. Descripción del problema

La Universidad Técnica de Ambato necesita un sistema que permita registrar,
consultar y procesar las calificaciones de los estudiantes de una asignatura.

El sistema AulaLogic permite administrar los registros académicos mediante
una aplicación desarrollada en Java que funciona por consola.

## 2. Objetivo

Desarrollar un sistema que facilite el registro de estudiantes, el cálculo
de promedios, la consulta de información académica y la generación de
reportes, conservando los datos mediante archivos de texto.

## 3. Datos de entrada

- Código del estudiante.
- Nombre completo.
- Tres calificaciones enteras entre 0 y 20.
- Opción seleccionada en el menú principal.

## 4. Procesamiento

- Validar que el código no esté repetido.
- Comprobar que el código y el nombre no estén vacíos.
- Validar que las calificaciones estén entre 0 y 20.
- Calcular el promedio de cada estudiante.
- Obtener la calificación máxima y mínima.
- Determinar el estado académico.
- Buscar estudiantes mediante su código.
- Generar indicadores y ordenar los estudiantes por promedio.
- Guardar y recuperar los registros mediante archivos.

## 5. Datos de salida

- Información de cada estudiante.
- Promedio, nota máxima y nota mínima.
- Estado académico: APROBADO o REPROBADO.
- Reporte general del curso.
- Mensajes de validación y confirmación.
- Registros almacenados en datos/estudiantes.txt.

## 6. Variante asignada

- Variante: A.
- Promedio mínimo de aprobación: 11 puntos.

Un estudiante con promedio igual a 11 se considera aprobado.

## 7. Arquitectura del sistema

- Estudiante.java: representa los datos y operaciones de cada estudiante.
- GestionAcademica.java: administra los registros y genera reportes.
- GestorArchivos.java: guarda y recupera la información.
- Main.java: presenta el menú y coordina el funcionamiento del sistema.

## 8. Almacenamiento

Los registros se almacenan en el archivo datos/estudiantes.txt,
utilizando punto y coma como separador entre campos.

## 9. Limitaciones

El sistema funciona mediante consola y utiliza archivos de texto
para almacenar la información. No incorpora interfaz gráfica
ni conexión con una base de datos.