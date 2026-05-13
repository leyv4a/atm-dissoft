package com.geverel.ui;

import com.geverel.services.AuthService;

import javax.swing.*;
import java.awt.*;
import com.geverel.ui.MenuFrame;
import com.geverel.models.Usuario;

public class LoginFrame extends JFrame {

  private JTextField tarjetaField;
  private JPasswordField nipField;
  private JButton ingresarButton;

  public LoginFrame() {

    setTitle("ATM - Inicio de Sesión");
    setSize(400, 300);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);

    JPanel panel = new JPanel();
    panel.setLayout(null);

    JLabel tituloLabel = new JLabel("Cajero Automático");
    tituloLabel.setFont(new Font("Arial", Font.BOLD, 20));
    tituloLabel.setBounds(100, 20, 200, 30);
    panel.add(tituloLabel);

    JLabel tarjetaLabel = new JLabel("Número de tarjeta:");
    tarjetaLabel.setBounds(40, 80, 150, 25);
    panel.add(tarjetaLabel);

    tarjetaField = new JTextField();
    tarjetaField.setBounds(40, 110, 300, 30);
    panel.add(tarjetaField);

    JLabel nipLabel = new JLabel("NIP:");
    nipLabel.setBounds(40, 150, 150, 25);
    panel.add(nipLabel);

    nipField = new JPasswordField();
    nipField.setBounds(40, 180, 300, 30);
    panel.add(nipField);

    ingresarButton = new JButton("Ingresar");
    ingresarButton.setBounds(130, 225, 120, 30);
    panel.add(ingresarButton);

    add(panel);
    ingresarButton.addActionListener(e -> {

      String tarjeta = tarjetaField.getText();
      String nip = new String(nipField.getPassword());

      AuthService authService = new AuthService();

      Usuario usuario = authService.login(tarjeta, nip);

      if (usuario != null) {

        JOptionPane.showMessageDialog(
                this,
                "Inicio de sesión exitoso"
        );

        dispose();

        new MenuFrame(usuario);

      } else {

        JOptionPane.showMessageDialog(
                this,
                "Tarjeta o NIP incorrecto"
        );
      }
    });
    setVisible(true);
  }
}