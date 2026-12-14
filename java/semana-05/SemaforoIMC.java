import java.awt.*;
import javax.swing.*;

/**
 * Semana 5 · Árboles de decisión e instrucciones condicionales.
 * Calcula el índice de masa corporal (IMC) y lo clasifica con if / else if / else.
 * El árbol de decisión se dibuja y se resalta el camino que tomó el programa.
 * Ejecutar: java SemaforoIMC.java
 */
public class SemaforoIMC extends JFrame {
    final JSlider peso = new JSlider(35, 150, 68);
    final JSlider estatura = new JSlider(140, 205, 170);
    final Arbol arbol = new Arbol();
    double imc;
    int rama;   // 0 bajo, 1 normal, 2 sobrepeso, 3 obesidad

    SemaforoIMC() {
        super("Semana 5 · Árbol de decisión del IMC");
        JPanel controles = new JPanel(new GridLayout(2, 1));
        controles.add(fila("Peso (kg)", peso));
        controles.add(fila("Estatura (cm)", estatura));
        peso.addChangeListener(e -> calcular());
        estatura.addChangeListener(e -> calcular());
        add(controles, BorderLayout.NORTH);
        add(arbol, BorderLayout.CENTER);
        setSize(920, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        calcular();
    }

    JPanel fila(String t, JSlider s) {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        JLabel l = new JLabel(t);
        l.setPreferredSize(new Dimension(120, 20));
        s.setMajorTickSpacing(10); s.setPaintLabels(true);
        p.add(l, BorderLayout.WEST); p.add(s);
        return p;
    }

    void calcular() {
        double m = estatura.getValue() / 100.0;
        imc = peso.getValue() / (m * m);
        // El árbol de decisión en código
        if (imc < 18.5) rama = 0;
        else if (imc < 25) rama = 1;
        else if (imc < 30) rama = 2;
        else rama = 3;
        arbol.repaint();
    }

    class Arbol extends JPanel {
        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            String[] preguntas = {"imc < 18.5 ?", "imc < 25 ?", "imc < 30 ?"};
            String[] resultados = {"Bajo peso", "Normal", "Sobrepeso", "Obesidad"};
            Color[] colores = {new Color(0x3B82F6), new Color(0x0F7570), new Color(0xE0A100), new Color(0xC73A1F)};
            g.setFont(new Font("SansSerif", Font.BOLD, 20));
            g.setColor(new Color(0x4B1F7E));
            g.drawString(String.format("IMC = %d / (%.2f)² = %.1f", peso.getValue(), estatura.getValue() / 100.0, imc), 30, 40);
            for (int i = 0; i < 3; i++) {
                int x = 60 + i * 200, y = 80 + i * 110;
                boolean activo = rama >= i;                       // el programa pasó por esta pregunta
                rombo(g, x, y, preguntas[i], activo);
                // rama "sí" hacia abajo-izquierda: resultado i
                int rx = x - 10, ry = y + 140;
                flecha(g, x + 80, y + 70, rx + 75, ry, rama == i, "sí");
                caja(g, rx, ry, resultados[i], colores[i], rama == i);
                // rama "no" hacia la siguiente pregunta
                if (i < 2) flecha(g, x + 160, y + 35, x + 200, y + 110 + 35, rama > i, "no");
            }
            flecha(g, 60 + 2 * 200 + 160, 80 + 220 + 35, 720, 80 + 220 + 140, rama == 3, "no");
            caja(g, 650, 80 + 220 + 140, resultados[3], colores[3], rama == 3);
            g.setFont(new Font("Consolas", Font.PLAIN, 14));
            g.setColor(Color.DARK_GRAY);
            String[] codigo = {"if (imc < 18.5)      categoria = \"Bajo peso\";", "else if (imc < 25)  categoria = \"Normal\";",
                               "else if (imc < 30)  categoria = \"Sobrepeso\";", "else                categoria = \"Obesidad\";"};
            for (int i = 0; i < 4; i++) {
                if (i == rama) { g.setColor(new Color(0xF4EFFA)); g.fillRect(470, 20 + i * 20, 400, 20); g.setColor(new Color(0x4B1F7E)); }
                else g.setColor(Color.GRAY);
                g.drawString(codigo[i], 475, 35 + i * 20);
            }
        }

        void rombo(Graphics2D g, int x, int y, String t, boolean activo) {
            Polygon p = new Polygon(new int[]{x + 80, x + 160, x + 80, x}, new int[]{y, y + 35, y + 70, y + 35}, 4);
            g.setColor(activo ? new Color(0xF4EFFA) : new Color(0xF2F2F2));
            g.fill(p);
            g.setColor(activo ? new Color(0x4B1F7E) : Color.LIGHT_GRAY);
            g.setStroke(new BasicStroke(activo ? 3 : 1));
            g.draw(p);
            g.setFont(new Font("Consolas", Font.BOLD, 14));
            g.drawString(t, x + 30, y + 40);
        }

        void caja(Graphics2D g, int x, int y, String t, Color c, boolean activo) {
            g.setColor(activo ? c : new Color(0xEEEEEE));
            g.fillRoundRect(x, y, 150, 50, 16, 16);
            g.setColor(activo ? Color.WHITE : Color.GRAY);
            g.setFont(new Font("SansSerif", Font.BOLD, 16));
            g.drawString(t, x + 20, y + 31);
        }

        void flecha(Graphics2D g, int x1, int y1, int x2, int y2, boolean activo, String txt) {
            g.setColor(activo ? new Color(0xC73A1F) : Color.LIGHT_GRAY);
            g.setStroke(new BasicStroke(activo ? 3 : 1.5f));
            g.drawLine(x1, y1, x2, y2);
            g.fillOval(x2 - 5, y2 - 5, 10, 10);
            g.setFont(new Font("SansSerif", Font.BOLD, 13));
            g.drawString(txt, (x1 + x2) / 2 + 6, (y1 + y2) / 2);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SemaforoIMC().setVisible(true));
    }
}
