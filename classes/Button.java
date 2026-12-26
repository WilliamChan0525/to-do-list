package classes;

import javax.swing.*;
import java.awt.*;

public class Button extends JPanel {

    JButton buttonAdd;
    JButton buttonClear;

    public Button() {
        this.setBackground(Color.ORANGE);
        this.setPreferredSize(new Dimension(700, 80));
        this.setLayout(new GridLayout());

        buttonAdd = new JButton("Add List");
        buttonAdd.setPreferredSize(new Dimension(350, 30));
        buttonAdd.setFocusable(false);
        buttonAdd.setFont(new Font("Courier New", Font.BOLD, 20));
        buttonAdd.setBorder(BorderFactory.createEmptyBorder());

        buttonClear = new JButton("Clear");
        buttonClear.setPreferredSize(new Dimension(350, 60));
        buttonClear.setFocusable(false);
        buttonClear.setFont(new Font("Courier New", Font.BOLD, 20));

        this.add(buttonAdd);
        this.add(buttonClear);
    }

    public JButton getButtonAdd() {
        return buttonAdd;
    }

    public JButton getButtonClear(){
        return buttonClear;
    }
}