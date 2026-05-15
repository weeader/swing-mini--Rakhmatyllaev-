package todoapp;

import javax.swing.*;
import java.awt.*;


public class TodoFrame extends JFrame {

    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> taskList = new JList<>(model);
    private final JTextField inputField = new JTextField();
    private final JButton addButton = new JButton("Добавить");

    public TodoFrame() {
        setTitle("To-Do List — Элмар Рахматыллаев");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

    


    JPanel topPanel = new JPanel(new BorderLayout(6, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);
 
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(6, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);
 
        addButton.addActionListener(e -> addTask());
 
        inputField.addActionListener(e -> addTask());
 
        taskList.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        model.remove(index);
                    }
                }
            }
        });
 
        setVisible(true);
    }
 
    private void addTask() {
        String text = inputField.getText().trim();
        if (!text.isEmpty()) {
            model.addElement(text);
            inputField.setText("");
            inputField.requestFocus();
        }
    }
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoFrame::new);
    }
}