
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MainFrame extends JFrame {

    private static final int WIDTH = 650;
    private static final int HEIGHT = 700;

    private JTextField textFieldX;
    private JTextField textFieldY;
    private JTextField textFieldZ;
    private JTextField textFieldResult;

    private JLabel memoryLabel;

    private int formulaId = 1;
    private int activeMemory = 1;

    private double mem1 = 0.0;
    private double mem2 = 0.0;
    private double mem3 = 0.0;

    private double lastResult = 0.0;
    private boolean hasResult = false;

    public double calculate1(double x, double y, double z) {
        return (Math.log(z) + Math.pow(Math.sin(Math.PI * z * z), 4))
                / ((y * y + Math.exp(Math.cos(x)) + Math.sin(y))
                * Math.sin(x));
    }

    public double calculate2(double x, double y, double z) {
        return y * (3 * z * x) / (1 + Math.pow(y, 3));
    }

    // Обновление отображения памяти
    private void updateMemoryLabel() {
        memoryLabel.setText(
                "<html>Память 1: " + mem1 +
                        "<br>Память 2: " + mem2 +
                        "<br>Память 3: " + mem3 +
                        "</html>"
        );
    }

    // Получение значения активной ячейки
    private double getActiveMemory() {
        if (activeMemory == 1) return mem1;
        if (activeMemory == 2) return mem2;
        return mem3;
    }

    // Запись значения в активную ячейку
    private void setActiveMemory(double value) {
        if (activeMemory == 1) {
            mem1 = value;
        } else if (activeMemory == 2) {
            mem2 = value;
        } else {
            mem3 = value;
        }
    }



    public MainFrame() {

        super("Лабораторная работа №2 - Вариант B2");

        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // Панель выбора формулы
        JPanel formulaPanel = new JPanel();
        formulaPanel.setBorder(
                BorderFactory.createTitledBorder("Выбор формулы")
        );

        JRadioButton formula1 =
                new JRadioButton("Формула №1", true);

        JRadioButton formula2 =
                new JRadioButton("Формула №2");

        ButtonGroup formulaGroup = new ButtonGroup();

        formulaGroup.add(formula1);
        formulaGroup.add(formula2);

        formulaPanel.add(formula1);
        formulaPanel.add(formula2);

        formula1.addActionListener(e -> formulaId = 1);
        formula2.addActionListener(e -> formulaId = 2);

        // Панель ввода переменных
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        inputPanel.setBorder(
                BorderFactory.createTitledBorder("Входные данные")
        );

        textFieldX = new JTextField("1");
        textFieldY = new JTextField("2");
        textFieldZ = new JTextField("3");

        inputPanel.add(new JLabel("Переменная X:"));
        inputPanel.add(textFieldX);

        inputPanel.add(new JLabel("Переменная Y:"));
        inputPanel.add(textFieldY);

        inputPanel.add(new JLabel("Переменная Z:"));
        inputPanel.add(textFieldZ);

        // Панель результата
        JPanel resultPanel = new JPanel();

        resultPanel.setBorder(
                BorderFactory.createTitledBorder("Результат")
        );

        resultPanel.add(new JLabel("F(x,y,z):"));

        textFieldResult = new JTextField("0", 22);
        textFieldResult.setEditable(false);

        resultPanel.add(textFieldResult);

        // Панель выбора памяти
        JPanel memoryPanel = new JPanel();

        memoryPanel.setBorder(
                BorderFactory.createTitledBorder("Выбор ячейки памяти")
        );

        JRadioButton memory1 =
                new JRadioButton("Переменная 1", true);

        JRadioButton memory2 =
                new JRadioButton("Переменная 2");

        JRadioButton memory3 =
                new JRadioButton("Переменная 3");

        ButtonGroup memoryGroup = new ButtonGroup();

        memoryGroup.add(memory1);
        memoryGroup.add(memory2);
        memoryGroup.add(memory3);

        memoryPanel.add(memory1);
        memoryPanel.add(memory2);
        memoryPanel.add(memory3);

        memory1.addActionListener(e -> activeMemory = 1);
        memory2.addActionListener(e -> activeMemory = 2);
        memory3.addActionListener(e -> activeMemory = 3);

        // Панель отображения памяти
        JPanel memoryInfoPanel = new JPanel();

        memoryInfoPanel.setBorder(
                BorderFactory.createTitledBorder("Содержимое памяти")
        );

        memoryLabel = new JLabel();

        memoryInfoPanel.add(memoryLabel);

        updateMemoryLabel();



        // Кнопка вычисления
        JButton buttonCalculate = new JButton("Вычислить");

        buttonCalculate.addActionListener(e -> {

            try {

                double x = Double.parseDouble(
                        textFieldX.getText().replace(',', '.')
                );

                double y = Double.parseDouble(
                        textFieldY.getText().replace(',', '.')
                );

                double z = Double.parseDouble(
                        textFieldZ.getText().replace(',', '.')
                );

                double result;

                if (formulaId == 1) {
                    if (z <= 0) {
                        throw new ArithmeticException(
                                "Для первой формулы Z должно быть больше нуля."
                        );
                    }

                    double denominator =
                            (y * y + Math.exp(Math.cos(x)) + Math.sin(y))
                                    * Math.sin(x);

                    if (Math.abs(denominator) < 1e-12) {
                        throw new ArithmeticException(
                                "Деление на ноль!"
                        );
                    }

                    result = calculate1(x, y, z);

                } else {

                    double denominator = 1 + Math.pow(y, 3);

                    if (Math.abs(denominator) < 1e-12) {
                        throw new ArithmeticException(
                                "Деление на ноль!"
                        );
                    }

                    result = calculate2(x, y, z);
                }

                if (!Double.isFinite(result)) {
                    throw new ArithmeticException(
                            "Результат не является конечным числом."
                    );
                }

                lastResult = result;
                hasResult = true;

                textFieldResult.setText(
                        String.format("%.8f", result)
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Введите корректные числовые значения X, Y и Z!",
                        "Ошибка ввода",
                        JOptionPane.WARNING_MESSAGE
                );

            } catch (ArithmeticException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Ошибка вычисления",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });


        // Кнопка M+
        JButton buttonMPlus = new JButton("M+");

        buttonMPlus.addActionListener(e -> {

            if (!hasResult) {
                JOptionPane.showMessageDialog(
                        this,
                        "Сначала выполните вычисление!",
                        "Внимание",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            setActiveMemory(getActiveMemory() + lastResult);

            updateMemoryLabel();

            textFieldResult.setText(
                    String.format("%.8f", getActiveMemory())
            );
        });

        // Кнопка MC
        JButton buttonMC = new JButton("MC");

        buttonMC.addActionListener(e -> {

            setActiveMemory(0.0);

            updateMemoryLabel();

            JOptionPane.showMessageDialog(
                    this,
                    "Активная ячейка памяти очищена!",
                    "Память",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Кнопка очистки полей
        JButton buttonClear = new JButton("Очистить поля");

        buttonClear.addActionListener(e -> {

            textFieldX.setText("0");
            textFieldY.setText("0");
            textFieldZ.setText("0");

            textFieldResult.setText("0");

            lastResult = 0.0;
            hasResult = false;
        });

        // Панель кнопок
        JPanel buttonsPanel = new JPanel();

        buttonsPanel.add(buttonCalculate);
        buttonsPanel.add(buttonMPlus);
        buttonsPanel.add(buttonMC);
        buttonsPanel.add(buttonClear);

        // Верхняя панель
        JPanel topPanel = new JPanel(new GridLayout(2, 1));

        topPanel.add(formulaPanel);
        topPanel.add(inputPanel);

        // Центральная панель
        JPanel centerPanel = new JPanel(new GridLayout(2, 1));

        centerPanel.add(resultPanel);
        centerPanel.add(memoryPanel);

        // Нижняя панель
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));

        bottomPanel.add(memoryInfoPanel);
        bottomPanel.add(buttonsPanel);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainFrame frame = new MainFrame();

            frame.setVisible(true);

        });
    }
}
