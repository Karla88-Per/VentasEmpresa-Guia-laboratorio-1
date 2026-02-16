package com.mycompany.ventasempresa;

import javax.swing.*;

public class Interfaz extends JFrame {

    private Empresa empresa;
    private JTextArea areaTexto;

    public Interfaz() {
        empresa = new Empresa(); // Crea la empresa y genera ventas

        setTitle("Sistema de Ventas - Empresa");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel titulo = new JLabel("Sistema de Ventas");
        titulo.setBounds(230, 10, 200, 30);
        add(titulo);

        JButton btnPromEmpresa = new JButton("Promedio Empresa");
        btnPromEmpresa.setBounds(50, 60, 150, 30);
        add(btnPromEmpresa);

        JButton btnPromSede = new JButton("Promedio por Sede");
        btnPromSede.setBounds(220, 60, 150, 30);
        add(btnPromSede);

        JButton btnAumentar = new JButton("Aumentar 15%");
        btnAumentar.setBounds(390, 60, 150, 30);
        add(btnAumentar);

        JButton btnDiasSobreMedia = new JButton("Días sobre media");
        btnDiasSobreMedia.setBounds(150, 110, 150, 30);
        add(btnDiasSobreMedia);

        areaTexto = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaTexto);
        scroll.setBounds(50, 160, 500, 280);
        add(scroll);

        // PROMEDIO EMPRESA
        btnPromEmpresa.addActionListener(e -> {
            double prom = empresa.getPromedioEmpresa();
            areaTexto.setText("Promedio semanal empresa: " + String.format("%.2f", prom));
        });

        // PROMEDIO POR SEDE
        btnPromSede.addActionListener(e -> {
            areaTexto.setText(empresa.promediosPorSede());
        });

        // AUMENTAR 15%
        btnAumentar.addActionListener(e -> {
            empresa.aumentarVentas();
            areaTexto.setText("Ventas aumentadas en un 15% donde estaban por debajo de la media.\n\n" + empresa.mostrarMatriz());
        });

        // DÍAS SOBRE MEDIA
        btnDiasSobreMedia.addActionListener(e -> {
            areaTexto.setText(empresa.diasSobreMedia());
        });

        // BOTÓN MOSTRAR MATRIZ DE VENTAS
        JButton btnMostrar = new JButton("Mostrar Ventas");
        btnMostrar.setBounds(320, 110, 150, 30);
        add(btnMostrar);

        btnMostrar.addActionListener(e -> {
            areaTexto.setText(empresa.mostrarMatriz());
        });
    }
}
