package Bai_01;

import javax.swing.JOptionPane;

public class GreetName {

    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("What is your name?");
        
        String message = "Welcome, " + name + ", to Java Programming!";
        
        JOptionPane.showMessageDialog(null, message);
    }
}