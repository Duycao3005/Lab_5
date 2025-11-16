package Bai_09;

import javax.swing.JFrame;

public class ShieldApp {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Captain America's Shield");
        frame.add(new ShieldPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}