package com.furniture.ui;
import javax.swing.*;
import java.awt.*;
public class DrawingPanel extends JPanel {
    public DrawingPanel() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("Drawing Area (2D/3D Visualization)", 50, 50);
    }
}
