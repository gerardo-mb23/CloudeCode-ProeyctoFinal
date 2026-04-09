package com.taskapp.model;

/** Interfaz que define el comportamiento de autenticacion para los usuarios del sistema. */
public interface Autenticable {

  /**
   * Autentica al usuario con las credenciales proporcionadas.
   *
   * @param email el correo electronico del usuario
   * @param password la contrasena del usuario
   * @return {@code true} si las credenciales son validas, {@code false} en caso contrario
   */
  boolean autenticar(String email, String password);
}
