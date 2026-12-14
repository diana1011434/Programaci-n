import java.awt.*;
import javax.swing.*;

/**
 * Semana 6 · Condicionales anidados y switch.
 * Máquina expendedora: el código del producto se procesa con switch y la compra
 * valida con condicionales anidados (¿existe?, ¿hay unidades?, ¿alcanza el dinero?).
 * Ejecutar: java MaquinaExpendedora.java
 */
public class MaquinaExpendedora extends JFrame {
    final String[] nombres = {"Agua", "Jugo", "Gaseosa", "Papas", "Galletas", "Chocolatina", "Maní", "Café"};
    final int[] precios = {2000, 3500, 3000, 2500, 1800, 2200, 1500, 2800};
    final int[] unidades = {5, 3, 0, 4, 6, 2, 8, 1};
    int saldo = 0;
    final JLabel pantalla = new JLabel("Inserta monedas y escribe el código", SwingConstants.CENTER);
    final JLabel lblSaldo = new JLabel("Saldo: $0", SwingConstants.CENTER);
    final StringBuilder codigo = new StringBuilder();
    final JPanel vitrina = new JPanel(new GridLayout(2, 4, 8, 8));

    MaquinaExpendedora() {
        super("Semana 6 · Máquina expendedora con switch");
        vitrina.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        vitrina.setBackground(new Color(0x3A2A50));
        pintarVitrina();

        JPanel teclado = new JPanel(new GridLayout(5, 3, 6, 6));
        for (String k : new String[]{"A", "B", "C", "1", "2", "3", "4", "←", "OK"}) {
            JButton b = new JButton(k);
            b.setFont(new Font("SansSerif", Font.BOLD, 18));
            b.addActionListener(e -> tecla(k));
            teclado.add(b);
        }
        for (int m : new int[]{500, 1000, 2000}) {
            JButton b = new JButton("+$" + m);
            b.setBackground(new Color(0xE0A100));
            b.addActionListener(e -> { saldo += m; actualizar("Insertaste $" + m); });
            teclado.add(b);
        }
        JButton devolver = new JButton("Devolver");
        devolver.addActionListener(e -> { actualizar("Devueltos $" + saldo); saldo = 0; actualizar(pantalla.getText()); });
        teclado.add(devolver);

        pantalla.setFont(new Font("Consolas", Font.BOLD, 15));
        pantalla.setOpaque(true); pantalla.setBackground(Color.BLACK); pantalla.setForeground(new Color(0x7CFC9A));
        pantalla.setPreferredSize(new Dimension(320, 60));
        lblSaldo.setFont(new Font("SansSerif", Font.BOLD, 18));
        JPanel lado = new JPanel(new BorderLayout(8, 8));
        lado.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        lado.add(pantalla, BorderLayout.NORTH);
        lado.add(teclado, BorderLayout.CENTER);
        lado.add(lblSaldo, BorderLayout.SOUTH);
        add(vitrina, BorderLayout.CENTER);
        add(lado, BorderLayout.EAST);
        setSize(980, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void pintarVitrina() {
        vitrina.removeAll();
        for (int i = 0; i < nombres.length; i++) {
            String cod = (i < 4 ? "A" : "B") + (i % 4 + 1);
            JLabel l = new JLabel("<html><center><b style='font-size:16px'>" + cod + "</b><br>" + nombres[i] +
                                  "<br>$" + precios[i] + "<br><small>quedan " + unidades[i] + "</small></center></html>", SwingConstants.CENTER);
            l.setOpaque(true);
            l.setBackground(unidades[i] == 0 ? new Color(0x8A8A8A) : new Color(0xF4EFFA));
            vitrina.add(l);
        }
        vitrina.revalidate(); vitrina.repaint();
    }

    void tecla(String k) {
        switch (k) {
            case "←" -> { if (codigo.length() > 0) codigo.setLength(codigo.length() - 1); actualizar("Código: " + codigo); }
            case "OK" -> { comprar(codigo.toString()); codigo.setLength(0); }
            default -> { if (codigo.length() < 2) codigo.append(k); actualizar("Código: " + codigo); }
        }
    }

    /** switch convierte el código en una posición; los if anidados validan la compra. */
    void comprar(String cod) {
        int i = switch (cod) {
            case "A1" -> 0; case "A2" -> 1; case "A3" -> 2; case "A4" -> 3;
            case "B1" -> 4; case "B2" -> 5; case "B3" -> 6; case "B4" -> 7;
            default -> -1;
        };
        if (i == -1) {
            actualizar("Código " + cod + " no existe");
        } else {
            if (unidades[i] == 0) {
                actualizar(nombres[i] + " agotado");
            } else {
                if (saldo >= precios[i]) {
                    saldo -= precios[i];
                    unidades[i]--;
                    actualizar("Disfruta tu " + nombres[i] + (saldo > 0 ? ". Cambio: $" + saldo : ""));
                    saldo = 0;
                    pintarVitrina();
                } else {
                    actualizar("Faltan $" + (precios[i] - saldo));
                }
            }
        }
    }

    void actualizar(String msg) { pantalla.setText(msg); lblSaldo.setText("Saldo: $" + saldo); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MaquinaExpendedora().setVisible(true));
    }
}
