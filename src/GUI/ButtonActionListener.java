package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonActionListener implements ActionListener {
    JTextField nameField;

    public ButtonActionListener(JTextField nameField) {
        this.nameField = nameField;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println(e.getActionCommand());
        System.out.println("Button clicked");
        System.out.println("Hello:" + nameField.getText());
    }
}
