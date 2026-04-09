package com.taskapp.model;

/**
 * Representa una tarea dentro del sistema de gestion colaborativa. Extiende de {@link Elemento} y
 * agrega el manejo de estado.
 */
public class Tarea extends Elemento {

  private Estado estado;

  /**
   * Crea una nueva tarea con estado inicial PENDIENTE.
   *
   * @param titulo el titulo de la tarea
   * @param descripcion la descripcion de la tarea
   * @param prioridad la prioridad asignada
   */
  public Tarea(String titulo, String descripcion, Prioridad prioridad) {
    super(titulo, descripcion, prioridad);
    this.estado = Estado.PENDIENTE;
  }

  /**
   * Cambia el estado de la tarea.
   *
   * @param nuevoEstado el nuevo estado a asignar
   */
  public void cambiarEstado(Estado nuevoEstado) {
    System.out.println(
        "  [Tarea #" + getId() + "] Estado cambiado: " + this.estado + " -> " + nuevoEstado);
    this.estado = nuevoEstado;
  }

  public Estado getEstado() {
    return estado;
  }

  @Override
  public void mostrarInfo() {
    System.out.println("  [TAREA] ID: " + getId());
    System.out.println("    Titulo:      " + getTitulo());
    System.out.println("    Descripcion: " + getDescripcion());
    System.out.println("    Prioridad:   " + getPrioridad() + " (" + getPrioridad().getColor() + ")");
    System.out.println("    Estado:      " + estado);
  }
}
