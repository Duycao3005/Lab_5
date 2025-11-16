package Bai_03;

import javax.swing.JFrame;

public class DrawPanelTestQ3 {
    public static void main(String[] args) {
        // Create a new window
        JFrame application = new JFrame();

        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DrawPanelQ3 panel = new DrawPanelQ3();
        application.add(panel);
        application.setSize(300, 300);
        application.setVisible(true);
    }
}