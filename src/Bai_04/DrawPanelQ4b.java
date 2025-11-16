package Bai_04;

import java.awt.Graphics;
import javax.swing.JPanel;

/**
 * This panel solves Question 4(b).
 * This is the corrected version to match the PDF image.
 */
public class DrawPanelQ4b extends JPanel {

    private static final int STEPS = 15;

    @Override
    public void paintComponent(Graphics g) {
        
        super.paintComponent(g);
        
        int width = getWidth();
        int height = getHeight();

        double stepX = (double) width / STEPS;
        double stepY = (double) height / STEPS;

        int i = 0; 
        
        while (i <= STEPS) {
            
            // --- Coordinates ---
            // 'i' moves from 0 to width/height
            int x_i = (int) (i * stepX);
            int y_i = (int) (i * stepY);
            
            // 'si' (STEPS - i) moves from width/height to 0
            int x_si = (int) ((STEPS - i) * stepX);
            int y_si = (int) ((STEPS - i) * stepY);

            
            // --- Draw the four corners ---

            // 1. Bottom-Left Corner (This one was correct in your image)
            // Connects: Left Edge (moving down) -> Bottom Edge (moving right)
            g.drawLine(0, y_si, x_i, height);

            // 2. Top-Right Corner (This one was also correct in your image)
            // Connects: Top Edge (moving right) -> Right Edge (moving down)
            g.drawLine(x_i, 0, width, y_si);

            // 3. Top-Left Corner (CHECK THIS LINE)
            // Connects: Top Edge (moving left) -> Left Edge (moving down)
            g.drawLine(x_si, 0, 0, y_i);

            // 4. Bottom-Right Corner (CHECK THIS LINE)
            // Connects: Right Edge (moving down) -> Bottom Edge (moving left)
            g.drawLine(width, y_i, x_si, height);
            
            i++;
        }
    }
}