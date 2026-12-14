import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Semana 4 · Modelado de problemas: precondiciones, poscondiciones y métodos.
 * Liquidador de nómina: cada cálculo está en su propio método, con sus precondiciones
 * validadas antes de calcular. El resultado se muestra en una tabla.
 * Ejecutar: java NominaMetodos.java
 */
public class NominaMetodos extends JFrame {
    static final double SMMLV = 1_423_500;          // salario mínimo de referencia
    static final double AUX_TRANSPORTE = 200_000;
    final JTextField nombre = new JTextField("Empleado de ejemplo", 14);
    final JTextField salario = new JTextField("2500000", 9);
    final JTextField horasExtra = new JTextField("6", 4);
    final DefaultTableModel tabla = new DefaultTableModel(new String[]{"Concepto", "Valor"}, 0);
    final JLabel mensaje = new JLabel(" ");

    NominaMetodos() {
        super("Semana 4 · Liquidador de nómina con métodos");
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        form.add(new JLabel("Nombre:")); form.add(nombre);
        form.add(new JLabel("Salario básico:")); form.add(salario);
        form.add(new JLabel("Horas extra:")); form.add(horasExtra);
        JButton liquidar = new JButton("Liquidar");
        liquidar.setBackground(new Color(0x4B1F7E)); liquidar.setForeground(Color.WHITE);
        form.add(liquidar);
        liquidar.addActionListener(e -> liquidar());

        JTable t = new JTable(tabla);
        t.setRowHeight(28);
        t.setFont(new Font("SansSerif", Font.PLAIN, 15));
        mensaje.setFont(new Font("SansSerif", Font.BOLD, 14));
        mensaje.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JTextArea modelo = new JTextArea(
            "MODELO DEL PROBLEMA\n\nEntradas: nombre, salario básico, horas extra\n" +
            "Salida: neto a pagar\n\nPrecondiciones:\n • salario >= salario mínimo\n • 0 <= horas extra <= 48\n\n" +
            "Poscondición:\n • neto = devengado - deducciones\n\nMétodos:\n • valorHoraExtra(salario)\n • auxilioTransporte(salario)\n" +
            " • salud(base), pension(base)\n • neto(devengado, deducciones)");
        modelo.setEditable(false);
        modelo.setFont(new Font("Consolas", Font.PLAIN, 13));
        modelo.setBackground(new Color(0xF4EFFA));
        modelo.setMargin(new Insets(12, 12, 12, 12));
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(t), BorderLayout.CENTER);
        add(modelo, BorderLayout.EAST);
        add(mensaje, BorderLayout.SOUTH);
        setSize(900, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        liquidar();
    }

    // ---------- Métodos del modelo ----------
    /** Precondición: salario > 0. Poscondición: valor de una hora extra diurna (25 % de recargo). */
    static double valorHoraExtra(double salario) { return salario / 240 * 1.25; }

    /** Solo quien gana hasta 2 salarios mínimos recibe auxilio de transporte. */
    static double auxilioTransporte(double salario) { return salario <= 2 * SMMLV ? AUX_TRANSPORTE : 0; }

    static double salud(double base) { return base * 0.04; }

    static double pension(double base) { return base * 0.04; }

    static double neto(double devengado, double deducciones) { return devengado - deducciones; }

    void liquidar() {
        tabla.setRowCount(0);
        double s; int h;
        try {
            s = Double.parseDouble(salario.getText().trim());
            h = Integer.parseInt(horasExtra.getText().trim());
        } catch (NumberFormatException e) {
            error("Escribe números válidos en salario y horas extra.");
            return;
        }
        // Validación de precondiciones ANTES de calcular
        if (s < SMMLV) { error("Precondición no cumplida: el salario debe ser mayor o igual al mínimo."); return; }
        if (h < 0 || h > 48) { error("Precondición no cumplida: las horas extra van de 0 a 48."); return; }

        double extras = h * valorHoraExtra(s);
        double aux = auxilioTransporte(s);
        double base = s + extras;                       // el auxilio no es base de aportes
        double devengado = base + aux;
        double deducciones = salud(base) + pension(base);
        fila("Salario básico", s);
        fila("Horas extra (" + h + " × $" + String.format("%,.0f", valorHoraExtra(s)) + ")", extras);
        fila("Auxilio de transporte", aux);
        fila("TOTAL DEVENGADO", devengado);
        fila("Salud (4 %)", -salud(base));
        fila("Pensión (4 %)", -pension(base));
        fila("NETO A PAGAR", neto(devengado, deducciones));
        mensaje.setForeground(new Color(0x0F7570));
        mensaje.setText("✓ Liquidación de " + nombre.getText() + " calculada. Todas las precondiciones se cumplen.");
    }

    void fila(String c, double v) { tabla.addRow(new Object[]{c, String.format("$ %,.0f", v)}); }

    void error(String m) { mensaje.setForeground(new Color(0xC73A1F)); mensaje.setText("✗ " + m); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NominaMetodos().setVisible(true));
    }
}
