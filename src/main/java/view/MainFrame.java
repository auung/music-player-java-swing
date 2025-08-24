package main.java.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private static volatile MainFrame instance;
    private final JPanel pnlMain;

    private MainFrame() {
        setTitle("Groovy");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(Frame.MAXIMIZED_BOTH);

        pnlMain = new JPanel(new CardLayout());
        pnlMain.setBackground(null);
        pnlMain.setBorder(null);

        add(pnlMain, BorderLayout.CENTER);
    }

    public void addAuthComponent(JComponent component, String pageName) {
        pnlMain.add(component, pageName);
    }

    public void addMainComponents(JPanel mainPanel, JPanel sidePanel, String pageName) {
        JPanel pnl = new JPanel(new BorderLayout());

        pnl.add(mainPanel, BorderLayout.CENTER);
        pnl.add(sidePanel, BorderLayout.WEST);

        pnlMain.add(pnl, pageName);
    }

    public void show(String pageName) {
        CardLayout cardLayout = (CardLayout) pnlMain.getLayout();
        cardLayout.show(pnlMain, pageName);
    }

    public static MainFrame getInstance() {
        MainFrame result = instance;
        if (result != null) {
            return result;
        }

        synchronized(MainFrame.class) {
            if (instance == null) {
                instance = new MainFrame();
            }
            return instance;
        }
    }
}
