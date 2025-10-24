/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.labscan.newpackage.ui;

/**
 *
 * @author Veselov
 */
// 

import javax.swing.*;
import java.awt.*;

public class StatusBar extends JPanel {
    private JLabel statusLabel;
    private JProgressBar progressBar;

    public StatusBar() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        statusLabel = new JLabel(" Готов к работе...");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true); // чтобы показывался процент
        progressBar.setValue(0);

        add(statusLabel, BorderLayout.WEST);
        add(progressBar, BorderLayout.EAST);
    }

    // Обновление текста
    public void updateStatus(String message) {
        SwingUtilities.invokeLater(() -> {
            statusLabel.setText(" " + message);
        });
    }

    // Установка значения прогресс-бара (от 0 до 100)
    public void setProgress(int value) {
        SwingUtilities.invokeLater(() -> {
            progressBar.setValue(value);
        });
    }

    // Установка максимального значения (если нужно динамически менять диапазон)
    public void setMaximum(int max) {
        SwingUtilities.invokeLater(() -> {
            progressBar.setMaximum(max);
        });
    }

    // Сброс прогресса
    public void resetProgress() {
        SwingUtilities.invokeLater(() -> {
            progressBar.setValue(0);
            progressBar.setMaximum(100);
        });
    }
}

