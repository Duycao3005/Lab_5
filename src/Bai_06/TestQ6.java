package Bai_06;

import javax.swing.JFrame;

public class TestQ6 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Question 6: Concentric Circles");
        DrawingPanel circlePanel = new DrawingPanel();

        frame.add(circlePanel); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);       
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}