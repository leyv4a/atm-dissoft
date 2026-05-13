package com.geverel.ui;

import com.geverel.models.Usuario;
import com.geverel.services.BancoService;

import javax.swing.*;
import java.awt.*;

public class RetiroFrame extends JFrame {

  private Usuario usuario;

  private JTextField montoField;
  private JButton retirarButton;

  public RetiroFrame(Usuario usuario) {

    this.usuario = usuario;

    setTitle("ATM - Retiro de Efectivo");
    setSize(400, 320);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setResizable(false);

    JPanel panel = new JPanel();
    panel.setLayout(null);

    JLabel tituloLabel = new JLabel("Retiro de Efectivo");
    tituloLabel.setFont(new Font("Arial", Font.BOLD, 20));
    tituloLabel.setBounds(90, 20, 250, 30);
    panel.add(tituloLabel);

    JLabel nombreLabel = new JLabel(
            "Usuario: " + usuario.getNombre()
    );
    nombreLabel.setBounds(40, 60, 300, 25);
    panel.add(nombreLabel);

    JLabel saldoLabel = new JLabel(
            "Saldo disponible: $" + usuario.getSaldo()
    );
    saldoLabel.setBounds(40, 85, 300, 25);
    panel.add(saldoLabel);

    JLabel montoLabel = new JLabel("Ingrese el monto:");
    montoLabel.setBounds(40, 125, 150, 25);
    panel.add(montoLabel);

    montoField = new JTextField();
    montoField.setBounds(40, 155, 300, 30);
    panel.add(montoField);

    retirarButton = new JButton("Retirar");
    retirarButton.setBounds(120, 210, 140, 35);
    panel.add(retirarButton);

    add(panel);

    retirarButton.addActionListener(e -> {

      try {

        double monto =
                Double.parseDouble(
                        montoField.getText()
                );

        if (monto <= 0) {

          JOptionPane.showMessageDialog(
                  this,
                  "Monto inválido"
          );

          return;
        }

        if (monto > usuario.getSaldo()) {

          JOptionPane.showMessageDialog(
                  this,
                  "Saldo insuficiente"
          );

          return;
        }

        BancoService bancoService =
                new BancoService();

        boolean retiroExitoso =
                bancoService.retirarDinero(
                        usuario.getId(),
                        monto
                );

        if (retiroExitoso) {

          usuario.setSaldo(
                  usuario.getSaldo() - monto
          );

          bancoService.registrarTransaccion(
                  usuario.getId(),
                  monto
          );

          JOptionPane.showMessageDialog(
                  this,
                  "Retire su efectivo"
          );

          new ComprobanteFrame(
                  usuario,
                  monto
          );

          dispose();

        } else {

          JOptionPane.showMessageDialog(
                  this,
                  "No se pudo realizar el retiro"
          );
        }

      } catch (Exception ex) {

        JOptionPane.showMessageDialog(
                this,
                "Ingrese un monto válido"
        );
      }
    });

    setVisible(true);
  }
}