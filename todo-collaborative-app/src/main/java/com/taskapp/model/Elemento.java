package com.taskapp.model;

/**
 * Clase abstracta que representa un elemento generico del sistema. Sirve como base para tareas y
 * recordatorios, aplicando el principio de herencia.
 */
public abstract class Elemento {

  private static int contadorId = 0;

  private final int id;
  private String titulo;
  private String descripcion;
  private Prioridad prioridad;

  /**
   * Crea un nuevo elemento con los datos proporcionados.
   *
   * @param titulo el titulo del elemento
   * @param descripcion la descripcion del elemento
   * @param prioridad la prioridad asignada al elemento
   */
  protected Elemento(String titulo, String descripcion, Prioridad prioridad) {
    this.id = ++contadorId;
    this.titulo = titulo;
    this.descripcion = descripcion;
    this.prioridad = prioridad;
  }

  /**
   * Muestra la informacion del elemento en consola. Cada subclase define su propia implementacion.
   */
  public abstract void mostrarInfo();

  public int getId() {
    return id;
  }

  public String getTitulo() {
    return titulo;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public String getDescripcion() {
    return descripcion;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public Prioridad getPrioridad() {
    return prioridad;
  }

  public void setPrioridad(Prioridad prioridad) {
    this.prioridad = prioridad;
  }

  /** Reinicia el contador de IDs. Util para pruebas. */
  public static void reiniciarContador() {
    contadorId = 0;
  }
}
