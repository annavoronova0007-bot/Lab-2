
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
