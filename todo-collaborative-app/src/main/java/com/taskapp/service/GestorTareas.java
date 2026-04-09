package com.taskapp.service;

import com.taskapp.model.Elemento;
import com.taskapp.model.Recordatorio;
import com.taskapp.model.Tarea;
import com.taskapp.model.Usuario;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio central que gestiona los usuarios y la logica de negocio del sistema de tareas
 * colaborativas.
 */
public class GestorTareas {

  private final List<Usuario> usuarios;

  /** Crea una nueva instancia del gestor de tareas. */
  public GestorTareas() {
    this.usuarios = new ArrayList<>();
  }

  /**
   * Registra un nuevo usuario en el sistema.
   *
   * @param usuario el usuario a registrar
   */
  public void registrarUsuario(Usuario usuario) {
    usuarios.add(usuario);
    System.out.println("[Sistema] Usuario registrado: " + usuario.getNombre()
        + " (" + usuario.getTipoUsuario() + ")");
  }

  /**
   * Autentica un usuario buscando coincidencia de credenciales.
   *
   * @param email el correo electronico
   * @param password la contrasena
   * @return el usuario autenticado, o {@code null} si no se encontro
   */
  public Usuario autenticarUsuario(String email, String password) {
    for (Usuario usuario : usuarios) {
      if (usuario.autenticar(email, password)) {
        System.out.println("[Sistema] Autenticacion exitosa: " + usuario.getNombre());
        return usuario;
      }
    }
    System.out.println("[Sistema] Autenticacion fallida para: " + email);
    return null;
  }

  /**
   * Muestra todos los elementos de todos los usuarios registrados, demostrando polimorfismo al
   * invocar {@link Elemento#mostrarInfo()} sobre tareas y recordatorios.
   */
  public void mostrarTodosLosElementos() {
    System.out.println("\n========================================");
    System.out.println("  LISTADO GENERAL DE ELEMENTOS");
    System.out.println("========================================");
    for (Usuario usuario : usuarios) {
      usuario.listarElementos();
    }
  }

  /**
   * Muestra las alertas de todos los recordatorios de todos los usuarios.
   */
  public void activarAlertasRecordatorios() {
    System.out.println("\n--- Alertas de recordatorios ---");
    for (Usuario usuario : usuarios) {
      for (Elemento elemento : usuario.getElementos()) {
        if (elemento instanceof Recordatorio recordatorio) {
          recordatorio.activarAlerta();
        }
      }
    }
  }

  public List<Usuario> getUsuarios() {
    return usuarios;
  }
}
