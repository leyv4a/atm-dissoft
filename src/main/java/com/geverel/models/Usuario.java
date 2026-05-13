package com.geverel.models;

public class Usuario {

  private int id;
  private String nombre;
  private String numeroTarjeta;
  private double saldo;

  public Usuario(int id, String nombre, String numeroTarjeta, double saldo) {
    this.id = id;
    this.nombre = nombre;
    this.numeroTarjeta = numeroTarjeta;
    this.saldo = saldo;
  }

  public int getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public String getNumeroTarjeta() {
    return numeroTarjeta;
  }

  public double getSaldo() {
    return saldo;
  }

  public void setSaldo(double saldo) {
    this.saldo = saldo;
  }
}