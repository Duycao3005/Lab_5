package Bai_03;

import java.awt.Graphics;
import javax.swing.JPanel;

public class DrawPanelQ3 extends JPanel {
    private static final int STEPS = 15;
    
    @Override
    public void paintComponent(Graphics g) {
        
        super.paintComponent(g);
        
        int width = getWidth();
        int height = getHeight();

        double stepX = (double) width / STEPS;
        double stepY = (double) height / STEPS;

        // Loop 'STEPS' times to draw the lines
        for (int i = 0; i <= STEPS; i++) {    
            //Logic for points on the two main diagonals
            int x1 = (int) (i * stepX);
            int y1 = (int) (i * stepY);
            
            int x2 = (int) (i * stepX);
            int y2 = height - (int) (i * stepY);

            //Draw the four fans

            // Q3(a): Top-left fan
            g.drawLine(0, 0, x2, y2);
            
            // Q3(b): Top-right fan 
            g.drawLine(width, 0, x1, y1);
            
            // Q3(b): Bottom-left fan 
            g.drawLine(0, height, x1, y1);
            
            // Q3(b): Bottom-right fan 
            g.drawLine(width, height, x2, y2);
        }
    }
}
