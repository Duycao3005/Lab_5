package Bai_08;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class BarChartApp {
    public static void main(String[] args) {
        
        int numBars = 5;
        int[] barLengths = new int[numBars];

        // 1. Read all five integer numbers using dialogs
        for (int i = 0; i < numBars; i++) {
            String input = JOptionPane.showInputDialog(
                null,
                "Enter the length of the bar " + (i + 1) + ":",
                "Input", // Dialog title
                JOptionPane.QUESTION_MESSAGE
            );

            try {
                barLengths[i] = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                barLengths[i] = 10;
                System.err.println("Invalid input. Defaulting bar " + (i+1) + " to 10.");
            }
        }

        JFrame frame = new JFrame("Bar Chart Display");
        
        BarChartPanel chartPanel = new BarChartPanel(barLengths);

        frame.add(chartPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}