package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Task extends JPanel{

    JTextField textField;
    JButton done;
    boolean checked;

    public Task(){
        this.setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(700, 100));
        this.setMaximumSize(new Dimension(700,100));
        this.setBackground(Color.CYAN);

        checked = false;

        textField = new JTextField();

        this.add(textField, BorderLayout.CENTER);

        done = new JButton("Done");
        done.setPreferredSize(new Dimension(100,100));
        done.setFocusable(false);

        this.add(done, BorderLayout.EAST);

        doneListeners();
    }

    public void doneListeners() {
        done.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                checked = !checked;

                if (checked) {
                    textField.setBackground(Color.GREEN);
                } else {
                    textField.setBackground(Color.WHITE);
                }
            }
        });
    }

    public boolean isDone(){
        return checked;
    }

}
