import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ComboBoxApp {
    public static void main(String[] args) {
        // Окно
        JFrame frame = new JFrame("Выбор цвета");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new FlowLayout());

        // Список цветов
        String[] colors = {"Красный", "Зелёный", "Синий", "Жёлтый", "Чёрный"};
        JComboBox<String> comboBox = new JComboBox<>(colors);
        comboBox.setFont(new Font("Arial", Font.PLAIN, 16));

        // Чекбокс
        JCheckBox checkBox = new JCheckBox("Свой вариант");

        // Текстовое поле (по умолчанию отключено)
        JTextField textField = new JTextField(15);
        textField.setEnabled(false);

        // Кнопка
        JButton button = new JButton("Ответить");

        // Метка с ответом
        JLabel result = new JLabel("Ответ: ");
        result.setFont(new Font("Arial", Font.BOLD, 18));

        // Обработчик чекбокса — разрешить/запретить ввод
        checkBox.addActionListener(e -> textField.setEnabled(checkBox.isSelected()));

        // Обработчик кнопки
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String answer;
                if (checkBox.isSelected() && !textField.getText().trim().isEmpty()) {
                    answer = textField.getText().trim();
                } else {
                    answer = (String) comboBox.getSelectedItem();
                }
                result.setText("Ответ: " + answer);
            }
        });

        // Добавляем элементы в окно
        frame.add(comboBox);
        frame.add(checkBox);
        frame.add(textField);
        frame.add(button);
        frame.add(result);

        // Делаем окно видимым
        frame.setVisible(true);
    }
}
