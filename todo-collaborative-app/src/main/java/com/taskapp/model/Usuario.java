package com.taskapp.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase abstracta que representa un usuario del sistema. Implementa {@link Autenticable} para la
 * gestion de credenciales. Aplica herencia y polimorfismo al ser extendida por tipos especificos.
 */
public abstract class Usuario implements Autenticable {

  private static int contadorId = 0;

  private final int id;
  private String nombre;
  private String email;
  private String password;
  private final List<Elemento> elementos;

  /**
   * Crea un nuevo usuario con los datos proporcionados.
   *
   * @param nombre el nombre del usuario
   * @param email el correo electronico
   * @param password la contrasena
   */
  protected Usuario(String nombre, String email, String password) {
    this.id = ++contadorId;
    this.nombre = nombre;
    this.email = email;
    this.password = password;
    this.elementos = new ArrayList<>();
  }

  @Override
  public boolean autenticar(String email, String password) {
    return this.email.equals(email) && this.password.equals(password);
  }

  /**
   * Crea un elemento y lo agrega a la lista del usuario. Las subclases pueden sobrescribir para
   * aplicar restricciones.
   *
   * @param elemento el elemento a agregar
   * @return {@code true} si se agrego correctamente
   */
  public abstract boolean crearElemento(Elemento elemento);

  /**
   * Comparte una tarea con otro usuario. Las subclases definen las restricciones de comparticion.
   *
   * @param tarea la tarea a compartir
   * @param destinatario el usuario con el que se comparte
   * @return {@code true} si se compartio correctamente
   */
  public abstract boolean compartirTarea(Tarea tarea, Usuario destinatario);

  /** Muestra todos los elementos del usuario en consola. */
  public void listarElementos() {
    System.out.println("\n--- Elementos de " + nombre + " (" + getTipoUsuario() + ") ---");
    if (elementos.isEmpty()) {
      System.out.println("  (Sin elementos)");
      return;
    }
    for (Elemento elemento : elementos) {
      elemento.mostrarInfo();
      System.out.println();
    }
  }

  /**
   * Retorna el tipo de usuario como texto.
   *
   * @return el nombre del tipo de usuario
   */
  public abstract String getTipoUsuario();

  public int getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public List<Elemento> getElementos() {
    return elementos;
  }

  /** Reinicia el contador de IDs. Util para pruebas. */
  public static void reiniciarContador() {
    contadorId = 0;
  }

  /**
   * Cuenta las tareas activas (no completadas ni canceladas).
   *
   * @return la cantidad de tareas activas
   */
  protected int contarTareasActivas() {
    int count = 0;
    for (Elemento elemento : elementos) {
      if (elemento instanceof Tarea tarea) {
        if (tarea.getEstado() != Estado.COMPLETADA && tarea.getEstado() != Estado.CANCELADA) {
          count++;
        }
      }
    }
    return count;
  }
}
