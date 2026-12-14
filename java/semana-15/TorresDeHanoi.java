import java.awt.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.swing.*;

/**
 * Semana 15 · Recursión: planteamiento de soluciones.
 * Las Torres de Hanói: el método recursivo hanoi(n, origen, destino, auxiliar) genera la lista
 * de movimientos y la animación los muestra uno por uno. Para n discos se necesitan 2^n - 1.
 * Ejecutar: java TorresDeHanoi.java
 */
public class TorresDeHanoi extends JFrame {
    final List<Deque<Integer>> torres = new ArrayList<>();
    final List<int[]> movimientos = new ArrayList<>();
    int paso, discos = 5;
    final JLabel info = new JLabel(" ");
    final JSpinner cantidad = new JSpinner(new SpinnerNumberModel(5, 1, 9, 1));
    final Lienzo lienzo = new Lienzo();
    final Timer reloj = new Timer(260, e -> mover());

    TorresDeHanoi() {
        super("Semana 15 · Torres de Hanói recursivas");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton resolver = new JButton("Resolver"), pausa = new JButton("Pausa");
        JSlider velocidad = new JSlider(30, 800, 260);
        arriba.add(new JLabel("Discos:")); arriba.add(cantidad); arriba.add(resolver); arriba.add(pausa);
        arriba.add(new JLabel("  Lento ↔ rápido")); arriba.add(velocidad); arriba.add(info);
        velocidad.setInverted(true);
        velocidad.addChangeListener(e -> reloj.setDelay(velocidad.getValue()));
        resolver.addActionListener(e -> iniciar((Integer) cantidad.getValue()));
        pausa.addActionListener(e -> { if (reloj.isRunning()) reloj.stop(); else reloj.start(); });
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        setSize(960, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        iniciar(5);
    }

    /** Mueve n discos de origen a destino usando auxiliar. */
    void hanoi(int n, int origen, int destino, int auxiliar) {
        if (n == 0) return;                                  // caso base
        hanoi(n - 1, origen, auxiliar, destino);             // 1. quitar los n-1 de encima
        movimientos.add(new int[]{origen, destino});         // 2. mover el disco grande
        hanoi(n - 1, auxiliar, destino, origen);             // 3. poner los n-1 encima
    }

    void iniciar(int n) {
        reloj.stop();
        discos = n;
        torres.clear();
        for (int i = 0; i < 3; i++) torres.add(new ArrayDeque<>());
        for (int d = n; d >= 1; d--) torres.get(0).push(d);
        movimientos.clear();
        hanoi(n, 0, 2, 1);
        paso = 0;
        actualizar();
        reloj.start();
    }

    void mover() {
        if (paso >= movimientos.size()) { reloj.stop(); return; }
        int[] m = movimientos.get(paso++);
        torres.get(m[1]).push(torres.get(m[0]).pop());
        actualizar();
    }

    void actualizar() {
        String ult = paso == 0 ? "" : " · último: torre " + "ABC".charAt(movimientos.get(paso - 1)[0]) + " → " + "ABC".charAt(movimientos.get(paso - 1)[1]);
        info.setText("  Movimiento " + paso + " de " + movimientos.size() + " (2^" + discos + " − 1)" + ult);
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        final Color[] colores = {new Color(0xC73A1F), new Color(0xE07A1F), new Color(0xE0A100), new Color(0x0F7570), new Color(0x3B82F6),
                                 new Color(0x4B1F7E), new Color(0x9B4FB0), new Color(0x5E5470), new Color(0x1D1328)};

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth() / 3, base = getHeight() - 50, alto = 26;
            for (int t = 0; t < 3; t++) {
                int cx = t * w + w / 2;
                g.setColor(new Color(0x8A7A60));
                g.fillRoundRect(cx - 6, base - 280, 12, 280, 6, 6);
                g.fillRoundRect(cx - w / 2 + 20, base, w - 40, 12, 6, 6);
                g.setFont(new Font("SansSerif", Font.BOLD, 18));
                g.drawString(String.valueOf("ABC".charAt(t)), cx - 6, base + 36);
                List<Integer> pila = new ArrayList<>(torres.get(t));
                java.util.Collections.reverse(pila);                 // de abajo hacia arriba
                for (int i = 0; i < pila.size(); i++) {
                    int d = pila.get(i), ancho = 30 + d * (w - 70) / 9;
                    g.setColor(colores[(d - 1) % colores.length]);
                    g.fillRoundRect(cx - ancho / 2, base - (i + 1) * alto, ancho, alto - 3, 12, 12);
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("SansSerif", Font.BOLD, 13));
                    g.drawString(String.valueOf(d), cx - 4, base - i * alto - 9);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TorresDeHanoi().setVisible(true));
    }
}
