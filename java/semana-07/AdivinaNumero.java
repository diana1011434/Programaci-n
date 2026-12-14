import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 7 · Instrucciones repetitivas: while y do-while.
 * Juego de adivinar el número con intentos limitados, y un "modo computador" en el que
 * un ciclo while adivina solo usando búsqueda por mitades. Se grafica cada intento.
 * Ejecutar: java AdivinaNumero.java
 */
public class AdivinaNumero extends JFrame {
    static final int MAX = 100, INTENTOS = 7;
    final Random azar = new Random();
    int secreto, usados;
    final List<int[]> historial = new ArrayList<>();    // {intento, 0 menor | 1 mayor | 2 acierto}
    final JTextField campo = new JTextField(5);
    final JLabel msg = new JLabel(" ");
    final Grafico grafico = new Grafico();

    AdivinaNumero() {
        super("Semana 7 · Adivina el número");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        campo.setFont(new Font("Consolas", Font.BOLD, 20));
        JButton probar = new JButton("Probar");
        JButton nuevo = new JButton("Nuevo juego");
        JButton compu = new JButton("Que adivine el computador");
        arriba.add(new JLabel("Tu número (1 a " + MAX + "):"));
        arriba.add(campo); arriba.add(probar); arriba.add(nuevo); arriba.add(compu);
        probar.addActionListener(e -> probar());
        campo.addActionListener(e -> probar());
        nuevo.addActionListener(e -> nuevo());
        compu.addActionListener(e -> computador());
        msg.setFont(new Font("SansSerif", Font.BOLD, 16));
        msg.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        add(arriba, BorderLayout.NORTH);
        add(grafico, BorderLayout.CENTER);
        add(msg, BorderLayout.SOUTH);
        setSize(900, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        nuevo();
        computador();
    }

    void nuevo() {
        secreto = azar.nextInt(MAX) + 1;
        usados = 0;
        historial.clear();
        msg.setText("Pensé un número. Tienes " + INTENTOS + " intentos.");
        grafico.repaint();
    }

    void probar() {
        if (usados >= INTENTOS || (!historial.isEmpty() && historial.get(historial.size() - 1)[1] == 2)) return;
        int n;
        try { n = Integer.parseInt(campo.getText().trim()); }
        catch (NumberFormatException e) { msg.setText("Escribe un número entero."); return; }
        if (n < 1 || n > MAX) { msg.setText("Debe estar entre 1 y " + MAX + "."); return; }
        registrar(n);
        campo.setText("");
    }

    void registrar(int n) {
        usados++;
        int r = n == secreto ? 2 : n < secreto ? 1 : 0;
        historial.add(new int[]{n, r});
        if (r == 2) msg.setText("¡Acertaste en " + usados + " intentos!");
        else if (usados == INTENTOS) msg.setText("Se acabaron los intentos. Era " + secreto + ".");
        else msg.setText(n + (r == 1 ? " es menor" : " es mayor") + " que el secreto. Te quedan " + (INTENTOS - usados) + ".");
        grafico.repaint();
    }

    /** El computador adivina con un ciclo while: cada vuelta descarta la mitad. */
    void computador() {
        nuevo();
        int bajo = 1, alto = MAX, intento;
        do {
            intento = (bajo + alto) / 2;
            registrar(intento);
            if (intento < secreto) bajo = intento + 1;
            else if (intento > secreto) alto = intento - 1;
        } while (intento != secreto && usados < INTENTOS);
        msg.setText("El computador encontró el " + secreto + " en " + usados + " intentos dividiendo por mitades (do-while).");
    }

    class Grafico extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int x0 = 60, ancho = getWidth() - 120;
            // recta numérica de 1 a 100
            g.setColor(Color.LIGHT_GRAY);
            g.setStroke(new BasicStroke(3));
            g.drawLine(x0, 50, x0 + ancho, 50);
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            for (int v = 0; v <= MAX; v += 10) {
                int x = x0 + ancho * v / MAX;
                g.drawLine(x, 44, x, 56);
                g.drawString(String.valueOf(Math.max(v, 1)), x - 8, 74);
            }
            int y = 110;
            for (int i = 0; i < historial.size(); i++) {
                int[] h = historial.get(i);
                int x = x0 + ancho * h[0] / MAX;
                Color c = h[1] == 2 ? new Color(0x0F7570) : h[1] == 1 ? new Color(0x3B82F6) : new Color(0xC73A1F);
                g.setColor(c);
                g.fillOval(x - 14, y - 14, 28, 28);
                g.setColor(Color.WHITE);
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString(String.valueOf(h[0]), x - (h[0] >= 10 ? 8 : 4), y + 5);
                g.setColor(Color.DARK_GRAY);
                g.drawString("Intento " + (i + 1) + (h[1] == 2 ? ": ¡acierto!" : h[1] == 1 ? ": muy bajo →" : ": ← muy alto"), 10, y + 5);
                y += 50;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdivinaNumero().setVisible(true));
    }
}
