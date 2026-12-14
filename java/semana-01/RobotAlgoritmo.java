import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 1 · Problema, algoritmo, lenguaje y programa.
 * Escribe un algoritmo (una lista de instrucciones) para que el robot llegue a la estrella
 * sin chocar con los muros. Ejecuta paso a paso y observa cómo se sigue la secuencia.
 * Ejecutar: java RobotAlgoritmo.java
 */
public class RobotAlgoritmo extends JFrame {
    static final int N = 8, T = 60;                       // tamaño del tablero y de cada casilla
    // 0 = libre, 1 = muro, 2 = meta
    final int[][] mapa = {
        {0, 0, 0, 1, 0, 0, 0, 0},
        {1, 1, 0, 1, 0, 1, 1, 0},
        {0, 0, 0, 0, 0, 1, 0, 0},
        {0, 1, 1, 1, 0, 1, 0, 1},
        {0, 0, 0, 1, 0, 0, 0, 0},
        {1, 1, 0, 1, 1, 1, 1, 0},
        {0, 0, 0, 0, 0, 0, 1, 0},
        {0, 1, 1, 1, 1, 0, 0, 2}};
    int fila, col, dir;                                   // dir: 0 derecha, 1 abajo, 2 izquierda, 3 arriba
    final List<String> programa = new ArrayList<>();
    int paso;
    final DefaultListModel<String> modelo = new DefaultListModel<>();
    final JList<String> lista = new JList<>(modelo);
    final JLabel estado = new JLabel("Arma tu algoritmo y pulsa Ejecutar.");
    final Tablero tablero = new Tablero();
    Timer reloj;

    RobotAlgoritmo() {
        super("Semana 1 · Algoritmo para el robot");
        JPanel botones = new JPanel(new GridLayout(0, 1, 6, 6));
        for (String ins : new String[]{"AVANZAR", "GIRAR DERECHA", "GIRAR IZQUIERDA"}) {
            JButton b = boton(ins, new Color(0x4B1F7E));
            b.addActionListener(e -> { programa.add(ins); modelo.addElement((modelo.size() + 1) + ". " + ins); });
            botones.add(b);
        }
        JButton ejecutar = boton("▶ Ejecutar", new Color(0x0F7570));
        JButton borrar = boton("Borrar último", new Color(0x777777));
        JButton reiniciar = boton("Reiniciar", new Color(0xC73A1F));
        JButton ejemplo = boton("Cargar ejemplo", new Color(0x777777));
        botones.add(ejecutar); botones.add(borrar); botones.add(ejemplo); botones.add(reiniciar);
        ejecutar.addActionListener(e -> ejecutar());
        borrar.addActionListener(e -> { if (!programa.isEmpty()) { programa.remove(programa.size() - 1); modelo.remove(modelo.size() - 1); } });
        reiniciar.addActionListener(e -> { programa.clear(); modelo.clear(); ubicar(); });
        ejemplo.addActionListener(e -> cargarEjemplo());

        JPanel derecha = new JPanel(new BorderLayout(8, 8));
        derecha.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        derecha.add(botones, BorderLayout.NORTH);
        lista.setFont(new Font("Consolas", Font.PLAIN, 14));
        derecha.add(new JScrollPane(lista), BorderLayout.CENTER);
        derecha.setPreferredSize(new Dimension(260, N * T));

        estado.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        estado.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(tablero, BorderLayout.CENTER);
        add(derecha, BorderLayout.EAST);
        add(estado, BorderLayout.SOUTH);
        ubicar();
        cargarEjemplo();
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    JButton boton(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c); b.setForeground(Color.WHITE); b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        return b;
    }

    void ubicar() { fila = 0; col = 0; dir = 0; paso = 0; tablero.repaint(); estado.setText("Robot en la salida."); }

    /** Un algoritmo de ejemplo incompleto: el estudiante debe terminarlo. */
    void cargarEjemplo() {
        programa.clear(); modelo.clear();
        for (String s : new String[]{"AVANZAR", "AVANZAR", "GIRAR DERECHA", "AVANZAR", "AVANZAR"}) {
            programa.add(s); modelo.addElement((modelo.size() + 1) + ". " + s);
        }
    }

    void ejecutar() {
        if (reloj != null && reloj.isRunning()) return;
        ubicar();
        reloj = new Timer(450, e -> {
            if (paso >= programa.size()) {
                reloj.stop();
                estado.setText(mapa[fila][col] == 2 ? "¡Llegaste a la meta con " + programa.size() + " instrucciones!" : "El algoritmo terminó, pero el robot no llegó a la meta.");
                return;
            }
            lista.setSelectedIndex(paso);
            String ins = programa.get(paso++);
            switch (ins) {
                case "GIRAR DERECHA" -> dir = (dir + 1) % 4;
                case "GIRAR IZQUIERDA" -> dir = (dir + 3) % 4;
                default -> {
                    int nf = fila + new int[]{0, 1, 0, -1}[dir], nc = col + new int[]{1, 0, -1, 0}[dir];
                    if (nf < 0 || nc < 0 || nf >= N || nc >= N || mapa[nf][nc] == 1) {
                        reloj.stop();
                        estado.setText("¡Choque en la instrucción " + paso + "! Revisa tu algoritmo.");
                        tablero.repaint();
                        return;
                    }
                    fila = nf; col = nc;
                }
            }
            estado.setText("Paso " + paso + ": " + ins);
            tablero.repaint();
        });
        reloj.start();
    }

    class Tablero extends JPanel {
        Tablero() { setPreferredSize(new Dimension(N * T, N * T)); }
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int f = 0; f < N; f++)
                for (int c = 0; c < N; c++) {
                    g.setColor(mapa[f][c] == 1 ? new Color(0x3A2A50) : (f + c) % 2 == 0 ? new Color(0xF4EFFA) : Color.WHITE);
                    g.fillRect(c * T, f * T, T, T);
                    if (mapa[f][c] == 2) { g.setColor(new Color(0xE0A100)); g.setFont(new Font("SansSerif", Font.BOLD, 40)); g.drawString("★", c * T + 12, f * T + 45); }
                }
            // robot: círculo con una flecha que indica hacia dónde mira
            int x = col * T + T / 2, y = fila * T + T / 2;
            g.setColor(new Color(0xC73A1F));
            g.fillOval(x - 22, y - 22, 44, 44);
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(4));
            int dx = new int[]{1, 0, -1, 0}[dir] * 16, dy = new int[]{0, 1, 0, -1}[dir] * 16;
            g.drawLine(x, y, x + dx, y + dy);
            g.fillOval(x + dx - 5, y + dy - 5, 10, 10);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RobotAlgoritmo().setVisible(true));
    }
}
