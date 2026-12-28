import javax.swing.*;
import java.awt.*;

public class example {
    public static void main(String[] args) {
        // Container: top-level window
        JFrame frame = new JFrame("Swing Example");
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Container: intermediate panel with layout manager
        JPanel panel = new JPanel(new FlowLayout());

        // Components: interactive/display controls
        JLabel label = new JLabel("Name:");
        JTextField textField = new JTextField(15);
        JButton submitButton = new JButton("Submit");

        // Adding components into the container
        panel.add(label);
        panel.add(textField);
        panel.add(submitButton);

        // Adding panel container to the frame container
        frame.add(panel);
        frame.setVisible(true);
    }
}



