import java.awt.*;
import javax.swing.*;

/**
 * Semana 2 · Lenguajes, compilación y tipos de datos.
 * Escribe un número entero y mira cómo lo guarda cada tipo primitivo de Java:
 * su rango, los bits que ocupa y qué pasa cuando el valor no cabe (desbordamiento).
 * Ejecutar: java TiposDeDatos.java
 */
public class TiposDeDatos extends JFrame {
    final JTextField entrada = new JTextField("300", 12);
    final JSlider deslizador = new JSlider(-200, 70000, 300);
    final Panel panel = new Panel();
    long valor = 300;

    TiposDeDatos() {
        super("Semana 2 · Los tipos primitivos de Java");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JLabel l = new JLabel("Valor entero:");
        l.setFont(new Font("SansSerif", Font.BOLD, 15));
        entrada.setFont(new Font("Consolas", Font.PLAIN, 16));
        arriba.add(l); arriba.add(entrada); arriba.add(deslizador);
        JButton grande = new JButton("Probar 3.000.000.000");
        arriba.add(grande);
        entrada.addActionListener(e -> leer());
        deslizador.addChangeListener(e -> { valor = deslizador.getValue(); entrada.setText(String.valueOf(valor)); panel.repaint(); });
        grande.addActionListener(e -> { entrada.setText("3000000000"); leer(); });
        add(arriba, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        setSize(980, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void leer() {
        try {
            valor = Long.parseLong(entrada.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Escribe un número entero (sin puntos ni letras).");
        }
        panel.repaint();
    }

    class Panel extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Cada fila: nombre, bits, mínimo, máximo y lo que queda guardado al hacer el cast
            Object[][] tipos = {
                {"byte", 8, (long) Byte.MIN_VALUE, (long) Byte.MAX_VALUE, String.valueOf((byte) valor)},
                {"short", 16, (long) Short.MIN_VALUE, (long) Short.MAX_VALUE, String.valueOf((short) valor)},
                {"int", 32, (long) Integer.MIN_VALUE, (long) Integer.MAX_VALUE, String.valueOf((int) valor)},
                {"long", 64, Long.MIN_VALUE, Long.MAX_VALUE, String.valueOf(valor)},
                {"float", 32, null, null, String.valueOf((float) valor)},
                {"double", 64, null, null, String.valueOf((double) valor)},
                {"char", 16, 0L, 65535L, valor >= 0 && valor <= 65535 ? "'" + (char) valor + "'" : "'" + (char) valor + "' (desborda)"}};
            int y = 30;
            g.setFont(new Font("SansSerif", Font.BOLD, 14));
            g.setColor(new Color(0x5E5470));
            g.drawString("Tipo", 20, y); g.drawString("Bits", 110, y); g.drawString("Memoria", 170, y);
            g.drawString("Rango", 330, y); g.drawString("Valor guardado", 730, y);
            y += 20;
            for (Object[] t : tipos) {
                int bits = (int) t[1];
                boolean cabe = t[2] == null || (valor >= (long) t[2] && valor <= (long) t[3]);
                g.setColor(cabe ? new Color(0xF4EFFA) : new Color(0xFDE4DE));
                g.fillRoundRect(10, y, 940, 52, 14, 14);
                g.setColor(new Color(0x4B1F7E));
                g.setFont(new Font("Consolas", Font.BOLD, 18));
                g.drawString((String) t[0], 20, y + 32);
                g.setFont(new Font("SansSerif", Font.PLAIN, 14));
                g.setColor(Color.DARK_GRAY);
                g.drawString(String.valueOf(bits), 115, y + 32);
                // barra de memoria: un cuadrito por cada 8 bits (1 byte)
                for (int b = 0; b < bits / 8; b++) {
                    g.setColor(new Color(0x0F7570));
                    g.fillRect(170 + b * 19, y + 16, 16, 20);
                }
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 13));
                g.drawString(t[2] == null ? "decimales (≈7 o 15 cifras)" : t[2] + " … " + t[3], 330, y + 32);
                g.setFont(new Font("SansSerif", Font.BOLD, 16));
                g.setColor(cabe ? new Color(0x0F7570) : new Color(0xC73A1F));
                g.drawString((String) t[4] + (cabe ? "  ✔ cabe" : "  ✘ no cabe"), 730, y + 32);
                y += 60;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TiposDeDatos().setVisible(true));
    }
}
