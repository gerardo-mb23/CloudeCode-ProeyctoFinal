package com.taskapp;

import com.taskapp.model.Estado;
import com.taskapp.model.Prioridad;
import com.taskapp.model.Recordatorio;
import com.taskapp.model.Tarea;
import com.taskapp.model.Usuario;
import com.taskapp.model.UsuarioClasico;
import com.taskapp.model.UsuarioPremium;
import com.taskapp.service.GestorTareas;
import java.time.LocalDate;

/**
 * Clase principal que demuestra el funcionamiento del sistema de gestion de tareas colaborativas
 * utilizando datos quemados (hardcoded) para verificar los requisitos del primer entregable.
 */
public class Main {

  /** Punto de entrada de la aplicacion. Ejecuta todas las pruebas con datos quemados. */
  public static void main(String[] args) {
    GestorTareas gestor = new GestorTareas();

    System.out.println("========================================");
    System.out.println("  SISTEMA DE GESTION DE TAREAS");
    System.out.println("  COLABORATIVAS - ENTREGABLE 1");
    System.out.println("========================================\n");

    // ---- 1. Registro de usuarios (herencia y polimorfismo) ----
    System.out.println("--- 1. Registro de usuarios ---");
    UsuarioClasico ana = new UsuarioClasico("Ana Lopez", "ana@mail.com", "ana123");
    UsuarioPremium carlos = new UsuarioPremium("Carlos Ramirez", "carlos@mail.com", "carlos456");
    UsuarioClasico maria = new UsuarioClasico("Maria Garcia", "maria@mail.com", "maria789");

    gestor.registrarUsuario(ana);
    gestor.registrarUsuario(carlos);
    gestor.registrarUsuario(maria);

    // ---- 2. Autenticacion (interfaz Autenticable) ----
    System.out.println("\n--- 2. Autenticacion ---");
    Usuario autenticado = gestor.autenticarUsuario("carlos@mail.com", "carlos456");
    gestor.autenticarUsuario("ana@mail.com", "wrongpass");
    gestor.autenticarUsuario("noexiste@mail.com", "123");

    if (autenticado != null) {
      System.out.println("  Usuario autenticado: " + autenticado.getNombre());
    }

    // ---- 3. Creacion de tareas y recordatorios (abstraccion) ----
    System.out.println("\n--- 3. Creacion de elementos ---");

    Tarea tarea1 = new Tarea("Disenar diagrama UML", "Crear diagrama de clases", Prioridad.ALTA);
    Tarea tarea2 = new Tarea("Implementar modelo", "Codificar clases en Java", Prioridad.MEDIA);
    Tarea tarea3 = new Tarea("Escribir README", "Documentar el proyecto", Prioridad.BAJA);
    Tarea tarea4 = new Tarea("Configurar Gradle", "Setup del proyecto", Prioridad.MEDIA);

    Recordatorio rec1 = new Recordatorio(
        "Reunion de equipo", "Reunion semanal del proyecto",
        Prioridad.ALTA, LocalDate.of(2026, 4, 15));
    Recordatorio rec2 = new Recordatorio(
        "Fecha limite entregable", "Entregar primer avance",
        Prioridad.ALTA, LocalDate.of(2026, 4, 30));

    // Ana (clasica) crea elementos
    ana.crearElemento(tarea1);
    ana.crearElemento(tarea2);
    ana.crearElemento(rec1);

    // Carlos (premium) crea elementos
    carlos.crearElemento(tarea3);
    carlos.crearElemento(tarea4);
    carlos.crearElemento(rec2);

    // Demostrar acceso premium
    System.out.println();
    carlos.accesoCompleto();

    // ---- 4. Cambio de estado (encapsulamiento) ----
    System.out.println("\n--- 4. Cambio de estado de tareas ---");
    tarea1.cambiarEstado(Estado.EN_PROGRESO);
    tarea2.cambiarEstado(Estado.EN_PROGRESO);
    tarea3.cambiarEstado(Estado.COMPLETADA);
    tarea4.cambiarEstado(Estado.CANCELADA);

    // ---- 5. Compartir tareas (colaboracion) ----
    System.out.println("\n--- 5. Compartir tareas ---");
    ana.compartirTarea(tarea1, carlos);
    carlos.compartirTarea(tarea3, ana);
    carlos.compartirTarea(tarea3, maria);

    // Intentar compartir tarea que no posee
    maria.compartirTarea(tarea4, ana);

    // Intentar compartir tarea ya compartida
    carlos.compartirTarea(tarea3, ana);

    // ---- 6. Limite de tareas para usuario clasico ----
    System.out.println("\n--- 6. Prueba de limite de tareas (usuario clasico) ---");
    for (int i = 1; i <= 5; i++) {
      Tarea extra = new Tarea("Tarea extra " + i, "Descripcion " + i, Prioridad.BAJA);
      maria.crearElemento(extra);
    }
    // Esta deberia fallar por el limite
    Tarea tareaExcedente = new Tarea("Tarea que excede", "No deberia crearse", Prioridad.ALTA);
    maria.crearElemento(tareaExcedente);

    // ---- 7. Polimorfismo: mostrar todos los elementos ----
    gestor.mostrarTodosLosElementos();

    // ---- 8. Alertas de recordatorios ----
    gestor.activarAlertasRecordatorios();

    System.out.println("\n========================================");
    System.out.println("  FIN DE LA DEMOSTRACION");
    System.out.println("========================================");
  }
}
