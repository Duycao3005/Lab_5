package Bai_02;

import java.awt.Graphics;
import javax.swing.JPanel;


public class DrawPanel extends JPanel {

    @Override
    public void paintComponent(Graphics g) {
        
        super.paintComponent(g);
        
        int width = getWidth();
        int height = getHeight();

        // 1. Vertical line (center)
        g.drawLine(width / 2, 0, width / 2, height);
        
        // 2. Horizontal line (center)
        g.drawLine(0, height / 2, width, height / 2);
        
        // 3. Diagonal line (top-left to bottom-right)
        g.drawLine(0, 0, width, height);
        
        // 4. Diagonal line (top-right to bottom-left)
        g.drawLine(width, 0, 0, height);
    }
}
