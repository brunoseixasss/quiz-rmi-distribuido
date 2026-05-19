package quiz.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.function.BiConsumer;

public class LoginScreen extends JPanel {

    private JTextField nameField;
    private JTextField hostField;
    private StyledButton[] avatarButtons;
    private String selectedAvatar = UITheme.AVATARS[0];
    private StyledButton connectBtn;

    private BiConsumer<String, String> onConnect;

    public LoginScreen(BiConsumer<String, String> onConnect) {
        this.onConnect = onConnect;
        setBackground(UITheme.BG_DARK);
        setLayout(new GridBagLayout());
        buildUI();
    }

    private void buildUI() {
        RoundedPanel card = new RoundedPanel(UITheme.BG_CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(40, 50, 40, 50));
        card.setPreferredSize(new Dimension(480, 520));

        JLabel icon = new JLabel("🌐", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("QUIZ MULTIPLAYER", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.ACCENT_BRIGHT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Sistemas Distribuídos — RMI", SwingConstants.CENTER);
        sub.setFont(UITheme.FONT_SMALL);
        sub.setForeground(UITheme.TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLbl = makeLabel("SEU NOME");
        nameField = makeField("Digite seu nome...", "Digite seu nome...");

        JLabel hostLbl = makeLabel("ENDEREÇO DO SERVIDOR");
        hostField = makeField("localhost", "localhost");

        JLabel avatarLbl = makeLabel("ESCOLHA SEU AVATAR");
        JPanel avatarRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        avatarRow.setOpaque(false);
        avatarButtons = new StyledButton[UITheme.AVATARS.length];

        for (int i = 0; i < UITheme.AVATARS.length; i++) {
            final String av  = UITheme.AVATARS[i];
            final int    idx = i;
            StyledButton btn = new StyledButton(av, UITheme.BG_FIELD, UITheme.ACCENT);
            btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
            btn.setPreferredSize(new Dimension(48, 48));
            btn.addActionListener(e -> selectAvatar(idx, av));
            avatarButtons[i] = btn;
            avatarRow.add(btn);
        }
        selectAvatar(0, UITheme.AVATARS[0]);

        connectBtn = new StyledButton("⚡  CONECTAR AO SERVIDOR");
        connectBtn.setFont(UITheme.FONT_HEADING);
        connectBtn.setPreferredSize(new Dimension(360, 50));
        connectBtn.setMaximumSize(new Dimension(360, 50));
        connectBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        connectBtn.addActionListener(e -> handleConnect());

        nameField.addActionListener(e -> handleConnect());
        hostField.addActionListener(e -> handleConnect());

        card.add(icon);
        card.add(Box.createVerticalStrut(6));
        card.add(title);
        card.add(sub);
        card.add(Box.createVerticalStrut(28));
        card.add(nameLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(nameField);
        card.add(Box.createVerticalStrut(16));
        card.add(hostLbl);
        card.add(Box.createVerticalStrut(6));
        card.add(hostField);
        card.add(Box.createVerticalStrut(16));
        card.add(avatarLbl);
        card.add(Box.createVerticalStrut(10));
        card.add(avatarRow);
        card.add(Box.createVerticalStrut(28));
        card.add(connectBtn);

        add(card);
    }

    private void selectAvatar(int idx, String av) {
        selectedAvatar = av;
        for (int i = 0; i < avatarButtons.length; i++) {
            avatarButtons[i].setSelected(i == idx);
        }
    }

    private void handleConnect() {
        String name = nameField.getText().trim();
        String host = hostField.getText().trim();

        if (name.isEmpty() || name.equals("Digite seu nome...")) {
            shake(nameField);
            return;
        }
        if (host.isEmpty()) host = "localhost";

        connectBtn.setEnabled(false);
        connectBtn.setText("Conectando...");
        onConnect.accept(name + " " + selectedAvatar, host);
    }

    public void resetConnectButton() {
        SwingUtilities.invokeLater(() -> {
            connectBtn.setEnabled(true);
            connectBtn.setText("⚡  CONECTAR AO SERVIDOR");
        });
    }

    private void shake(JComponent comp) {
        Point orig = comp.getLocation();
        Timer t = new Timer(30, null);
        final int[] count = {0};
        final int[] dirs  = {-8, 8, -6, 6, -4, 4, -2, 2, 0};
        t.addActionListener(e -> {
            if (count[0] < dirs.length) {
                comp.setLocation(orig.x + dirs[count[0]++], orig.y);
            } else {
                comp.setLocation(orig);
                t.stop();
            }
        });
        t.start();
    }

    private JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UITheme.FONT_SMALL);
        lbl.setForeground(UITheme.TEXT_MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JTextField makeField(String placeholder, String defaultText) {
        JTextField f = new JTextField();
        f.setBackground(UITheme.BG_FIELD);
        f.setForeground(UITheme.TEXT_MUTED);
        f.setCaretColor(UITheme.ACCENT_BRIGHT);
        f.setFont(UITheme.FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1, true),
            new EmptyBorder(10, 14, 10, 14)
        ));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        f.setAlignmentX(Component.LEFT_ALIGNMENT);
        f.setText(placeholder);

        f.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (f.getText().equals(placeholder)) {
                    f.setText("");
                    f.setForeground(UITheme.TEXT_PRIMARY);
                }
            }
            @Override public void focusLost(FocusEvent e) {
                if (f.getText().isEmpty()) {
                    f.setText(placeholder);
                    f.setForeground(UITheme.TEXT_MUTED);
                }
            }
        });
        return f;
    }
}