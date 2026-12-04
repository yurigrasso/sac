import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class MainMenuScreen extends JPanel implements Screen {
    public MainMenuScreen() {
        this.setLayout(new BorderLayout());
        this.setBackground(Global.BACKGROUND_COLOR);

        JPanel header = createHeader();
        JPanel buttons = createButtons();
        JPanel footer = createFooter();

        this.add(header, BorderLayout.NORTH);
        this.add(buttons, BorderLayout.CENTER);
        this.add(footer, BorderLayout.SOUTH);
    }

    private JPanel createHeader() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Global.BACKGROUND_COLOR);

        JLabel title = new JLabel("Welcome to SAC!");
        title.setFont(Global.DEFAULT_FONT.deriveFont(64f));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setForeground(Global.DEFAULT_TEXT_COLOR);

        int randomQuoteNumber = Global.rnd.nextInt(quotes.length);
        JLabel quote = new JLabel("\"" + quotes[randomQuoteNumber] + "\"");
        quote.setFont(Global.DEFAULT_FONT.deriveFont(18f));
        quote.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (randomQuoteNumber == quotes.length) {
            quote.setForeground(new Color(180, 180, 0)); // TODO: make this a global color
        } else {
            quote.setForeground(Global.SECONDARY_TEXT_COLOR);
        }

        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(quote);
        panel.add(Box.createVerticalStrut(60));

        return panel;
    }

    private JPanel createButtons() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Global.BACKGROUND_COLOR);

        // buttons
        JButton createProfile = createMenuButtonWithIcon("Create Profile", Global.IMGICON_CREATE_PROFILE);
        JButton loadProfile = createMenuButtonWithIcon("Load Profile", Global.IMGICON_LOAD_PROFILE);
        JButton importProfile = createMenuButtonWithIcon("Import Profile", Global.IMGICON_IMPORT_PROFILE);
        JButton tutorial = createMenuButtonWithIcon("How does SAC work?", Global.IMGICON_TUTORIAL);
        JButton globalSettings = createMenuButtonWithIcon("Global Settings", Global.IMGICON_GLOBAL_SETTINGS);
        JButton quit = createMenuButtonWithIcon("Quit", Global.IMGICON_QUIT);
        
        panel.add(createProfile);
        panel.add(Box.createVerticalStrut(8));

        panel.add(loadProfile);
        panel.add(Box.createVerticalStrut(8));

        panel.add(importProfile);
        panel.add(Box.createVerticalStrut(8));

        panel.add(tutorial);
        panel.add(Box.createVerticalStrut(8));

        panel.add(globalSettings);
        panel.add(Box.createVerticalStrut(8));

        panel.add(quit);
        
        return panel;
    }
    private JPanel createFooter() { return new JPanel(); }

    private JButton createMenuButtonWithIcon(String text, ImageIcon icon) {
        Color normalColor = new Color(28, 28, 28); // TODO: make this a global color
        Color hoverColor = new Color(35, 35, 35); // TODO: make this a global color
        Color pressedColor = new Color(20, 20, 20); // TODO: make this a global color
        
        JButton button = new JButton(text, icon) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);

        button.setFont(Global.DEFAULT_FONT.deriveFont(24f));
        button.setForeground(Global.DEFAULT_TEXT_COLOR);
        button.setBackground(normalColor);

        button.setPreferredSize(new Dimension(325, 52));
        button.setMaximumSize(new Dimension(325, 52));

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setIconTextGap(15);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normalColor);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                button.setBackground(pressedColor);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (button.contains(e.getPoint())) {
                    button.setBackground(hoverColor);
                } else {
                    button.setBackground(normalColor);
                }
            }
        });

        switch (text) {
            case "Quit" -> {
                button.addActionListener(e -> { System.exit(0); });
            }
        }

        return button;
    }

    // TODO
    // These quotes are currently fully random, but in a later release:
    // - The first quote will always appear if no profiles exist.
    // - If SAC is running in portable mode, the previous rule won't apply.
    private final static String[] quotes = {
        "A simple program to manage your school grades & subjects.",
        "About 350 lines of code... for now.",
        "Made using Java (and Swing, unfortunately...)",
        "SAC is an abbreviation of SchoolAverageCalculator.",
        "Literally have no idea what to put here...",
        "There's a LOT quotes by the way! Good luck finding them all.",
        "This is a random quote! Hi :D",
        "This is a SUPER happy quote! Yayyy :DDDDDDDDDD",
        "This is a SUPER sad quote! Aww :(((((",
        "This is a SUPER angry quote! Grrrr >:(((",
        "This is a SUPER disgusted quote! Ewww >xP",
        "Life is great... why are you spending it on SAC?",
        "If a quote starts with '(x)', where x is a number, it's a story! Follow the numbers.",
        //
        "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
        "Also try osu!... or... literally any other game.",
        "Why do you like managing your grades so much!? Are you obsessed???",
        "Special thanks to wavy0101, Nnaicol and Elbuitre0106!",
        "Try running the program with a '--verbose' flag, and LOOK AT THE LOOOGSSSSSS!",
        "Try running the program with a '--portable' flag, ESPECIALLY on school computers!",
        "No, this is not copying Minecraft.",
        "Quotes change when you change screens, give it a try!",
        "Made by Yuri (a.k.a.: _cloverian)!"
    };

    @Override
    public JPanel getPanel() {
        return this;
    }

    @Override
    public void onEnter() {}

    @Override
    public void onExit() {}

    @Override
    public String getName() {
        return "MainMenuScreen";
    }
}
