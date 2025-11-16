package Bai_06;

import java.awt.Graphics;
import javax.swing.JPanel;

public class DrawingPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. Find the center of the JPanel
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        int numCircles = 12;
        int baseRadius = 10;

        // 2. Loop 12 times to draw 12 circles
        for (int i = 1; i <= numCircles; i++) {
            
            int radius = i * baseRadius;
            
            int diameter = radius * 2;

            int x = centerX - radius;
            int y = centerY - radius;

            g.drawOval(x, y, diameter, diameter);
        }
    }
}
