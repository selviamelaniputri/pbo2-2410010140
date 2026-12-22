package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan nilai angka Long sebagai teks rupiah rata kanan pada JTable. */
public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object value) {
        if (value instanceof Long nilai) {
            setText(Format.rupiah(nilai));
        } else {
            super.setValue(value);
        }
    }
}
