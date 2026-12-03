
package br.com.consultorio.sistemaconsultoriomedico.util;

import java.awt.*;
import javax.swing.*;

public class BotaoArredondado extends JButton {

    public BotaoArredondado(String texto) {

        super(texto);

        setFont(new Font("Arial", Font.BOLD, 14));
        setForeground(Color.WHITE);
        setBackground(new Color(0, 145, 190));

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(getModel().isRollover()
                ? new Color(0, 115, 160)
                : getBackground());

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

        g2.dispose();

        super.paintComponent(g);
    }
}
