package com.geverel.ui;

import javax.swing.*;
import java.awt.*;
import com.geverel.ui.RetiroFrame;
import com.geverel.models.Usuario;
public class MenuFrame extends JFrame {
  private Usuario usuario;
  private JButton retiroButton;
  private JButton salirButton;

  public MenuFrame(Usuario usuario) {

    this.usuario = usuario;

    setTitle("ATM - Menú Principal");
    setSize(400, 300);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);

    JPanel panel = new JPanel();
    panel.setLayout(null);

    JLabel tituloLabel = new JLabel("Menú Principal");
    tituloLabel.setFont(new Font("Arial", Font.BOLD, 20));
    tituloLabel.setBounds(110, 30, 200, 30);
    panel.add(tituloLabel);

    retiroButton = new JButton("Retiro de efectivo");
    retiroButton.setBounds(100, 100, 200, 40);
    panel.add(retiroButton);

    salirButton = new JButton("Salir");
    salirButton.setBounds(100, 160, 200, 40);
    panel.add(salirButton);

    add(panel);

    salirButton.addActionListener(e -> System.exit(0));

    retiroButton.addActionListener(e -> {

      new RetiroFrame(usuario);

    });

    setVisible(true);
  }
}