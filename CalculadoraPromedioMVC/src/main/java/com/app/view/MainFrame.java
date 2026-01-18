package com.app.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTextField txt1, txt2, txt3;
    private JButton btnCalcular;
    private JLabel lblResultado;

    public MainFrame() {
        setTitle("Calculadora de Promedios");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        init();
    }

    private void init() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));

        panel.add(new JLabel("Nota 1:"));
        txt1 = new JTextField();
        panel.add(txt1);

        panel.add(new JLabel("Nota 2:"));
        txt2 = new JTextField();
        panel.add(txt2);

        panel.add(new JLabel("Nota 3:"));
        txt3 = new JTextField();
        panel.add(txt3);

        btnCalcular = new JButton("Calcular Promedio");
        panel.add(btnCalcular);

        lblResultado = new JLabel("Promedio: ");
        panel.add(lblResultado);

        add(panel);
    }

    public double getNota1() {
        return Double.parseDouble(txt1.getText());
    }

    public double getNota2() {
        return Double.parseDouble(txt2.getText());
    }

    public double getNota3() {
        return Double.parseDouble(txt3.getText());
    }

    public void setResultado(double r) {
        lblResultado.setText(String.format("Promedio: %.2f", r));
    }

    public JButton getBtnCalcular() {
        return btnCalcular;
    }
}
