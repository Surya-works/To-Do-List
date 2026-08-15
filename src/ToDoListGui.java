import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ToDoListGui extends JFrame {

    private JPanel taskComponentPanel;

    private JLabel bannerLabel;
    private JLabel subtitleLabel;
    private JLabel taskCounterLabel;

    private JButton addTaskButton;
    private JButton themeButton;

    private boolean darkMode = false;

    private final List<TaskData> tasks = new ArrayList<>();

    // LIGHT THEME

    private final Color LIGHT_BG = new Color(245, 247, 250);
    private final Color LIGHT_CARD = Color.WHITE;
    private final Color LIGHT_TEXT = new Color(30, 30, 30);
    private final Color LIGHT_SECONDARY = new Color(100, 100, 100);
    private final Color LIGHT_BORDER = new Color(220, 220, 220);

    // DARK THEME

    private final Color DARK_BG = new Color(24, 25, 28);
    private final Color DARK_CARD = new Color(43, 45, 49);
    private final Color DARK_TEXT = new Color(245, 245, 245);
    private final Color DARK_SECONDARY = new Color(180, 180, 185);
    private final Color DARK_BORDER = new Color(70, 72, 78);

    // CONSTRUCTOR

    public ToDoListGui() {

        super("To Do List Application");

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setSize(600, 700);

        setLocationRelativeTo(null);

        setResizable(false);

        setLayout(null);

        addGuiComponents();

        loadTasks();

        refreshTasks();

        applyTheme();

        setVisible(true);
    }

    // GUI

    private void addGuiComponents() {

        getContentPane().setBackground(LIGHT_BG);

        // TITLE

        bannerLabel = new JLabel("TO-DO LIST");

        bannerLabel.setFont(
                createFont(
                        "resources/LEMONMILK-Light.otf",
                        28f
                )
        );

        bannerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        bannerLabel.setBounds(
                0,
                20,
                600,
                45
        );

        add(bannerLabel);

        // SUBTITLE

        subtitleLabel = new JLabel(
                "Stay organized. Get things done."
        );

        subtitleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        subtitleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        subtitleLabel.setBounds(
                0,
                58,
                600,
                25
        );

        add(subtitleLabel);

        // COUNTER

        taskCounterLabel = new JLabel(
                "0 tasks remaining"
        );

        taskCounterLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        taskCounterLabel.setBounds(
                30,
                95,
                300,
                25
        );

        add(taskCounterLabel);

        // TASK PANEL

        taskComponentPanel = new JPanel();

        taskComponentPanel.setLayout(
                new BoxLayout(
                        taskComponentPanel,
                        BoxLayout.Y_AXIS
                )
        );

        taskComponentPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );

        // SCROLL PANE

        JScrollPane scrollPane =
                new JScrollPane(
                        taskComponentPanel
                );

        scrollPane.setBounds(
                20,
                125,
                545,
                450
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        LIGHT_BORDER
                )
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane
                .getVerticalScrollBar()
                .setUnitIncrement(16);

        add(scrollPane);

        // ADD BUTTON

        addTaskButton = new JButton(
                "+  ADD TASK"
        );

        addTaskButton.setFont(
                createFont(
                        "resources/LEMONMILK-Light.otf", 16f
                )
        );

        addTaskButton.setBounds(
                20,
                595,
                400,
                50
        );

        styleMainButton(addTaskButton);

        addTaskButton.addActionListener(
                e -> addTask()
        );

        add(addTaskButton);

        // THEME BUTTON

        themeButton = new JButton("☾");

        themeButton.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        22
                )
        );

        themeButton.setBounds(
                435,
                595,
                130,
                50
        );

        styleMainButton(themeButton);

        themeButton.addActionListener(
                e -> toggleTheme()
        );

        add(themeButton);
    }

    // MAIN BUTTON STYLE

    private void styleMainButton(JButton button) {

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setContentAreaFilled(true);

        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );
    }

    // ADD TASK

    private void addTask() {

        String task = JOptionPane.showInputDialog(
                this,
                "Enter your task:",
                "Add Task",
                JOptionPane.PLAIN_MESSAGE
        );

        if (task == null) {
            return;
        }

        task = task.trim();

        if (task.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Task cannot be empty!",
                    "Invalid Task",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String[] priorities = {
                "Low",
                "Medium",
                "High"
        };

        String priority =
                (String) JOptionPane.showInputDialog(
                        this,
                        "Select priority:",
                        "Task Priority",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        priorities,
                        "Medium"
                );

        if (priority == null) {
            priority = "Medium";
        }

        tasks.add(
                new TaskData(
                        task,
                        false,
                        priority
                )
        );

        saveTasks();

        refreshTasks();
    }

    // REFRESH TASKS

    public void refreshTasks() {

        taskComponentPanel.removeAll();

        for (int i = 0; i < tasks.size(); i++) {

            TaskComponent component =
                    new TaskComponent(
                            tasks.get(i),
                            i,
                            this
                    );

            taskComponentPanel.add(component);

            taskComponentPanel.add(
                    Box.createVerticalStrut(8)
            );
        }

        updateCounter();

        taskComponentPanel.revalidate();

        taskComponentPanel.repaint();
    }

    // UPDATE COUNTER

    private void updateCounter() {

        int remaining = 0;

        for (TaskData task : tasks) {

            if (!task.completed) {
                remaining++;
            }
        }

        if (tasks.isEmpty()) {

            taskCounterLabel.setText(
                    "No tasks yet"
            );

        } else if (remaining == 0) {

            taskCounterLabel.setText(
                    "All tasks completed!"
            );

        } else {

            taskCounterLabel.setText(
                    remaining +
                            (
                                    remaining == 1
                                            ? " task remaining"
                                            : " tasks remaining"
                            )
            );
        }
    }

    // DELETE TASK

    public void deleteTask(int index) {

        if (index < 0 || index >= tasks.size()) {
            return;
        }

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this task?",
                        "Delete Task",
                        JOptionPane.YES_NO_OPTION
                );

        if (result == JOptionPane.YES_OPTION) {

            tasks.remove(index);

            saveTasks();

            refreshTasks();
        }
    }

    // EDIT TASK

    public void editTask(int index) {

        if (index < 0 || index >= tasks.size()) {
            return;
        }

        TaskData taskData = tasks.get(index);

        String newTask =
                JOptionPane.showInputDialog(
                        this,
                        "Edit task:",
                        taskData.task
                );

        if (newTask == null) {
            return;
        }

        newTask = newTask.trim();

        if (newTask.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Task cannot be empty!",
                    "Invalid Task",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        taskData.task = newTask;

        saveTasks();

        refreshTasks();
    }

    // TOGGLE TASK

    public void toggleTask(int index) {

        if (index < 0 || index >= tasks.size()) {
            return;
        }

        tasks.get(index).completed =
                !tasks.get(index).completed;

        saveTasks();

        refreshTasks();
    }

    // THEME

    private void toggleTheme() {

        darkMode = !darkMode;

        applyTheme();
    }

    private void applyTheme() {

        if (darkMode) {

            // Background
            getContentPane().setBackground(
                    DARK_BG
            );

            taskComponentPanel.setBackground(
                    DARK_BG
            );

            // Text
            bannerLabel.setForeground(
                    DARK_TEXT
            );

            subtitleLabel.setForeground(
                    DARK_SECONDARY
            );

            taskCounterLabel.setForeground(
                    DARK_TEXT
            );

            // Add button
            addTaskButton.setBackground(
                    new Color(255, 213, 145)
            );

            addTaskButton.setForeground(
                    new Color(35, 35, 35)
            );

            // Theme button
            themeButton.setText("☀");

            themeButton.setBackground(
                    DARK_CARD
            );

            themeButton.setForeground(
                    DARK_TEXT
            );

        } else {

            // Background
            getContentPane().setBackground(
                    LIGHT_BG
            );

            taskComponentPanel.setBackground(
                    LIGHT_BG
            );

            // Text
            bannerLabel.setForeground(
                    LIGHT_TEXT
            );

            subtitleLabel.setForeground(
                    LIGHT_SECONDARY
            );

            taskCounterLabel.setForeground(
                    LIGHT_SECONDARY
            );

            // Add button
            addTaskButton.setBackground(
                    new Color(253, 240, 213)
            );

            addTaskButton.setForeground(
                    new Color(40, 40, 40)
            );

            // Theme button
            themeButton.setText("☾");

            themeButton.setBackground(
                    Color.WHITE
            );

            themeButton.setForeground(
                    new Color(40, 40, 40)
            );
        }

        refreshTasks();

        repaint();
    }

    // GET DARK MODE

    public boolean isDarkMode() {

        return darkMode;
    }

    // GET COLORS

    public Color getTaskBackground() {

        return darkMode
                ? DARK_CARD
                : LIGHT_CARD;
    }

    public Color getTaskTextColor() {

        return darkMode
                ? DARK_TEXT
                : LIGHT_TEXT;
    }

    public Color getTaskSecondaryColor() {

        return darkMode
                ? DARK_SECONDARY
                : LIGHT_SECONDARY;
    }

    public Color getTaskBorderColor() {

        return darkMode
                ? DARK_BORDER
                : LIGHT_BORDER;
    }

    // SAVE

    private void saveTasks() {

        try {

            ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream(
                                    "tasks.dat"
                            )
                    );

            output.writeObject(tasks);

            output.close();

        } catch (IOException e) {

            System.out.println(
                    "Could not save tasks."
            );
        }
    }

    // LOAD

    @SuppressWarnings("unchecked")
    private void loadTasks() {

        File file =
                new File("tasks.dat");

        if (!file.exists()) {
            return;
        }

        try {

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(
                                    file
                            )
                    );

            tasks.clear();

            tasks.addAll(
                    (List<TaskData>)
                            input.readObject()
            );

            input.close();

        } catch (Exception e) {

            System.out.println(
                    "Could not load tasks."
            );
        }
    }

    // FONT

    private Font createFont(
            String resource,
            float size
    ) {

        try {

            InputStream input =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    resource
                            );

            if (input == null) {

                return new Font(
                        "SansSerif",
                        Font.BOLD,
                        (int) size
                );
            }

            Font font =
                    Font.createFont(
                            Font.TRUETYPE_FONT,
                            input
                    );

            input.close();

            return font.deriveFont(size);

        } catch (Exception e) {

            return new Font(
                    "SansSerif",
                    Font.BOLD,
                    (int) size
            );
        }
    }

    // MAIN

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                ToDoListGui::new
        );
    }
}