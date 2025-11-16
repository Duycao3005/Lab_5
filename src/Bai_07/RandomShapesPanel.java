package Bai_07;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;
import javax.swing.JPanel;

public class RandomShapesPanel extends JPanel {

    private Random random = new Random();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int panelWidth = getWidth();
        int panelHeight = getHeight();
        for (int i = 0; i < 10; i++) {
            
   
            int r = random.nextInt(256);
            int gr = random.nextInt(256);
            int b = random.nextInt(256);
            g.setColor(new Color(r, gr, b));

            int x = random.nextInt(panelWidth);
            int y = random.nextInt(panelHeight);

            int width = random.nextInt(panelWidth / 2);
            int height = random.nextInt(panelHeight / 2);

            if (random.nextBoolean()) {
                g.fillRect(x, y, width, height);
            } else {
                g.fillOval(x, y, width, height);
            }
        }
    }
}
