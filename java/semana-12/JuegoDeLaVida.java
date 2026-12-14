import java.awt.*;
import javax.swing.*;

/**
 * Semana 12 · Operaciones con matrices.
 * El "Juego de la vida": una matriz de células vivas o muertas que evoluciona por generaciones.
 * Cada generación recorre la matriz, cuenta los 8 vecinos de cada celda y llena una matriz nueva.
 * Haz clic para dar vida o quitarla a una célula.
 * Ejecutar: java JuegoDeLaVida.java
 */
public class JuegoDeLaVida extends JFrame {
    static final int FILAS = 30, COLS = 45, T = 18;
    boolean[][] celdas = new boolean[FILAS][COLS];
    int generacion;
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    final Timer reloj = new Timer(150, e -> siguiente());

    JuegoDeLaVida() {
        super("Semana 12 · Juego de la vida con matrices");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton play = new JButton("▶ / ❚❚"), paso = new JButton("Un paso"), limpiar = new JButton("Limpiar"),
                azar = new JButton("Al azar"), planeador = new JButton("Planeadores");
        arriba.add(play); arriba.add(paso); arriba.add(limpiar); arriba.add(azar); arriba.add(planeador); arriba.add(info);
        play.addActionListener(e -> { if (reloj.isRunning()) reloj.stop(); else reloj.start(); });
        paso.addActionListener(e -> siguiente());
        limpiar.addActionListener(e -> { celdas = new boolean[FILAS][COLS]; generacion = 0; actualizar(); });
        azar.addActionListener(e -> { for (int f = 0; f < FILAS; f++) for (int c = 0; c < COLS; c++) celdas[f][c] = Math.random() < 0.25; generacion = 0; actualizar(); });
        planeador.addActionListener(e -> planeadores());
        lienzo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mousePressed(java.awt.event.MouseEvent e) {
                int f = e.getY() / T, c = e.getX() / T;
                if (f < FILAS && c < COLS) { celdas[f][c] = !celdas[f][c]; actualizar(); }
            }
        });
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        planeadores();
        reloj.start();
    }

    void planeadores() {
        celdas = new boolean[FILAS][COLS];
        int[][] forma = {{0, 1}, {1, 2}, {2, 0}, {2, 1}, {2, 2}};
        for (int k = 0; k < 4; k++) for (int[] p : forma) celdas[2 + k * 6 + p[0]][3 + k * 8 + p[1]] = true;
        // un "oscilador" de tres células
        celdas[20][30] = celdas[20][31] = celdas[20][32] = true;
        generacion = 0;
        actualizar();
    }

    /** Cuenta los vecinos vivos de (f, c); el tablero da la vuelta en los bordes. */
    int vecinos(int f, int c) {
        int n = 0;
        for (int df = -1; df <= 1; df++)
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) continue;
                if (celdas[(f + df + FILAS) % FILAS][(c + dc + COLS) % COLS]) n++;
            }
        return n;
    }

    void siguiente() {
        boolean[][] nueva = new boolean[FILAS][COLS];
        for (int f = 0; f < FILAS; f++)
            for (int c = 0; c < COLS; c++) {
                int v = vecinos(f, c);
                nueva[f][c] = celdas[f][c] ? (v == 2 || v == 3) : v == 3;   // reglas de Conway
            }
        celdas = nueva;
        generacion++;
        actualizar();
    }

    void actualizar() {
        int vivas = 0;
        for (boolean[] fila : celdas) for (boolean x : fila) if (x) vivas++;
        info.setText("  Generación " + generacion + " · células vivas: " + vivas + " · matriz " + FILAS + "×" + COLS);
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        Lienzo() { setPreferredSize(new Dimension(COLS * T, FILAS * T)); setBackground(new Color(0x1D1328)); }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int f = 0; f < FILAS; f++)
                for (int c = 0; c < COLS; c++) {
                    g.setColor(celdas[f][c] ? new Color(0x7CFC9A) : new Color(0x2B1F3A));
                    g.fillRoundRect(c * T + 1, f * T + 1, T - 2, T - 2, 5, 5);
                }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JuegoDeLaVida().setVisible(true));
    }
}
