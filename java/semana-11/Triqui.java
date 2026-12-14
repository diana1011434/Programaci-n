import java.awt.*;
import javax.swing.*;

/**
 * Semana 11 · Matrices.
 * Triqui (tres en línea) para dos jugadores. El tablero es una matriz char[3][3] y la
 * revisión del ganador recorre filas, columnas y diagonales con ciclos anidados.
 * Ejecutar: java Triqui.java
 */
public class Triqui extends JFrame {
    final char[][] tablero = new char[3][3];
    char turno = 'X';
    int[][] linea;                     // casillas de la línea ganadora
    final JLabel estado = new JLabel("Turno de X", SwingConstants.CENTER);
    final JTextArea matriz = new JTextArea();
    final Lienzo lienzo = new Lienzo();
    int victoriasX, victoriasO, empates;

    Triqui() {
        super("Semana 11 · Triqui con una matriz 3×3");
        estado.setFont(new Font("SansSerif", Font.BOLD, 20));
        estado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        matriz.setEditable(false);
        matriz.setFont(new Font("Consolas", Font.PLAIN, 16));
        matriz.setBackground(new Color(0x1D1328));
        matriz.setForeground(new Color(0xF2ECFA));
        matriz.setMargin(new Insets(14, 14, 14, 14));
        JButton nueva = new JButton("Nueva partida");
        nueva.addActionListener(e -> reiniciar());
        JPanel lado = new JPanel(new BorderLayout(6, 6));
        lado.add(matriz, BorderLayout.CENTER);
        lado.add(nueva, BorderLayout.SOUTH);
        lado.setPreferredSize(new Dimension(300, 360));
        lado.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        lienzo.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mousePressed(java.awt.event.MouseEvent e) {
                int t = lienzo.tam();
                jugar(e.getY() / t, e.getX() / t);
            }
        });
        add(estado, BorderLayout.NORTH);
        add(lienzo, BorderLayout.CENTER);
        add(lado, BorderLayout.EAST);
        setSize(800, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        reiniciar();
        // partida de muestra a medio camino
        jugar(1, 1); jugar(0, 0); jugar(0, 2); jugar(2, 0);
    }

    void reiniciar() {
        for (int f = 0; f < 3; f++) for (int c = 0; c < 3; c++) tablero[f][c] = ' ';
        turno = 'X'; linea = null;
        actualizar("Turno de X");
    }

    void jugar(int f, int c) {
        if (f < 0 || f > 2 || c < 0 || c > 2 || tablero[f][c] != ' ' || linea != null) return;
        tablero[f][c] = turno;
        linea = ganador();
        if (linea != null) {
            if (turno == 'X') victoriasX++; else victoriasO++;
            actualizar("¡Ganó " + turno + "!");
        } else if (lleno()) {
            empates++;
            linea = new int[0][];
            actualizar("Empate");
        } else {
            turno = turno == 'X' ? 'O' : 'X';
            actualizar("Turno de " + turno);
        }
    }

    /** Recorre las 8 líneas posibles y devuelve la ganadora, o null. */
    int[][] ganador() {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] != ' ' && tablero[i][0] == tablero[i][1] && tablero[i][1] == tablero[i][2]) return new int[][]{{i, 0}, {i, 2}};
            if (tablero[0][i] != ' ' && tablero[0][i] == tablero[1][i] && tablero[1][i] == tablero[2][i]) return new int[][]{{0, i}, {2, i}};
        }
        if (tablero[1][1] != ' ' && tablero[0][0] == tablero[1][1] && tablero[1][1] == tablero[2][2]) return new int[][]{{0, 0}, {2, 2}};
        if (tablero[1][1] != ' ' && tablero[0][2] == tablero[1][1] && tablero[1][1] == tablero[2][0]) return new int[][]{{0, 2}, {2, 0}};
        return null;
    }

    boolean lleno() {
        for (char[] fila : tablero) for (char x : fila) if (x == ' ') return false;
        return true;
    }

    void actualizar(String msg) {
        estado.setText(msg);
        StringBuilder s = new StringBuilder("char[][] tablero =\n");
        for (int f = 0; f < 3; f++) {
            s.append("  { ");
            for (int c = 0; c < 3; c++) s.append('\'').append(tablero[f][c]).append('\'').append(c < 2 ? ", " : " }");
            s.append(f < 2 ? ",\n" : "\n");
        }
        s.append("\nVictorias X: ").append(victoriasX).append("\nVictorias O: ").append(victoriasO).append("\nEmpates: ").append(empates);
        matriz.setText(s.toString());
        lienzo.repaint();
    }

    class Lienzo extends JPanel {
        int tam() { return Math.min(getWidth(), getHeight()) / 3; }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int t = tam();
            g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(0x4B1F7E));
            for (int i = 1; i < 3; i++) { g.drawLine(i * t, 10, i * t, 3 * t - 10); g.drawLine(10, i * t, 3 * t - 10, i * t); }
            for (int f = 0; f < 3; f++)
                for (int c = 0; c < 3; c++) {
                    int x = c * t, y = f * t, m = t / 4;
                    g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawString("[" + f + "][" + c + "]", x + 6, y + 16);
                    g.setStroke(new BasicStroke(10, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    if (tablero[f][c] == 'X') { g.setColor(new Color(0xC73A1F)); g.drawLine(x + m, y + m, x + t - m, y + t - m); g.drawLine(x + t - m, y + m, x + m, y + t - m); }
                    if (tablero[f][c] == 'O') { g.setColor(new Color(0x0F7570)); g.drawOval(x + m, y + m, t - 2 * m, t - 2 * m); }
                }
            if (linea != null && linea.length == 2) {
                g.setColor(new Color(0xE0A100));
                g.setStroke(new BasicStroke(8, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(linea[0][1] * t + t / 2, linea[0][0] * t + t / 2, linea[1][1] * t + t / 2, linea[1][0] * t + t / 2);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Triqui().setVisible(true));
    }
}
