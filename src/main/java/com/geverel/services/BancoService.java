package com.geverel.services;

import com.geverel.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BancoService {

  public boolean retirarDinero(int usuarioId, double monto) {

    String sql = """
                UPDATE cuentas
                SET saldo = saldo - ?
                WHERE usuario_id = ?
                AND saldo >= ?
                """;

    try (
            Connection connection =
                    DatabaseConnection.connect();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
    ) {

      statement.setDouble(1, monto);
      statement.setInt(2, usuarioId);
      statement.setDouble(3, monto);

      int rows = statement.executeUpdate();

      return rows > 0;

    } catch (Exception e) {

      e.printStackTrace();
      return false;
    }
  }

  public void registrarTransaccion(
          int cuentaId,
          double monto
  ) {

    String sql = """
                INSERT INTO transacciones
                (
                    cuenta_id,
                    tipo,
                    monto,
                    fecha,
                    ubicacion_cajero
                )
                VALUES (?, ?, ?, datetime('now'), ?)
                """;

    try (
            Connection connection =
                    DatabaseConnection.connect();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
    ) {

      statement.setInt(1, cuentaId);
      statement.setString(2, "RETIRO");
      statement.setDouble(3, monto);
      statement.setString(4, "ATM Principal");

      statement.executeUpdate();

    } catch (Exception e) {

      e.printStackTrace();
    }
  }
}