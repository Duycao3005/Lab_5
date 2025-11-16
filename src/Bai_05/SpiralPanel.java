package Bai_05;

import java.awt.Graphics;
import javax.swing.JPanel;

public class SpiralPanel extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // --- Part (a): Square Spiral ---
        int x1 = getWidth() / 4;
        int y1 = getHeight() / 2;
        int length = 20;
        int step = 20;

        for (int i = 0; i < 20; i++) {
            int newX = x1, newY = y1;
            int direction = i % 4; // 0=Down, 1=Left, 2=Up, 3=Right

            switch (direction) {
                case 0: newY = y1 + length; break;
                case 1: newX = x1 - length; break;
                case 2: newY = y1 - length; break;
                case 3: newX = x1 + length; break;
            }

            g.drawLine(x1, y1, newX, newY);
            x1 = newX;
            y1 = newY;

            // Increase length after every second line
            if (i % 2 == 1) {
                length += step;
            }
        }

        //Part (b): Circular Spiral (Corrected Logic)
        int centerX = getWidth() * 3 / 4;
        int centerY = getHeight() / 2;
        int radius = 10;
        int stepSize = 10;

        int x_bb = centerX - radius;
        int y_bb = centerY - radius;
        int diameter = 2 * radius;

        // Loop 5 times to draw 10 total arcs
        for (int i = 0; i < 5; i++) {
            // 1. Draw the top semicircle
            g.drawArc(x_bb, y_bb, diameter, diameter, 0, 180);
            
            // 2. Prepare for and draw the bottom semicircle
            
            // Move y-coordinate up by one step for the next bounding box
            y_bb -= stepSize; 
            // Diameter increases by 2 * stepSize (radius increases by stepSize)
            diameter += (2 * stepSize); 
            g.drawArc(x_bb, y_bb, diameter, diameter, 180, 180);

            // 3. Prepare for the *next* top semicircle
            
            // Move x-coordinate left by 2 * stepSize
            x_bb -= (2 * stepSize); 
            // Move y-coordinate up by one step
            y_bb -= stepSize; 
            // Diameter increases again
            diameter += (2 * stepSize); 
        }
    }
}