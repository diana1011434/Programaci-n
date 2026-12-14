import java.awt.*;
import javax.swing.*;

/**
 * Semana 3 · Operadores, casting, IDE y entrada/salida.
 * Calculadora que muestra el resultado de cada operador de Java con dos números,
 * la diferencia entre división entera y real, el residuo (%) y el efecto del casting.
 * Ejecutar: java CalculadoraOperadores.java
 */
public class CalculadoraOperadores extends JFrame {
    final JTextField a = campo("17"), b = campo("5");
    final JTextArea salida = new JTextArea();

    CalculadoraOperadores() {
        super("Semana 3 · Calculadora de operadores");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        arriba.add(etiqueta("a ="));
        arriba.add(a);
        arriba.add(etiqueta("b ="));
        arriba.add(b);
        JButton calcular = new JButton("Calcular");
        calcular.setBackground(new Color(0x4B1F7E));
        calcular.setForeground(Color.WHITE);
        calcular.setFont(new Font("SansSerif", Font.BOLD, 15));
        arriba.add(calcular);
        calcular.addActionListener(e -> calcular());
        a.addActionListener(e -> calcular());
        b.addActionListener(e -> calcular());

        salida.setEditable(false);
        salida.setFont(new Font("Consolas", Font.PLAIN, 16));
        salida.setBackground(new Color(0x1D1328));
        salida.setForeground(new Color(0xF2ECFA));
        salida.setMargin(new Insets(14, 16, 14, 16));
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(salida), BorderLayout.CENTER);
        setSize(760, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        calcular();
    }

    JTextField campo(String t) {
        JTextField f = new JTextField(t, 6);
        f.setFont(new Font("Consolas", Font.BOLD, 18));
        return f;
    }

    JLabel etiqueta(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Consolas", Font.BOLD, 18));
        return l;
    }

    void calcular() {
        int x, y;
        try {
            x = Integer.parseInt(a.getText().trim());
            y = Integer.parseInt(b.getText().trim());
        } catch (NumberFormatException e) {
            salida.setText("Escribe dos números enteros.\n(Integer.parseInt lanzó NumberFormatException)");
            return;
        }
        StringBuilder s = new StringBuilder();
        s.append("// Aritméticos con int\n");
        s.append(String.format("a + b   = %d%n", x + y));
        s.append(String.format("a - b   = %d%n", x - y));
        s.append(String.format("a * b   = %d%n", x * y));
        if (y != 0) {
            s.append(String.format("a / b   = %d        <- división ENTERA: se pierden los decimales%n", x / y));
            s.append(String.format("a %% b   = %d        <- residuo de la división%n", x % y));
            s.append("\n// Casting\n");
            s.append(String.format("(double) a / b = %.4f   <- se convierte ANTES de dividir%n", (double) x / y));
            s.append(String.format("(double) (a / b) = %.4f <- se convierte DESPUÉS: ya se perdió%n", (double) (x / y)));
            s.append(String.format("(int) 9.99 = %d            <- el cast a int trunca, no redondea%n", (int) 9.99));
            s.append(String.format("Math.round(9.5) = %d%n", Math.round(9.5)));
        } else {
            s.append("a / b   -> ArithmeticException: no se puede dividir entre cero\n");
        }
        s.append("\n// Relacionales y lógicos (dan boolean)\n");
        s.append(String.format("a > b   = %b%n", x > y));
        s.append(String.format("a == b  = %b%n", x == y));
        s.append(String.format("a %% 2 == 0 (a es par) = %b%n", x % 2 == 0));
        s.append(String.format("a > 0 && b > 0 = %b%n", x > 0 && y > 0));
        s.append(String.format("a > 0 || b > 0 = %b%n", x > 0 || y > 0));
        s.append("\n// Precedencia: * / % antes que + -\n");
        s.append(String.format("a + b * 2   = %d%n", x + y * 2));
        s.append(String.format("(a + b) * 2 = %d%n", (x + y) * 2));
        s.append("\n// Incremento\n");
        int c = x;
        s.append(String.format("c = a; c++ -> c vale %d   ", ++c));
        c = x;
        int d = c++;
        s.append(String.format("d = c++ -> d = %d, c = %d%n", d, c));
        salida.setText(s.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraOperadores().setVisible(true));
    }
}
