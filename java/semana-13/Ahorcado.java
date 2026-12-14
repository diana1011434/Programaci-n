import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 13 · Cadenas de caracteres.
 * El ahorcado: la palabra secreta es un String y el avance se arma con un StringBuilder.
 * Usa charAt, indexOf, toUpperCase, length y contains.
 * Ejecutar: java Ahorcado.java
 */
public class Ahorcado extends JFrame {
    final String[] palabras = {"ALGORITMO", "VARIABLE", "COMPILADOR", "RECURSION", "MATRIZ", "CADENA", "METODO", "ARREGLO", "PROGRAMA", "CONDICIONAL"};
    String secreta;
    StringBuilder avance;
    String usadas;
    int errores;
    static final int MAX_ERRORES = 6;
    final JLabel palabra = new JLabel("", SwingConstants.CENTER);
    final JLabel estado = new JLabel(" ", SwingConstants.CENTER);
    final JPanel teclado = new JPanel(new GridLayout(3, 9, 4, 4));
    final Horca horca = new Horca();

    Ahorcado() {
        super("Semana 13 · El ahorcado con cadenas");
        palabra.setFont(new Font("Consolas", Font.BOLD, 40));
        estado.setFont(new Font("SansSerif", Font.BOLD, 16));
        for (char c = 'A'; c <= 'Z'; c++) {
            JButton b = new JButton(String.valueOf(c));
            b.setFont(new Font("SansSerif", Font.BOLD, 14));
            b.addActionListener(e -> { probar(b.getText().charAt(0)); b.setEnabled(false); });
            teclado.add(b);
        }
        JButton nueva = new JButton("Nueva");
        nueva.addActionListener(e -> nueva());
        teclado.add(nueva);
        JPanel centro = new JPanel(new BorderLayout(10, 10));
        centro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centro.add(palabra, BorderLayout.NORTH);
        centro.add(estado, BorderLayout.CENTER);
        centro.add(teclado, BorderLayout.SOUTH);
        add(horca, BorderLayout.WEST);
        add(centro, BorderLayout.CENTER);
        setSize(980, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        nueva();
    }

    void nueva() {
        secreta = palabras[new Random().nextInt(palabras.length)];
        avance = new StringBuilder("_".repeat(secreta.length()));
        usadas = "";
        errores = 0;
        for (Component c : teclado.getComponents()) c.setEnabled(true);
        actualizar("La palabra tiene " + secreta.length() + " letras.");
    }

    void probar(char letra) {
        if (terminado()) return;
        usadas += letra;
        if (secreta.indexOf(letra) == -1) {
            errores++;
            actualizar("La " + letra + " no está. Errores: " + errores + " de " + MAX_ERRORES);
        } else {
            int veces = 0;
            for (int i = 0; i < secreta.length(); i++)
                if (secreta.charAt(i) == letra) { avance.setCharAt(i, letra); veces++; }
            actualizar("¡Bien! La " + letra + " aparece " + veces + (veces == 1 ? " vez." : " veces."));
        }
        if (!avance.toString().contains("_")) actualizar("¡Ganaste! Era " + secreta + ".");
        else if (errores >= MAX_ERRORES) actualizar("Perdiste. La palabra era " + secreta + ".");
    }

    boolean terminado() { return errores >= MAX_ERRORES || !avance.toString().contains("_"); }

    void actualizar(String msg) {
        palabra.setText(String.join(" ", avance.toString().split("")));
        estado.setText("<html><center>" + msg + "<br><small>Letras usadas: " + (usadas.isEmpty() ? "ninguna" : usadas) + "</small></center></html>");
        horca.repaint();
    }

    class Horca extends JPanel {
        Horca() { setPreferredSize(new Dimension(300, 400)); }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(0x5E5470));
            g.drawLine(40, 380, 220, 380); g.drawLine(80, 380, 80, 40); g.drawLine(80, 40, 200, 40); g.drawLine(200, 40, 200, 80);
            g.setColor(new Color(0xC73A1F));
            if (errores > 0) g.drawOval(175, 80, 50, 50);
            if (errores > 1) g.drawLine(200, 130, 200, 240);
            if (errores > 2) g.drawLine(200, 160, 160, 210);
            if (errores > 3) g.drawLine(200, 160, 240, 210);
            if (errores > 4) g.drawLine(200, 240, 165, 310);
            if (errores > 5) g.drawLine(200, 240, 235, 310);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ahorcado().setVisible(true));
    }
}
