# Sistema de Gestión de Tareas Colaborativas

## Descripción general

Aplicación de gestión de tareas y recordatorios colaborativos desarrollada en Java.
Permite a distintos tipos de usuarios (Clásico y Premium) crear, organizar y compartir
tareas y recordatorios. Las tareas se diferencian por prioridad (colores) y los
recordatorios por un ícono distintivo.

### Entregable 1 — Modelado y estructura inicial

Este entregable incluye:
- Diagrama de clases UML con herencia, polimorfismo, encapsulamiento y abstracción.
- Diagrama de objetos UML (instancias de ejemplo).
- Implementación completa del modelo en Java con ejecución en consola.
- Datos quemados (hardcoded) para verificar el funcionamiento.

---

## Estructura del proyecto

```
todo-collaborative-app/
├── build.gradle
├── settings.gradle
├── README.md
├── diagrams/
│   ├── diagrama-clases.mermaid
│   └── diagrama-objetos.mermaid
└── src/
    └── main/
        └── java/
            └── com/
                └── taskapp/
                    ├── Main.java
                    ├── model/
                    │   ├── Autenticable.java
                    │   ├── Elemento.java
                    │   ├── Estado.java
                    │   ├── Prioridad.java
                    │   ├── Recordatorio.java
                    │   ├── Tarea.java
                    │   ├── Usuario.java
                    │   ├── UsuarioClasico.java
                    │   └── UsuarioPremium.java
                    └── service/
                        └── GestorTareas.java
```

---

## Guía de uso

### Requisitos
- **Java:** Oracle OpenJDK 17.0.18 o superior
- **Build tool:** Gradle (incluido vía IntelliJ IDEA)
- **IDE:** IntelliJ IDEA

### Cómo ejecutar

1. Clonar el repositorio:
   ```
   git clone <url-del-repositorio>
   ```
2. Abrir el proyecto en IntelliJ IDEA (File → Open → seleccionar la carpeta `todo-collaborative-app`).
3. Esperar a que Gradle sincronice las dependencias.
4. Ejecutar la clase `com.taskapp.Main` (click derecho → Run 'Main').

### Cómo compilar desde terminal (con Gradle)
```
./gradlew run
```
En Windows:
```
gradlew.bat run
```

---

## Datos quemados y casos de prueba

La clase `Main` ejecuta las siguientes pruebas automáticamente:

| # | Prueba | Resultado esperado |
|---|--------|--------------------|
| 1 | Registro de usuarios (Clásico y Premium) | Se registran 3 usuarios correctamente |
| 2 | Autenticación con credenciales correctas e incorrectas | Carlos se autentica; intentos fallidos muestran error |
| 3 | Creación de tareas y recordatorios | Ana crea 2 tareas + 1 recordatorio; Carlos crea 2 tareas + 1 recordatorio |
| 4 | Cambio de estado de tareas | Tareas cambian a EN_PROGRESO, COMPLETADA, CANCELADA |
| 5 | Compartir tareas entre usuarios | Ana comparte con Carlos; Carlos comparte con Ana y María |
| 6 | Límite de tareas para usuario clásico | María alcanza el límite de 5 tareas activas; la 6ta falla |
| 7 | Listado general (polimorfismo) | Se muestran tareas y recordatorios con su información diferenciada |
| 8 | Alertas de recordatorios | Se activan alertas con fecha para cada recordatorio |

### Formato de datos de usuario
- **Nombre:** texto (ej. "Ana Lopez")
- **Correo:** email válido (ej. "ana@mail.com")
- **Tipo de usuario:** Clásico o Premium

---

## Principios de POO aplicados

- **Herencia:** `Tarea` y `Recordatorio` extienden `Elemento`; `UsuarioClasico` y `UsuarioPremium` extienden `Usuario`.
- **Polimorfismo:** `mostrarInfo()` se comporta diferente en `Tarea` y `Recordatorio`; `crearElemento()` y `compartirTarea()` varían según el tipo de usuario.
- **Encapsulamiento:** atributos privados con getters/setters; lógica interna protegida.
- **Abstracción:** `Elemento` y `Usuario` son clases abstractas; `Autenticable` es una interfaz.
