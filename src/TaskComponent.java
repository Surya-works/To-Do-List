import javax.swing.*;
import java.awt.*;

public class TaskComponent extends JPanel {

    private final TaskData taskData;
    private final int index;
    private final ToDoListGui parent;

    private JLabel taskLabel;
    private JLabel priorityLabel;

    private JCheckBox checkBox;

    private JButton editButton;
    private JButton deleteButton;

    public TaskComponent(
            TaskData taskData,
            int index,
            ToDoListGui parent
    ) {

        this.taskData = taskData;
        this.index = index;
        this.parent = parent;

        createComponent();
    }

    // CREATE COMPONENT

    private void createComponent() {

        setLayout(
                new BorderLayout(
                        10,
                        5
                )
        );

        setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        65
                )
        );

        setPreferredSize(
                new Dimension(
                        500,
                        65
                )
        );

        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                parent.getTaskBorderColor()
                        ),
                        BorderFactory.createEmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                )
        );

        setBackground(
                parent.getTaskBackground()
        );

        // CHECKBOX

        checkBox = new JCheckBox();

        checkBox.setSelected(
                taskData.completed
        );

        checkBox.setFocusPainted(false);

        checkBox.setOpaque(false);

        checkBox.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        checkBox.addActionListener(
                e -> parent.toggleTask(index)
        );

        add(
                checkBox,
                BorderLayout.WEST
        );

        // TASK LABEL

        taskLabel =
                new JLabel();

        taskLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14
                )
        );

        updateTaskText();

        // RIORITY

        priorityLabel =
                new JLabel(
                        taskData.priority.toUpperCase()
                );

        priorityLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        11
                )
        );

        priorityLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        10,
                        0,
                        10
                )
        );

        // CENTER

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout()
                );

        centerPanel.setOpaque(false);

        centerPanel.add(
                taskLabel,
                BorderLayout.CENTER
        );

        centerPanel.add(
                priorityLabel,
                BorderLayout.EAST
        );

        add(
                centerPanel,
                BorderLayout.CENTER
        );

        // BUTTON PANEL

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                4,
                                0
                        )
                );

        buttonPanel.setOpaque(false);

        // EDIT BUTTON

        editButton =
                new JButton("✎");

        // DELETE BUTTON

        deleteButton =
                new JButton("×");

        styleButton(editButton);

        styleButton(deleteButton);

        editButton.addActionListener(
                e -> parent.editTask(index)
        );

        deleteButton.addActionListener(
                e -> parent.deleteTask(index)
        );

        buttonPanel.add(editButton);

        buttonPanel.add(deleteButton);

        add(
                buttonPanel,
                BorderLayout.EAST
        );

        updateColors();
    }

    // UPDATE TEXT

    private void updateTaskText() {

        if (taskData.completed) {

            taskLabel.setText(
                    "<html><strike>" +
                            taskData.task +
                            "</strike></html>"
            );

        } else {

            taskLabel.setText(
                    taskData.task
            );
        }
    }

    // BUTTON STYLE

    private void styleButton(
            JButton button
    ) {

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setContentAreaFilled(false);

        button.setOpaque(true);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        17
                )
        );

        button.setPreferredSize(
                new Dimension(
                        45,
                        35
                )
        );

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );
    }

    // COLORS

    private void updateColors() {

        // Card
        setBackground(
                parent.getTaskBackground()
        );

        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                parent.getTaskBorderColor()
                        ),
                        BorderFactory.createEmptyBorder(
                                8,
                                10,
                                8,
                                10
                        )
                )
        );

        // Task text
        if (taskData.completed) {

            taskLabel.setForeground(
                    parent.getTaskSecondaryColor()
            );

        } else {

            taskLabel.setForeground(
                    parent.getTaskTextColor()
            );
        }

        // Priority
        if (taskData.priority.equalsIgnoreCase("High")) {

            priorityLabel.setForeground(
                    new Color(255, 100, 100)
            );

        } else if (
                taskData.priority.equalsIgnoreCase("Medium")
        ) {

            priorityLabel.setForeground(
                    new Color(255, 190, 80)
            );

        } else {

            priorityLabel.setForeground(
                    new Color(100, 200, 130)
            );
        }

        // Checkbox
        checkBox.setBackground(
                parent.getTaskBackground()
        );

        checkBox.setForeground(
                parent.getTaskTextColor()
        );

        // Buttons
        if (parent.isDarkMode()) {

            editButton.setBackground(
                    new Color(55, 58, 64)
            );

            deleteButton.setBackground(
                    new Color(55, 58, 64)
            );

            editButton.setForeground(
                    new Color(235, 235, 235)
            );

            deleteButton.setForeground(
                    new Color(255, 110, 110)
            );

        } else {

            editButton.setBackground(
                    new Color(242, 244, 247)
            );

            deleteButton.setBackground(
                    new Color(242, 244, 247)
            );

            editButton.setForeground(
                    new Color(40, 40, 40)
            );

            deleteButton.setForeground(
                    new Color(200, 50, 50)
            );
        }
    }
}