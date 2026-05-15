package todoapp;

import javax.swing.*;
import java.awt.*;

/**
 * To-Do List — Элмар Рахматыллаев
 * Коммит 1: создан JFrame с полем ввода, кнопкой и пустым списком.
 * Логика добавления и удаления будет добавлена в следующем коммите.
 */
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

        // Панель ввода (сверху)
        JPanel topPanel = new JPanel(new BorderLayout(6, 0));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Список задач (центр)
        taskList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(6, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        // TODO: добавить обработчики событий в следующем коммите

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoFrame::new);
    }
}
