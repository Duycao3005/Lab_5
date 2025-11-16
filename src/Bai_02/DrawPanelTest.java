package Bai_02;

import javax.swing.JFrame;

public class DrawPanelTest {

    public static void main(String[] args) {
        
        // 1. Create a new JFrame (the window)
        JFrame application = new JFrame();
        
        // 2. Set what happens when the window is closed
        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // 3. Create an instance of our custom panel
        DrawPanel panel = new DrawPanel();
        
        // 4. Add the panel to the frame's content pane
        application.add(panel);
        
        // 5. Set the size of the window
        application.setSize(300, 300);
        
        // 6. Make the window visible
        application.setVisible(true);
    }
}