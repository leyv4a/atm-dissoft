package com.geverel.ui;

import com.geverel.models.Usuario;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ComprobanteFrame extends JFrame {

  public ComprobanteFrame(
          Usuario usuario,
          double montoRetirado
  ) {

    setTitle("Comprobante ATM");
    setSize(400, 350);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setResizable(false);

    JPanel panel = new JPanel();
    panel.setLayout(null);

    JLabel tituloLabel =
            new JLabel("COMPROBANTE ATM");

    tituloLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
    );

    tituloLabel.setBounds(80, 20, 250, 30);

    panel.add(tituloLabel);

    JLabel usuarioLabel =
            new JLabel(
                    "Usuario: " +
                            usuario.getNombre()
            );

    usuarioLabel.setBounds(40, 80, 300, 25);

    panel.add(usuarioLabel);

    JLabel montoLabel =
            new JLabel(
                    "Monto retirado: $" +
                            montoRetirado
            );

    montoLabel.setBounds(40, 120, 300, 25);

    panel.add(montoLabel);

    JLabel saldoLabel =
            new JLabel(
                    "Saldo restante: $" +
                            usuario.getSaldo()
            );

    saldoLabel.setBounds(40, 160, 300, 25);

    panel.add(saldoLabel);

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern(
                    "yyyy-MM-dd HH:mm:ss"
            );

    JLabel fechaLabel =
            new JLabel(
                    "Fecha: " +
                            LocalDateTime.now()
                                    .format(formatter)
            );

    fechaLabel.setBounds(40, 200, 300, 25);

    panel.add(fechaLabel);

    JButton cerrarButton =
            new JButton("Cerrar");

    cerrarButton.setBounds(120, 250, 140, 35);

    panel.add(cerrarButton);

    cerrarButton.addActionListener(e -> dispose());

    add(panel);

    setVisible(true);
  }
}