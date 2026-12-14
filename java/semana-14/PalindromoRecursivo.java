import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Semana 14 · Cadenas y recursión.
 * Verifica si una frase es palíndromo con un método recursivo y dibuja la pila de llamadas:
 * cada llamada compara el primer y el último carácter y se llama con la subcadena del medio.
 * Ejecutar: java PalindromoRecursivo.java
 */
public class PalindromoRecursivo extends JFrame {
    final JTextField frase = new JTextField("Anita lava la tina", 26);
    final List<String> llamadas = new ArrayList<>();
    boolean resultado;
    int visibles;
    final Pila pila = new Pila();
    final JLabel estado = new JLabel(" ");
    Timer reloj;

    PalindromoRecursivo() {
        super("Semana 14 · Palíndromo recursivo y la pila de llamadas");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        frase.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JButton verificar = new JButton("Verificar");
        arriba.add(new JLabel("Frase:")); arriba.add(frase); arriba.add(verificar);
        verificar.addActionListener(e -> verificar());
        frase.addActionListener(e -> verificar());
        estado.setFont(new Font("SansSerif", Font.BOLD, 16));
        estado.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(pila), BorderLayout.CENTER);
        add(estado, BorderLayout.SOUTH);
        setSize(820, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        verificar();
    }

    /** Quita espacios y signos, pasa a minúsculas y cambia tildes. */
    static String limpiar(String s) {
        String con = "áéíóúü", sin = "aeiouu";
        StringBuilder r = new StringBuilder();
        for (char c : s.toLowerCase().toCharArray()) {
            int i = con.indexOf(c);
            if (i >= 0) r.append(sin.charAt(i));
            else if (Character.isLetterOrDigit(c)) r.append(c);
        }
        return r.toString();
    }

    /** Caso base: 0 o 1 caracteres. Caso recursivo: extremos iguales y el centro es palíndromo. */
    boolean esPalindromo(String s, int nivel) {
        if (s.length() <= 1) { llamadas.add(nivel + "|\"" + s + "\"|caso base → true"); return true; }
        char a = s.charAt(0), b = s.charAt(s.length() - 1);
        if (a != b) { llamadas.add(nivel + "|\"" + s + "\"|'" + a + "' ≠ '" + b + "' → false"); return false; }
        llamadas.add(nivel + "|\"" + s + "\"|'" + a + "' = '" + b + "' → llamo con el centro");
        return esPalindromo(s.substring(1, s.length() - 1), nivel + 1);
    }

    void verificar() {
        llamadas.clear();
        String s = limpiar(frase.getText());
        resultado = esPalindromo(s, 0);
        visibles = 0;
        if (reloj != null) reloj.stop();
        reloj = new Timer(250, e -> {
            visibles++;
            pila.revalidate(); pila.repaint();
            if (visibles >= llamadas.size()) {
                reloj.stop();
                estado.setForeground(resultado ? new Color(0x0F7570) : new Color(0xC73A1F));
                estado.setText("\"" + frase.getText() + "\" " + (resultado ? "SÍ" : "NO") + " es palíndromo · " + llamadas.size() + " llamadas recursivas");
            }
        });
        estado.setText("Llamando…");
        estado.setForeground(Color.DARK_GRAY);
        reloj.start();
    }

    class Pila extends JPanel {
        @Override public Dimension getPreferredSize() { return new Dimension(760, 40 + llamadas.size() * 46); }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            for (int i = 0; i < Math.min(visibles, llamadas.size()); i++) {
                String[] p = llamadas.get(i).split("\\|");
                int nivel = Integer.parseInt(p[0]), x = 20 + nivel * 22, y = 20 + i * 46;
                boolean ultima = i == llamadas.size() - 1;
                g.setColor(ultima ? (resultado ? new Color(0xD8F0EE) : new Color(0xFDE4DE)) : new Color(0xF4EFFA));
                g.fillRoundRect(x, y, 720 - nivel * 22, 38, 12, 12);
                g.setColor(new Color(0x4B1F7E));
                g.drawRoundRect(x, y, 720 - nivel * 22, 38, 12, 12);
                g.setFont(new Font("Consolas", Font.BOLD, 14));
                g.drawString("esPalindromo(" + p[1] + ")", x + 10, y + 24);
                g.setFont(new Font("SansSerif", Font.PLAIN, 13));
                g.setColor(Color.DARK_GRAY);
                g.drawString(p[2], x + 380 - nivel * 10, y + 24);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PalindromoRecursivo().setVisible(true));
    }
}
