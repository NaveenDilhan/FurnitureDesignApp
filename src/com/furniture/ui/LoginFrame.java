package com.furniture.ui;
import javax.swing.*;
import java.awt.*;
public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Designer Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JLabel lbl = new JLabel("Login Screen (Implementation Pending)", SwingConstants.CENTER);
        add(lbl);
        JButton btn = new JButton("Login (Bypass)");
        btn.addActionListener(e -> { dispose(); new MainFrame().setVisible(true); });
        add(btn, BorderLayout.SOUTH);
    }
}
