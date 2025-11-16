package Bai_08;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;


public class BarChartPanel extends JPanel {
    
    private int[] barLengths; 
    
    private Color[] colors = {
        Color.BLACK,
        new Color(153, 102, 204),
        Color.MAGENTA,
        new Color(110, 220, 100),
        Color.CYAN
    };

    public BarChartPanel(int[] lengths) {
        this.barLengths = lengths;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int barHeight = 20; // Height of each bar
        int spacing = 10;   // Space between bars
        int x = 20;
        int y = 20;

        // Loop through all the bar lengths
        for (int i = 0; i < barLengths.length; i++) {            
            g.setColor(colors[i % colors.length]);
            g.fillRect(x, y, barLengths[i], barHeight);           
            y += barHeight + spacing;
        }
    }
}