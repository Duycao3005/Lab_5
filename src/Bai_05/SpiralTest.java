package Bai_05;

import javax.swing.JFrame;

public class SpiralTest {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Question 5: Spirals (Corrected)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        SpiralPanel spiralPanel = new SpiralPanel();
        frame.add(spiralPanel);

        frame.setSize(600, 400); 
        frame.setVisible(true);
    }
}