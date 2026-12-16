
import javax.swing.table.AbstractTableModel;

public class GornerTableModel extends AbstractTableModel {
    private Double[] coefficients;
    private double from;
    private double to;
    private double step;

    public GornerTableModel(double from, double to, double step, Double[] coefficients) {
        this.from = from;
        this.to = to;
        this.step = step;
        this.coefficients = coefficients;
    }

    public int getColumnCount() {
        return 3;
    }

    public int getRowCount() {
        return (int) Math.ceil((to - from) / step) + 1;
    }

    public String getColumnName(int col) {
        if (col == 0) return "Значение X";
        if (col == 1) return "Значение многочлена";
        return "Ограниченная симметрия";
    }

    public Class<?> getColumnClass(int col) {
        if (col == 2) return Boolean.class;
        return Double.class;
    }

    public Object getValueAt(int row, int col) {
        double x = from + step * row;

        double result = 0;
        for (int i = 0; i < coefficients.length; i++) {
            result = result * x + coefficients[i];
        }

        if (col == 0) return x;
        if (col == 1) return result;

        String s = String.format(java.util.Locale.US, "%.5f", result);
        String[] parts = s.split("\\.");

        String left = parts[0].replace("-", "");
        String right = parts[1];

        int n = Math.min(left.length(), right.length());

        for (int i = 0; i < n; i++) {
            if (left.charAt(i) != right.charAt(i)) {
                return false;
            }
        }

        return true;
    }
}
