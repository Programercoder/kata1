# Kata 1 - Familiarización con IntelliJ IDEA y flujo básico de trabajo

**Asignatura:** Ingeniería de Software 2  
**Universidad:** Universidad de Las Palmas de Gran Canaria

## 1. Objetivo

El objetivo de esta práctica es familiarizarse con IntelliJ IDEA y con el flujo básico de trabajo utilizando Java, Git y GitHub.

Se desarrolla un pequeño proyecto Java para practicar la creación de clases, constructores, métodos, ejecución de programas y organización del código.

Además, se realizan varias repeticiones de la misma kata para mejorar la soltura con el entorno de desarrollo y el control de versiones.

## 2. Tecnologías utilizadas

- **Lenguaje:** Java.
- **JDK:** Java 25.
- **IDE:** IntelliJ IDEA.
- **Gestión de dependencias y compilación:** Maven.
- **Control de versiones:** Git.
- **Repositorio remoto:** GitHub.

## 3. Descripción del proyecto

El proyecto consiste en un pequeño programa Java que trabaja con personas y departamentos.

Se han implementado las siguientes clases:

- **Person:** representa una persona mediante sus atributos, como el nombre y la edad.
- **Department:** representa un departamento, gestionando un jefe y una lista de miembros.
- **Main:** contiene el punto de entrada del programa. Se encarga de crear las personas, construir el departamento y mostrar la información por consola.

El proyecto permite practicar la creación de objetos, el uso de constructores, la gestión de listas y la interacción entre diferentes clases.

## 4. Estructura del proyecto

```text
kata1/
├── src/
│   └── main/
│       └── java/
│           ├── Person.java
│           ├── Department.java
│           └── Main.java
├── pom.xml
├── .gitignore
└── README.md
```

## 5. Compilación y ejecución

### Requisitos previos

Es necesario tener instalado:

- JDK 25.
- IntelliJ IDEA.

### Ejecutar desde IntelliJ IDEA

1. Clonar el repositorio de GitHub en una carpeta diferente a la original.
2. Abrir IntelliJ IDEA.
3. Seleccionar **File → Open** y elegir la carpeta del proyecto clonado.
4. Esperar a que IntelliJ IDEA cargue el proyecto y sus dependencias.
5. Abrir la clase `Main.java`.
6. Ejecutar el método `main` mediante la opción **Run**.
7. Comprobar que el programa funciona correctamente y muestra los resultados esperados por consola.

De esta manera, se comprueba que el proyecto puede abrirse y ejecutarse desde una copia independiente del repositorio.

## 6. Flujo de trabajo con Git y GitHub

El repositorio utiliza cuatro ramas:

| Rama | Descripción |
|---|---|
| `master` | Rama principal que contiene la versión final evaluable. |
| `develop` | Rama de desarrollo y tercer intento de la kata. |
| `primer-intento` | Primera repetición de la práctica. |
| `segundo-intento` | Segunda repetición de la práctica. |

El trabajo se ha organizado en tres intentos para repetir el mismo ejercicio y familiarizarse progresivamente con IntelliJ IDEA y Git.

El flujo seguido ha sido:

1. Realización del primer intento en `primer-intento`.
2. Repetición del ejercicio en `segundo-intento`.
3. Tercera repetición y desarrollo de la versión final en `develop`.
4. Integración de `develop` en `master` mediante un merge.
5. Sincronización de los cambios con GitHub mediante `push`.

### Repositorio remoto

https://github.com/Programercoder/kata1

### Clonar el repositorio

Para obtener una copia local:

```bash
git clone https://github.com/Programercoder/kata1.git
```

Entrar en la carpeta:

```bash
cd kata1
```

Para comprobar que las ramas están disponibles:

```bash
git branch -a
```


Esta comprobación permite verificar que el proyecto puede compilarse desde una carpeta diferente a la original.

## 7. Shortcuts utilizados en IntelliJ IDEA

Durante la práctica se han utilizado los siguientes atajos:

| Shortcut | Función |
|---|---|
| `Alt + Insert` | Abre el menú Generate, que permite generar elementos como constructores, getters y setters. |
| `sout` | Abreviatura de IntelliJ IDEA para generar `System.out.println()` mediante autocompletado. |

Estos atajos permiten agilizar la escritura de código y reducir el tiempo dedicado a tareas repetitivas.

## 8. Verificación

Se han realizado las siguientes comprobaciones:

- Ejecución correcta del programa desde IntelliJ IDEA.
- Comprobación de que el programa muestra los resultados esperados por consola.
- Compilación correcta del proyecto.
- Clonado del repositorio desde GitHub en otra carpeta.
- Comprobación de que el proyecto clonado también compila y ejecuta correctamente.
- Comprobación de la organización del repositorio y sus ramas.

## 9. Repetición de la kata

La práctica se ha realizado en tres intentos diferentes:

1. `primer-intento`: primera realización del microproyecto.
2. `segundo-intento`: segunda repetición del ejercicio.
3. `develop`: tercera repetición, que contiene el desarrollo final.

El objetivo de estas repeticiones ha sido practicar el mismo flujo de trabajo varias veces, mejorar la familiarización con IntelliJ IDEA y adquirir soltura utilizando Git y GitHub.

No se han necesitado cambios en la configuración del JDK, ya que el entorno funcionó correctamente.

## 10. Vídeo explicativo

A continuación se incluye el enlace al vídeo explicativo de la práctica:

[Ver vídeo explicativo de la Kata 1](https://youtu.be/tScCWNZyJnc)

## 11. Conclusión

Esta práctica ha permitido familiarizarse con IntelliJ IDEA, desarrollar un pequeño proyecto Java utilizando varias clases y practicar el flujo básico de trabajo con Git y GitHub.

La repetición del ejercicio en diferentes ramas ha servido para reforzar los conocimientos sobre el entorno de desarrollo, la organización del código, la compilación y la ejecución de proyectos Java.
