/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.juegogato;

/**
 *
 * @author Manuel
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Juegogato extends JFrame {
    private JButton[][] botones = new JButton[3][3];
    private boolean turnoX = true;
    private int movimientos = 0;

    // Contadores de puntuación
    private int puntosX = 0;
    private int puntosO = 0;
    private int empates = 0;

    // Etiquetas para mostrar la puntuación
    private JLabel labelX;
    private JLabel labelO;
    private JLabel labelEmpates;
    private JLabel labelTurno;  // Muestra de quién es el turno

    public Juegogato() {
        setTitle("Juego del Gato");
        setSize(420, 550);  // Más alto para el contador arriba
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(240, 240, 245));

        // Panel superior para puntuación y turno
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new GridLayout(4, 1));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelSuperior.setBackground(new Color(220, 220, 230));

        labelTurno = new JLabel("Turno: X", SwingConstants.CENTER);
        labelTurno.setFont(new Font("Arial", Font.BOLD, 20));
        panelSuperior.add(labelTurno);

        labelX = new JLabel("X: 0 victorias", SwingConstants.CENTER);
        labelX.setFont(new Font("Arial", Font.BOLD, 18));
        labelX.setForeground(new Color(40, 100, 255));
        panelSuperior.add(labelX);

        labelO = new JLabel("O: 0 victorias", SwingConstants.CENTER);
        labelO.setFont(new Font("Arial", Font.BOLD, 18));
        labelO.setForeground(new Color(220, 30, 30));
        panelSuperior.add(labelO);

        labelEmpates = new JLabel("Empates: 0", SwingConstants.CENTER);
        labelEmpates.setFont(new Font("Arial", Font.BOLD, 16));
        panelSuperior.add(labelEmpates);

        add(panelSuperior, BorderLayout.NORTH);

        // Tablero
        JPanel panelTablero = new JPanel();
        panelTablero.setLayout(new GridLayout(3, 3));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        inicializarBotones(panelTablero);
        add(panelTablero, BorderLayout.CENTER);

        // Botón reiniciar
        JButton btnReiniciar = new JButton("Reiniciar Tablero");
        btnReiniciar.setFont(new Font("Arial", Font.BOLD, 18));
        btnReiniciar.setBackground(new Color(50, 150, 50));
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.setFocusPainted(false);
        btnReiniciar.addActionListener(e -> reiniciarTablero());
        add(btnReiniciar, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void inicializarBotones(JPanel panel) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j] = new JButton("");
                botones[i][j].setFont(new Font("Arial", Font.BOLD, 70));
                botones[i][j].setFocusPainted(false);
                botones[i][j].setBackground(Color.WHITE);
                botones[i][j].setOpaque(true);

                botones[i][j].addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JButton btn = (JButton) e.getSource();
                        if (btn.getText().equals("")) {
                            if (turnoX) {
                                btn.setText("X");
                                btn.setForeground(new Color(40, 100, 255));
                            } else {
                                btn.setText("O");
                                btn.setForeground(new Color(220, 30, 30));
                            }
                            movimientos++;

                            if (verificarGanador()) {
                                marcarGanador();
                                if (turnoX) {
                                    puntosX++;
                                    labelX.setText("X: " + puntosX + " victorias");
                                } else {
                                    puntosO++;
                                    labelO.setText("O: " + puntosO + " victorias");
                                }
                                JOptionPane.showMessageDialog(null,
                                        "¡Ganó " + (turnoX ? "X" : "O") + "!",
                                        "¡Tenemos ganador!", JOptionPane.INFORMATION_MESSAGE);
                                desactivarBotones();
                            } else if (movimientos == 9) {
                                empates++;
                                labelEmpates.setText("Empates: " + empates);
                                JOptionPane.showMessageDialog(null,
                                        "¡Empate!",
                                        "Juego terminado", JOptionPane.INFORMATION_MESSAGE);
                            }

                            turnoX = !turnoX;
                            actualizarLabelTurno();
                        }
                    }
                });

                panel.add(botones[i][j]);
            }
        }
    }

    private void actualizarLabelTurno() {
        labelTurno.setText("Turno: " + (turnoX ? "X" : "O"));
    }

    private void marcarGanador() {
        Color colorGanador = new Color(180, 255, 180);
        // (el mismo código de antes para resaltar filas, columnas, diagonales)
        for (int i = 0; i < 3; i++) {
            if (!botones[i][0].getText().isEmpty()
                    && botones[i][0].getText().equals(botones[i][1].getText())
                    && botones[i][1].getText().equals(botones[i][2].getText())) {
                botones[i][0].setBackground(colorGanador);
                botones[i][1].setBackground(colorGanador);
                botones[i][2].setBackground(colorGanador);
                return;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (!botones[0][i].getText().isEmpty()
                    && botones[0][i].getText().equals(botones[1][i].getText())
                    && botones[1][i].getText().equals(botones[2][i].getText())) {
                botones[0][i].setBackground(colorGanador);
                botones[1][i].setBackground(colorGanador);
                botones[2][i].setBackground(colorGanador);
                return;
            }
        }
        if (!botones[0][0].getText().isEmpty()
                && botones[0][0].getText().equals(botones[1][1].getText())
                && botones[1][1].getText().equals(botones[2][2].getText())) {
            botones[0][0].setBackground(colorGanador);
            botones[1][1].setBackground(colorGanador);
            botones[2][2].setBackground(colorGanador);
            return;
        }
        if (!botones[0][2].getText().isEmpty()
                && botones[0][2].getText().equals(botones[1][1].getText())
                && botones[1][1].getText().equals(botones[2][0].getText())) {
            botones[0][2].setBackground(colorGanador);
            botones[1][1].setBackground(colorGanador);
            botones[2][0].setBackground(colorGanador);
            return;
        }
    }

    private boolean verificarGanador() {
        // (mismo código de verificación de ganador)
        for (int i = 0; i < 3; i++) {
            if (!botones[i][0].getText().isEmpty()
                    && botones[i][0].getText().equals(botones[i][1].getText())
                    && botones[i][1].getText().equals(botones[i][2].getText())) {
                return true;
            }
        }
        for (int i = 0; i < 3; i++) {
            if (!botones[0][i].getText().isEmpty()
                    && botones[0][i].getText().equals(botones[1][i].getText())
                    && botones[1][i].getText().equals(botones[2][i].getText())) {
                return true;
            }
        }
        if (!botones[0][0].getText().isEmpty()
                && botones[0][0].getText().equals(botones[1][1].getText())
                && botones[1][1].getText().equals(botones[2][2].getText())) {
            return true;
        }
        if (!botones[0][2].getText().isEmpty()
                && botones[0][2].getText().equals(botones[1][1].getText())
                && botones[1][1].getText().equals(botones[2][0].getText())) {
            return true;
        }
        return false;
    }

    private void desactivarBotones() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j].setEnabled(false);
            }
        }
    }

    private void reiniciarTablero() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botones[i][j].setText("");
                botones[i][j].setEnabled(true);
                botones[i][j].setBackground(Color.WHITE);
            }
        }
        turnoX = true;
        movimientos = 0;
        actualizarLabelTurno();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Juegogato());
    }
}