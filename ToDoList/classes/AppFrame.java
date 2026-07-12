package classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AppFrame extends JFrame{
    Title title;
    Button button;
    List list;
    Task task;
    JButton buttonAdd;
    JButton buttonClear;
    JScrollPane scrollPane;

    public AppFrame(){
        super("To Do List App");

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(700,700);
        this.setLayout(new BorderLayout());

        title = new Title();
        button = new Button();
        list = new List();

        scrollPane = new JScrollPane(list, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        this.add(title, BorderLayout.NORTH);
        this.add(button, BorderLayout.SOUTH);
        this.getContentPane().add(scrollPane);


        buttonAdd = button.getButtonAdd();
        buttonClear = button.getButtonClear();

        addListeners();
        clearListeners();

        this.setVisible(true);
    }


    public void addListeners(){
        buttonAdd.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                task = new Task();
                list.add(task);
                list.setPreferredSize(new Dimension(700, list.getComponentCount() * 100));
                revalidate();
                repaint();

            }
        });
    }

    public void clearListeners(){
        buttonClear.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                for (int i = list.getComponentCount() - 1; i >= 0; i--) {
                    Component component = list.getComponent(i);

                    task = (Task) component;

                    if (task.isDone()) {
                        list.remove(task);
                    }

                }

                list.setPreferredSize(new Dimension(700, list.getComponentCount() * 100));
                revalidate();
                repaint();
            }
        });
    }




}



