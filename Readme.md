# AULALOGIC
## Sistema de Seguimiento del Rendimiento Académico

### 1. Información del estudiante

- **Estudiante:** Adrián Andaluz 
- **Correo institucional:** eandaluz3424@uta.edu.ec
- **Institución:** Universidad Técnica de Ambato (UTA)
- **Facultad:** Facultad de Ingeniería en Sistemas, Electrónica e Industrial (FISEI)
- **Carrera:** Ingeniería de Software
- **Asignatura:** Algoritmos y Lógica de Programación
- **Nivel:** Primero
- **Variante asignada:** A
- **Límite mínimo de aprobación:** 11 puntos
- **Lenguaje de programación:** Java

### 2. Descripción del problema

AulaLogic es un sistema desarrollado en Java que permite registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura.

El programa funciona mediante consola y permite administrar la información académica, calcular promedios, identificar calificaciones máximas y mínimas, determinar estados académicos y generar reportes generales del rendimiento del curso.

Además, utiliza archivos de texto para conservar los registros y recuperarlos automáticamente cuando se inicia nuevamente el programa.

### 3. Objetivo

Desarrollar una aplicación que integre los fundamentos de algoritmos y lógica de programación, programación orientada a objetos, arreglos, listas, estructuras de control y manejo de archivos mediante Java.

### 4. Tecnologías y herramientas utilizadas

- Java (JDK).
- Visual Studio Code.
- Programación Orientada a Objetos (POO).
- Arreglos unidimensionales (`int[]`).
- Listas dinámicas (`ArrayList<Estudiante>`).
- Manejo de archivos de texto.
- GitHub para el control de versiones.

### 5. Estructura del proyecto

```text
Examen-ALP-Andaluz-Adrian/
│
├── README.md
│
├── src/
│   ├── Main.java
│   ├── Estudiante.java
│   ├── GestionAcademica.java
│   └── GestorArchivos.java
│
├── datos/
│   └── estudiantes.txt
│
├── docs/
│   ├── Analisis.md
│   └── CasosDePrueba.md
│
└── evidencias/
    └── Ejecucion.png
```

### 6. Funcionalidades del sistema

El sistema AulaLogic contempla las siguientes funcionalidades:

1. Registro de estudiantes mediante código, nombre y tres calificaciones.
2. Validación de códigos únicos.
3. Validación de campos vacíos y caracteres no permitidos.
4. Validación de calificaciones entre 0 y 20.
5. Almacenamiento de calificaciones mediante arreglos.
6. Cálculo del promedio académico sin división entera.
7. Obtención de la calificación máxima y mínima.
8. Determinación del estado académico: APROBADO o REPROBADO.
9. Consulta de estudiantes mediante su código.
10. Listado de estudiantes registrados.
11. Generación de reportes académicos.
12. Cálculo del promedio general y porcentaje de aprobados.
13. Identificación de estudiantes con mayor y menor promedio.
14. Identificación de estudiantes cuyo promedio es inferior al promedio general.
15. Ordenamiento de estudiantes de mayor a menor promedio.
16. Guardado y recuperación de información mediante archivos de texto.

### 7. Variante de aprobación

El proyecto corresponde a la variante A, cuyo límite mínimo de aprobación es de 11 puntos.

| Variante | Promedio mínimo |
|---|---:|
| A | 11 |

Un estudiante cuyo promedio sea igual o superior a 11 puntos obtiene el estado APROBADO. Si su promedio es inferior a 11, obtiene el estado REPROBADO.

### 8. Formato de almacenamiento

Los registros se almacenan en el archivo:

`datos/estudiantes.txt`

Cada estudiante se registra utilizando el siguiente formato:

```text
Codigo;Nombre;Nota1;Nota2;Nota3
```

Ejemplo:

```text
EST001;Carlos;10;11;12
EST002;Maria;15;16;17
EST003;Pedro;5;7;9
```

El sistema utiliza las clases `FileWriter`, `BufferedWriter`, `FileReader` y `BufferedReader` para realizar las operaciones de escritura y lectura.

### 9. Instrucciones de compilación y ejecución

**Requisitos previos:**

- Tener instalado el JDK de Java.
- Disponer de una terminal o Visual Studio Code.
- Abrir la carpeta principal del proyecto.

**Paso 1. Compilar el proyecto**

Desde la terminal, ejecutar:

```bash
javac -encoding UTF-8 -d bin src/*.java
```

**Paso 2. Ejecutar el programa**

Una vez compilado correctamente, ejecutar:

```bash
java -cp bin Main
```

**Paso 3. Utilizar el menú principal**

El programa presenta las siguientes opciones:

```text
====================================
          SISTEMA AULALOGIC
====================================
1. Registrar estudiante
2. Listar estudiantes
3. Buscar estudiante
4. Generar reporte academico
5. Guardar registros
6. Salir
====================================
Seleccione una opcion:
```

El menú se mantiene activo hasta seleccionar la opción 6. Antes de finalizar, el sistema guarda los registros académicos.

### 10. Documentación y evidencias

El proyecto contiene los siguientes documentos complementarios:

- **docs/Analisis.md:** presenta el análisis del problema, entradas, procesos, salidas y arquitectura.
- **docs/CasosDePrueba.md:** contiene los ocho casos de prueba solicitados en el examen.
- **evidencias/Ejecucion.png:** contiene la captura de pantalla de la ejecución del programa.

### 11. Limitaciones

- El sistema funciona mediante una interfaz de consola.
- La información se almacena en archivos de texto.
- No dispone de una interfaz gráfica.
- No utiliza una base de datos externa.

### 12. Control de versiones

El desarrollo del proyecto se organiza mediante cuatro commits progresivos:

1. Análisis y estructura inicial.
2. Implementación de clases y registro.
3. Procesamiento y persistencia.
4. Pruebas y documentación final.

### 13. Conclusión

AulaLogic integra los conocimientos de Algoritmos y Lógica de Programación mediante una aplicación desarrollada en Java. Su implementación permite aplicar estructuras de control, métodos, clases, objetos, arreglos, listas y manejo de archivos para resolver un problema relacionado con la administración del rendimiento académico.
