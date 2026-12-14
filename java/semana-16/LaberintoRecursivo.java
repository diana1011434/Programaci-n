import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 16 · Recursión avanzada (backtracking).
 * Genera un laberinto nuevo con recursión (excavando caminos al azar) y luego lo resuelve
 * con backtracking: prueba un camino, y si llega a un callejón sin salida, retrocede.
 * Ejecutar: java LaberintoRecursivo.java
 */
public class LaberintoRecursivo extends JFrame {
    static final int N = 31, T = 18;                 // tamaño impar: paredes y pasillos alternados
    static final int PARED = 0, LIBRE = 1, CAMINO = 2, VISITADO = 3;
    int[][] lab = new int[N][N];
    final List<int[]> pasos = new ArrayList<>();     // registro de la búsqueda para animarla
    int mostrados, intentos;
    final JLabel info = new JLabel(" ");
    final Lienzo lienzo = new Lienzo();
    Timer reloj;
    final Random azar = new Random();

    LaberintoRecursivo() {
        super("Semana 16 · Laberinto: generación y solución recursiva");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        JButton nuevo = new JButton("Nuevo laberinto"), resolver = new JButton("Resolver con backtracking");
        arriba.add(nuevo); arriba.add(resolver); arriba.add(info);
        nuevo.addActionListener(e -> nuevo());
        resolver.addActionListener(e -> resolver());
        add(arriba, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        nuevo();
        resolver();
    }

    void nuevo() {
        if (reloj != null) reloj.stop();
        lab = new int[N][N];
        excavar(1, 1);
        pasos.clear(); mostrados = 0;
        info.setText("Laberinto de " + N + "×" + N + " generado recursivamente.");
        lienzo.repaint();
    }

    /** Generación recursiva: desde (f, c) abre un pasillo hacia un vecino a dos casillas no visitado. */
    void excavar(int f, int c) {
        lab[f][c] = LIBRE;
        List<int[]> dirs = new ArrayList<>(List.of(new int[]{0, 2}, new int[]{2, 0}, new int[]{0, -2}, new int[]{-2, 0}));
        Collections.shuffle(dirs, azar);
        for (int[] d : dirs) {
            int nf = f + d[0], nc = c + d[1];
            if (nf > 0 && nc > 0 && nf < N - 1 && nc < N - 1 && lab[nf][nc] == PARED) {
                lab[f + d[0] / 2][c + d[1] / 2] = LIBRE;
                excavar(nf, nc);
            }
        }
    }

    /** Backtracking: devuelve true si desde (f, c) se llega a la salida. */
    boolean buscar(int f, int c) {
        if (lab[f][c] != LIBRE) return false;
        intentos++;
        lab[f][c] = CAMINO; pasos.add(new int[]{f, c, CAMINO});
        if (f == N - 2 && c == N - 2) return true;                       // caso base: salida
        if (buscar(f, c + 1) || buscar(f + 1, c) || buscar(f, c - 1) || buscar(f - 1, c)) return true;
        lab[f][c] = VISITADO; pasos.add(new int[]{f, c, VISITADO});       // retroceder
        return false;
    }

    void resolver() {
        if (reloj != null) reloj.stop();
        for (int f = 0; f < N; f++) for (int c = 0; c < N; c++) if (lab[f][c] != PARED) lab[f][c] = LIBRE;
        pasos.clear(); intentos = 0;
        int[][] copia = new int[N][];
        for (int f = 0; f < N; f++) copia[f] = lab[f].clone();
        boolean ok = buscar(1, 1);
        lab = copia;                                     // se anima desde el laberinto limpio
        mostrados = 0;
        reloj = new Timer(12, e -> {
            for (int k = 0; k < 4 && mostrados < pasos.size(); k++, mostrados++) {
                int[] p = pasos.get(mostrados);
                lab[p[0]][p[1]] = p[2];
            }
            if (mostrados >= pasos.size()) { reloj.stop(); info.setText((ok ? "Salida encontrada" : "Sin salida") + " · casillas probadas: " + intentos); }
            else info.setText("Buscando… paso " + mostrados + " de " + pasos.size());
            lienzo.repaint();
        });
        reloj.start();
    }

    class Lienzo extends JPanel {
        Lienzo() { setPreferredSize(new Dimension(N * T, N * T)); }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int f = 0; f < N; f++)
                for (int c = 0; c < N; c++) {
                    g.setColor(switch (lab[f][c]) {
                        case PARED -> new Color(0x3A2A50);
                        case CAMINO -> new Color(0x0F7570);
                        case VISITADO -> new Color(0xF6C9BE);
                        default -> Color.WHITE;
                    });
                    g.fillRect(c * T, f * T, T, T);
                }
            g.setColor(new Color(0xE0A100));
            g.fillOval((N - 2) * T + 2, (N - 2) * T + 2, T - 4, T - 4);
            g.setColor(new Color(0xC73A1F));
            g.fillOval(T + 2, T + 2, T - 4, T - 4);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LaberintoRecursivo().setVisible(true));
    }
}
