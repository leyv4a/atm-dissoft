package com.geverel.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

  private static final String URL = "jdbc:sqlite:atm.db";

  public static Connection connect() {

    try {
      return DriverManager.getConnection(URL);

    } catch (Exception e) {

      System.out.println("Error de conexión");
      return null;
    }
  }
}