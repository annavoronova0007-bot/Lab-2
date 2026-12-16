
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.PrintWriter;
import javax.swing.*;

public class MainFrame extends JFrame {
    private JTextField fromField;
    private JTextField toField;
    private JTextField stepField;
    private JPanel resultPanel;
    private Double[] coefficients;

    public MainFrame(Double[] coefficients) {
        this.coefficients = coefficients;

        setTitle("Табулирование многочлена");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Файл");
        JMenu helpMenu = new JMenu("Справка");

        JMenuItem saveItem = new JMenuItem("Сохранить в текстовый файл");
        JMenuItem aboutItem = new JMenuItem("О программе");

        fileMenu.add(saveItem);
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Автор: Воронова\nГруппа: 4 ПГ",
                    "О программе",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        JPanel topPanel = new JPanel(new FlowLayout());

        fromField = new JTextField("0.0", 7);
        toField = new JTextField("1.0", 7);
        stepField = new JTextField("0.1", 7);

        topPanel.add(new JLabel("От:"));
        topPanel.add(fromField);
        topPanel.add(new JLabel("До:"));
        topPanel.add(toField);
        topPanel.add(new JLabel("Шаг:"));
        topPanel.add(stepField);

        add(topPanel, BorderLayout.NORTH);

        resultPanel = new JPanel(new BorderLayout());
        add(resultPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        JButton calculateButton = new JButton("Вычислить");
        JButton clearButton = new JButton("Очистить поля");

        bottomPanel.add(calculateButton);
        bottomPanel.add(clearButton);

        add(bottomPanel, BorderLayout.SOUTH);

        calculateButton.addActionListener(e -> calculate());

        clearButton.addActionListener(e -> {
            fromField.setText("0.0");
            toField.setText("1.0");
            stepField.setText("0.1");
            resultPanel.removeAll();
            resultPanel.revalidate();
            resultPanel.repaint();
        });

        saveItem.addActionListener(e -> save());
    }

    private void calculate() {
        try {
            double from = Double.parseDouble(fromField.getText());
            double to = Double.parseDouble(toField.getText());
            double step = Double.parseDouble(stepField.getText());

            if (step <= 0 || from > to) {
                JOptionPane.showMessageDialog(this, "Неверные значения");
                return;
            }

            GornerTableModel model =
                    new GornerTableModel(from, to, step, coefficients);

            JTable table = new JTable(model);
            table.setRowHeight(25);

            GornerTableCellRenderer renderer =
                    new GornerTableCellRenderer();

            table.setDefaultRenderer(Double.class, renderer);

            resultPanel.removeAll();
            resultPanel.add(new JScrollPane(table), BorderLayout.CENTER);
            resultPanel.revalidate();
            resultPanel.repaint();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Проверьте введённые значения");
        }
    }

    private void save() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                PrintWriter writer = new PrintWriter(file);

                for (int i = 0; i < coefficients.length; i++) {
                    writer.print(coefficients[i] + " ");
                }

                writer.close();

                JOptionPane.showMessageDialog(this, "Файл сохранён");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ошибка сохранения");
            }
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            args = new String[]{"1", "2", "3"};
        }

        Double[] coefficients = new Double[args.length];

        try {
            for (int i = 0; i < args.length; i++) {
                coefficients[i] = Double.parseDouble(args[i]);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Неверные коэффициенты");
            return;
        }

        MainFrame frame = new MainFrame(coefficients);
        frame.setVisible(true);
    }
}
