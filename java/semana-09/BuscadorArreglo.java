import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 9 · Arreglos: búsqueda, conteo y operaciones.
 * Anima la búsqueda secuencial casilla por casilla, cuenta cuántas veces aparece un valor
 * e invierte el arreglo intercambiando extremos. Muestra cuántas comparaciones hizo.
 * Ejecutar: java BuscadorArreglo.java
 */
public class BuscadorArreglo extends JFrame {
    int[] datos = new int[16];
    int actual = -1, encontrado = -1, comparaciones;
    boolean[] marcado = new boolean[16];
    final JTextField buscar = new JTextField("7", 4);
    final JLabel estado = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    Timer reloj;

    BuscadorArreglo() {
        super("Semana 9 · Búsqueda, conteo y operaciones en arreglos");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton b1 = new JButton("Buscar (secuencial)"), b2 = new JButton("Contar apariciones"),
                b3 = new JButton("Invertir"), b4 = new JButton("Nuevos datos");
        arriba.add(new JLabel("Valor:")); arriba.add(buscar);
        arriba.add(b1); arriba.add(b2); arriba.add(b3); arriba.add(b4);
        b1.addActionListener(e -> animarBusqueda());
        b2.addActionListener(e -> contar());
        b3.addActionListener(e -> invertir());
        b4.addActionListener(e -> nuevos());
        estado.setFont(new Font("SansSerif", Font.BOLD, 15));
        estado.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(estado, BorderLayout.SOUTH);
        setSize(980, 360);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        nuevos();
        animarBusqueda();
    }

    void nuevos() {
        Random r = new Random();
        for (int i = 0; i < datos.length; i++) datos[i] = r.nextInt(15) + 1;
        limpiar();
        estado.setText("Arreglo nuevo de " + datos.length + " posiciones (índices 0 a " + (datos.length - 1) + ").");
    }

    void limpiar() { actual = -1; encontrado = -1; comparaciones = 0; marcado = new boolean[datos.length]; lienzo.repaint(); }

    int valor() {
        try { return Integer.parseInt(buscar.getText().trim()); } catch (NumberFormatException e) { return Integer.MIN_VALUE; }
    }

    void animarBusqueda() {
        if (reloj != null) reloj.stop();
        limpiar();
        int v = valor();
        reloj = new Timer(220, e -> {
            actual++;
            if (actual >= datos.length) { reloj.stop(); actual = -1; estado.setText(v + " no está. Hice " + comparaciones + " comparaciones (recorrí todo)."); lienzo.repaint(); return; }
            comparaciones++;
            if (datos[actual] == v) { encontrado = actual; reloj.stop(); estado.setText("Encontré " + v + " en el índice " + actual + " después de " + comparaciones + " comparaciones."); }
            else estado.setText("¿datos[" + actual + "] == " + v + "?  No (" + datos[actual] + ")");
            lienzo.repaint();
        });
        reloj.start();
    }

    void contar() {
        if (reloj != null) reloj.stop();
        limpiar();
        int v = valor(), c = 0;
        for (int i = 0; i < datos.length; i++) if (datos[i] == v) { c++; marcado[i] = true; }
        estado.setText("El " + v + " aparece " + c + (c == 1 ? " vez." : " veces."));
        lienzo.repaint();
    }

    void invertir() {
        if (reloj != null) reloj.stop();
        limpiar();
        for (int i = 0, j = datos.length - 1; i < j; i++, j--) { int t = datos[i]; datos[i] = datos[j]; datos[j] = t; }
        estado.setText("Arreglo invertido: se intercambió datos[i] con datos[n-1-i] hasta la mitad.");
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int t = Math.min(56, (getWidth() - 40) / datos.length), x0 = 20, y = 70;
            for (int i = 0; i < datos.length; i++) {
                int x = x0 + i * t;
                Color c = i == encontrado ? new Color(0x0F7570) : marcado[i] ? new Color(0xE0A100) : i == actual ? new Color(0xC73A1F) : i < actual ? new Color(0xDDDDDD) : new Color(0xF4EFFA);
                g.setColor(c);
                g.fillRoundRect(x + 2, y, t - 4, t - 4, 10, 10);
                g.setColor(new Color(0x4B1F7E));
                g.drawRoundRect(x + 2, y, t - 4, t - 4, 10, 10);
                g.setFont(new Font("SansSerif", Font.BOLD, 18));
                g.setColor(c.equals(new Color(0xF4EFFA)) || c.equals(new Color(0xDDDDDD)) ? Color.DARK_GRAY : Color.WHITE);
                String s = String.valueOf(datos[i]);
                g.drawString(s, x + t / 2 - g.getFontMetrics().stringWidth(s) / 2, y + t / 2 + 4);
                g.setColor(Color.GRAY);
                g.setFont(new Font("SansSerif", Font.PLAIN, 12));
                g.drawString(String.valueOf(i), x + t / 2 - 4, y + t + 14);
            }
            if (actual >= 0) {
                int x = x0 + actual * t + t / 2;
                g.setColor(new Color(0xC73A1F));
                g.fillPolygon(new int[]{x - 8, x + 8, x}, new int[]{y - 22, y - 22, y - 6}, 3);
                g.drawString("i = " + actual, x - 14, y - 28);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BuscadorArreglo().setVisible(true));
    }
}
