# Sistema CRUD con Herencia, ArrayList y Validaciones en Java

## Información General

**Asignatura:** Programación Orientada a Objetos  
**Tema:** Herencia, ArrayList, CRUD y manejo de excepciones  
**Lenguaje:** Java  
**Nombre:** Diego Almeida  

---

# 1. PROPÓSITO DE LA PRÁCTICA

Desarrollar un sistema CRUD en Java aplicando Programación Orientada a Objetos mediante el uso de herencia, encapsulamiento, sobrescritura de métodos, ArrayList, validaciones y manejo de excepciones con `try-catch`.

El sistema permite registrar y administrar estudiantes y docentes dentro de una institución educativa usando un menú interactivo en consola.

---

# 2. OBJETIVOS ESPECÍFICOS

- Aplicar herencia mediante una clase padre y clases hijas.
- Implementar encapsulamiento usando atributos privados y protegidos.
- Utilizar `ArrayList` para almacenar objetos dinámicamente.
- Desarrollar operaciones CRUD:
    - Crear registros
    - Mostrar registros
    - Actualizar registros
    - Eliminar registros
- Implementar validaciones de datos usando estructuras `try-catch`.
- Crear un menú interactivo repetitivo y funcional.
- Aplicar sobrescritura de métodos usando `@Override`.
- Implementar búsqueda por cédula y conteo de tipos de personas registradas.

---

# 3. DESCRIPCIÓN DEL SISTEMA

El sistema administra personas pertenecientes a una institución educativa.

Existen dos tipos de personas:

## Clase Padre

### Persona

Atributos:
- Cedula
- Nombre completo
- Edad

---

## Subclases

### Estudiante
Hereda de `Persona` y agrega:
- Carrera

### Docente
Hereda de `Persona` y agrega:
- Asignatura

---

# 4. CONCEPTOS APLICADOS

## Herencia

Se utilizó una clase padre llamada `Persona` y dos clases hijas (`Estudiante` y `Docente`) para reutilizar atributos y métodos comunes.

---

## Encapsulamiento

Los atributos fueron declarados como `private` o `protected`, permitiendo el acceso mediante métodos getters y setters.

---

## Sobrescritura de métodos

Las clases `Estudiante` y `Docente` sobrescriben el método:

```java
@Override
public void mostrarDatos()