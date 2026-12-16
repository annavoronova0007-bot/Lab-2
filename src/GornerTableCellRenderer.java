
import java.awt.Color;
import java.awt.Component;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class GornerTableCellRenderer extends DefaultTableCellRenderer {
    private DecimalFormat formatter;

    public GornerTableCellRenderer() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        formatter = new DecimalFormat("0.#####", symbols);
    }

    public Component getTableCellRendererComponent(
            JTable table, Object value, boolean selected,
            boolean focus, int row, int col) {

        super.getTableCellRendererComponent(
                table, value, selected, focus, row, col);

        if (value instanceof Number) {
            double number = ((Number) value).doubleValue();
            String s = formatter.format(number);

            setText(s);

            String[] parts = s.split("\\.");
            int sum = 0;

            if (parts.length > 1) {
                for (char c : parts[1].toCharArray()) {
                    if (Character.isDigit(c)) {
                        sum += Character.getNumericValue(c);
                    }
                }
            }

            if (sum % 10 == 0) {
                setBackground(selected ? table.getSelectionBackground() : Color.YELLOW);
            } else {
                setBackground(selected ? table.getSelectionBackground() : Color.WHITE);
            }
        }

        return this;
    }
}
