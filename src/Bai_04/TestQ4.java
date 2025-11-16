package Bai_04;

import javax.swing.JFrame;

public class TestQ4 {
    public static void main(String[] args) {
        
        JFrame application = new JFrame();
        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        DrawPanelQ4b panel = new DrawPanelQ4b();
        
        application.add(panel);
        application.setSize(300, 300);
        application.setVisible(true);
    }
}