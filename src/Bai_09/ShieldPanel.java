package Bai_09;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Polygon;
import javax.swing.JPanel;

public class ShieldPanel extends JPanel {

    public ShieldPanel() {
        this.setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Find the center of the panel
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // --- 1. Calculate Radii ---
        int panelMinSize = Math.min(getWidth() - 40, getHeight() - 40);
        
        // Define the 4 radii. We'll make 4 rings of equal thickness.
        int outerRedRadius = panelMinSize / 2;
        int whiteRadius = (int) (outerRedRadius * 0.75);
        int innerRedRadius = (int) (outerRedRadius * 0.50);
        int blueRadius = (int) (outerRedRadius * 0.25);

        //2. Draw Circles (from back to front)

        // Outer Red Circle
        g.setColor(Color.RED);
        g.fillOval(centerX - outerRedRadius, centerY - outerRedRadius, outerRedRadius * 2, outerRedRadius * 2);

        // White Circle
        g.setColor(Color.WHITE);
        g.fillOval(centerX - whiteRadius, centerY - whiteRadius, whiteRadius * 2, whiteRadius * 2);

        // Inner Red Circle
        g.setColor(Color.RED);
        g.fillOval(centerX - innerRedRadius, centerY - innerRedRadius, innerRedRadius * 2, innerRedRadius * 2);

        // Inner Blue Circle
        g.setColor(Color.BLUE);
        g.fillOval(centerX - blueRadius, centerY - blueRadius, blueRadius * 2, blueRadius * 2);

        // --- 3. Draw the Star ---
        g.setColor(Color.WHITE);
        
        // A 5-pointed star is a Polygon. We need to find the 5 vertices.
        int starRadius = blueRadius; // Star points will touch the edge of the blue circle
        int[] xPoints = new int[5];
        int[] yPoints = new int[5];

        // Calculate the 5 vertex points
        for (int i = 0; i < 5; i++) {
            double angle = Math.toRadians(-90 + (i * 72));
            xPoints[i] = (int) (centerX + starRadius * Math.cos(angle));
            yPoints[i] = (int) (centerY + starRadius * Math.sin(angle));
        }

        // Create a Polygon object
        Polygon star = new Polygon();

        star.addPoint(xPoints[0], yPoints[0]); // Point 1 (Top)
        star.addPoint(xPoints[2], yPoints[2]); // Point 3
        star.addPoint(xPoints[4], yPoints[4]); // Point 5
        star.addPoint(xPoints[1], yPoints[1]); // Point 2
        star.addPoint(xPoints[3], yPoints[3]); // Point 4

        // Draw the filled star
        g.fillPolygon(star);
    }
}
