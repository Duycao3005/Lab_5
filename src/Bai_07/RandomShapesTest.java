package Bai_07;

import javax.swing.JFrame;

public class RandomShapesTest {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Question 7: Random Shapes");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        RandomShapesPanel panel = new RandomShapesPanel();
        frame.add(panel);

        frame.setSize(500, 500); // A 500x500 window
        frame.setVisible(true);
    }
}