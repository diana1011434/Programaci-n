import java.awt.*;
import java.util.Random;
import javax.swing.*;

/**
 * Semana 8 · Ciclo for e introducción a los arreglos.
 * Guarda las temperaturas de 14 días en un arreglo y, con ciclos for, calcula el promedio,
 * la máxima, la mínima y cuántos días superaron el promedio. Todo se dibuja como gráfico de barras.
 * Ejecutar: java RegistroTemperaturas.java
 */
public class RegistroTemperaturas extends JFrame {
    final double[] temp = new double[14];
    final Random azar = new Random(7);
    final Grafico grafico = new Grafico();
    final JLabel resumen = new JLabel(" ");

    RegistroTemperaturas() {
        super("Semana 8 · Registro de temperaturas con arreglos");
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JButton generar = new JButton("Generar datos");
        JButton editar = new JButton("Cambiar un día");
        arriba.add(generar);
        arriba.add(editar);
        arriba.add(new JLabel("Haz clic en una barra para cambiar su valor."));
        generar.addActionListener(e -> generar());
        editar.addActionListener(e -> editarDia(-1));
        resumen.setFont(new Font("Consolas", Font.BOLD, 15));
        resumen.setBorder(BorderFactory.createEmptyBorder(8, 14, 10, 14));
        grafico.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                int i = (e.getX() - 60) / grafico.anchoBarra();
                if (i >= 0 && i < temp.length) editarDia(i);
            }
        });
        add(arriba, BorderLayout.NORTH);
        add(grafico, BorderLayout.CENTER);
        add(resumen, BorderLayout.SOUTH);
        setSize(960, 560);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        generar();
    }

    void generar() {
        for (int i = 0; i < temp.length; i++) {                 // llenar el arreglo
            temp[i] = Math.round((14 + azar.nextDouble() * 14) * 10) / 10.0;
        }
        calcular();
    }

    void editarDia(int i) {
        if (i < 0) {
            String d = JOptionPane.showInputDialog(this, "¿Qué día (1 a " + temp.length + ")?");
            if (d == null) return;
            try { i = Integer.parseInt(d.trim()) - 1; } catch (NumberFormatException ex) { return; }
            if (i < 0 || i >= temp.length) return;
        }
        String v = JOptionPane.showInputDialog(this, "Temperatura del día " + (i + 1) + ":", temp[i]);
        if (v == null) return;
        try { temp[i] = Double.parseDouble(v.trim().replace(',', '.')); } catch (NumberFormatException ex) { return; }
        calcular();
    }

    double promedio, max, min;
    int diaMax, diaMin, sobrePromedio;

    void calcular() {
        double suma = 0;
        for (int i = 0; i < temp.length; i++) suma += temp[i];
        promedio = suma / temp.length;
        max = temp[0]; min = temp[0]; diaMax = 0; diaMin = 0;
        for (int i = 1; i < temp.length; i++) {
            if (temp[i] > max) { max = temp[i]; diaMax = i; }
            if (temp[i] < min) { min = temp[i]; diaMin = i; }
        }
        sobrePromedio = 0;
        for (double t : temp) if (t > promedio) sobrePromedio++;   // for-each
        resumen.setText(String.format("Promedio %.1f °C  ·  Máxima %.1f (día %d)  ·  Mínima %.1f (día %d)  ·  Días sobre el promedio: %d",
                promedio, max, diaMax + 1, min, diaMin + 1, sobrePromedio));
        grafico.repaint();
    }

    class Grafico extends JPanel {
        int anchoBarra() { return (getWidth() - 90) / temp.length; }

        @Override protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int alto = getHeight() - 70, base = alto + 20, ab = anchoBarra();
            double escala = alto / 35.0;
            g.setColor(Color.LIGHT_GRAY);
            g.setFont(new Font("SansSerif", Font.PLAIN, 11));
            for (int t = 0; t <= 35; t += 5) {
                int y = base - (int) (t * escala);
                g.drawLine(55, y, getWidth() - 20, y);
                g.drawString(t + "°", 25, y + 4);
            }
            for (int i = 0; i < temp.length; i++) {
                int h = (int) (temp[i] * escala), x = 60 + i * ab;
                g.setColor(i == diaMax ? new Color(0xC73A1F) : i == diaMin ? new Color(0x3B82F6) : temp[i] > promedio ? new Color(0x7A4FB0) : new Color(0xB9A6D6));
                g.fillRoundRect(x + 4, base - h, ab - 8, h, 8, 8);
                g.setColor(Color.DARK_GRAY);
                g.setFont(new Font("SansSerif", Font.BOLD, 12));
                g.drawString(String.valueOf(temp[i]), x + 6, base - h - 6);
                g.setFont(new Font("SansSerif", Font.PLAIN, 11));
                g.drawString("[" + i + "]", x + ab / 2 - 10, base + 16);
            }
            int yp = base - (int) (promedio * escala);
            g.setColor(new Color(0x0F7570));
            g.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1, new float[]{8, 6}, 0));
            g.drawLine(55, yp, getWidth() - 20, yp);
            g.drawString(String.format("promedio %.1f", promedio), getWidth() - 120, yp - 6);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistroTemperaturas().setVisible(true));
    }
}
