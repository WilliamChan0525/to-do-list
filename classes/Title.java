package classes;

import javax.swing.*;
import java.awt.*;

public class Title extends JPanel{

    public Title(){
        this.setBackground(Color.ORANGE);
        this.setPreferredSize(new Dimension(700,70));

        JLabel titleText = new JLabel("TO DO LIST");
        titleText.setPreferredSize(new Dimension(400, 60));
        titleText.setHorizontalAlignment(JLabel.CENTER);
        titleText.setVerticalAlignment(JLabel.CENTER);
        titleText.setFont(new Font("Courier New", Font.BOLD, 40));

        this.add(titleText);
    }
}
