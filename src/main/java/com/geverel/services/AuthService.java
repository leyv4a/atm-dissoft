package com.geverel.services;

import com.geverel.database.DatabaseConnection;
import com.geverel.models.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AuthService {

  public Usuario login(String tarjeta, String nip) {

    String sql = """
                SELECT u.id,
                       u.nombre,
                       u.numero_tarjeta,
                       c.saldo
                FROM usuarios u
                JOIN cuentas c
                ON u.id = c.usuario_id
                WHERE u.numero_tarjeta = ?
                AND u.nip = ?
                """;

    try (
            Connection connection =
                    DatabaseConnection.connect();

            PreparedStatement statement =
                    connection.prepareStatement(sql)
    ) {

      statement.setString(1, tarjeta);
      statement.setString(2, nip);

      ResultSet result =
              statement.executeQuery();

      if (result.next()) {

        return new Usuario(
                result.getInt("id"),
                result.getString("nombre"),
                result.getString("numero_tarjeta"),
                result.getDouble("saldo")
        );
      }

    } catch (Exception e) {

      e.printStackTrace();
    }

    return null;
  }
}