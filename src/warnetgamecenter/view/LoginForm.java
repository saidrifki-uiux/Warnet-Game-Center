/*
 * LoginForm - Professional Cyber Cafe Gaming Theme
 * EXACT MATCH with MemberForm Design Language
 */
package warnetgamecenter.view;

import warnetgamecenter.dao.UserDAO;
import warnetgamecenter.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoginForm extends JFrame {
    
    // EXACT SAME Color Palette as MemberForm
    private static final Color BG_DARK = new Color(7, 27, 52);           // #071B34
    private static final Color PANEL_BG = new Color(22, 58, 99);         // #163A63
    private static final Color BORDER_BLUE = new Color(79, 137, 200);    // #4F89C8
    private static final Color HEADER_BLUE = new Color(126, 167, 206);   // #7EA7CE
    private static final Color TEXT_WHITE = new Color(255, 255, 255);
    private static final Color BTN_BLUE = new Color(61, 165, 244);       // #3DA5F4
    private static final Color BTN_GRAY = new Color(149, 165, 166);
    
    private CyberTextField txtUsername;
    private CyberPasswordField txtPassword;
    private CyberButton btnLogin;
    private CyberButton btnReset;
    private JLabel lblDateTime;
    private UserDAO userDAO;
    
    public LoginForm() {
        userDAO = new UserDAO();
        initComponents();
        startClock();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Login - Warnet Game Center");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Main Panel - Dark Navy Background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(BG_DARK);
        
        // ===== LOGIN PANEL (PERFECTLY CENTERED) =====
        CyberPanel loginPanel = new CyberPanel();
        loginPanel.setBounds(100, 90, 400, 420);
        loginPanel.setLayout(null);
        
        // Game Controller Icon
        JLabel lblIcon = new JLabel("🎮", SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        lblIcon.setBounds(0, 30, 400, 70);
        loginPanel.add(lblIcon);
        
        // System Name
        JLabel lblSystemName = new JLabel("WARNET GAME CENTER", SwingConstants.CENTER);
        lblSystemName.setFont(new Font("Consolas", Font.BOLD, 18));
        lblSystemName.setForeground(TEXT_WHITE);
        lblSystemName.setBounds(0, 110, 400, 25);
        loginPanel.add(lblSystemName);
        
        JLabel lblSystemSub = new JLabel("Management System", SwingConstants.CENTER);
        lblSystemSub.setFont(new Font("Consolas", Font.PLAIN, 12));
        lblSystemSub.setForeground(new Color(149, 165, 166));
        lblSystemSub.setBounds(0, 135, 400, 20);
        loginPanel.add(lblSystemSub);
        
        // Username Label
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Consolas", Font.BOLD, 11));
        lblUsername.setForeground(HEADER_BLUE);
        lblUsername.setBounds(50, 175, 300, 16);
        loginPanel.add(lblUsername);
        
        // Username Field
        txtUsername = new CyberTextField();
        txtUsername.setBounds(50, 195, 300, 38);
        loginPanel.add(txtUsername);
        
        // Password Label
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Consolas", Font.BOLD, 11));
        lblPassword.setForeground(HEADER_BLUE);
        lblPassword.setBounds(50, 245, 300, 16);
        loginPanel.add(lblPassword);
        
        // Password Field
        txtPassword = new CyberPasswordField();
        txtPassword.setBounds(50, 265, 300, 38);
        txtPassword.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    loginAction();
                }
            }
        });
        loginPanel.add(txtPassword);
        
        // Login Button - Green
        btnLogin = new CyberButton("LOGIN");
        btnLogin.setBounds(50, 325, 300, 42);
        btnLogin.setFont(new Font("Consolas", Font.BOLD, 14));
        btnLogin.setButtonColor(new Color(39, 174, 96)); // Dark green
        btnLogin.addActionListener(e -> loginAction());
        loginPanel.add(btnLogin);
        
        // Reset Button - Orange (dengan jarak yang cukup dari LOGIN)
        btnReset = new CyberButton("↺ RESET");
        btnReset.setBounds(50, 377, 300, 42);
        btnReset.setFont(new Font("Consolas", Font.BOLD, 14)); // SAME SIZE as LOGIN
        btnReset.setButtonColor(new Color(230, 126, 34)); // Orange
        btnReset.addActionListener(e -> resetAction());
        loginPanel.add(btnReset);
        
        mainPanel.add(loginPanel);
        
        // ===== DATETIME FOOTER =====
        lblDateTime = new JLabel("", SwingConstants.CENTER);
        lblDateTime.setFont(new Font("Consolas", Font.PLAIN, 11));
        lblDateTime.setForeground(HEADER_BLUE);
        lblDateTime.setBounds(0, 540, 600, 20);
        mainPanel.add(lblDateTime);
        
        add(mainPanel);
    }
    
    private void startClock() {
        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat sdf = new SimpleDateFormat("EEEE, dd MMMM yyyy | HH:mm:ss");
            lblDateTime.setText(sdf.format(new Date()));
        });
        timer.start();
    }
    
    private void loginAction() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan Password tidak boleh kosong!",
                "Warning",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        User user = userDAO.login(username, password);
        
        if (user != null) {
            this.dispose();
            new MenuUtama(user).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                "Username atau Password salah!",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
        }
    }
    
    private void resetAction() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtUsername.requestFocus();
    }
    
    // ==================== CUSTOM COMPONENTS (EXACT MATCH WITH MEMBERFORM) ====================
    
    class CyberPanel extends JPanel {
        public CyberPanel() { setOpaque(false); }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(PANEL_BG);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            g2.setColor(BORDER_BLUE);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.dispose();
            super.paintComponent(g);
        }
    }
    
    class CyberTextField extends JTextField {
        public CyberTextField() {
            super();
            setOpaque(false);
            setFont(new Font("Consolas", Font.PLAIN, 12));
            setForeground(TEXT_WHITE);
            setCaretColor(HEADER_BLUE);
            setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(BG_DARK);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(hasFocus() ? HEADER_BLUE : BORDER_BLUE);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
        @Override
        protected void paintBorder(Graphics g) {}
    }
    
    class CyberPasswordField extends JPasswordField {
        public CyberPasswordField() {
            super();
            setOpaque(false);
            setFont(new Font("Consolas", Font.PLAIN, 12));
            setForeground(TEXT_WHITE);
            setCaretColor(HEADER_BLUE);
            setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(BG_DARK);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(hasFocus() ? HEADER_BLUE : BORDER_BLUE);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
        @Override
        protected void paintBorder(Graphics g) {}
    }
    
    class CyberButton extends JButton {
        private boolean isHovered = false;
        private Color buttonColor = BTN_BLUE;
        
        public CyberButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(TEXT_WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (isEnabled()) { isHovered = true; repaint(); }
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false; repaint();
                }
            });
        }
        
        public void setButtonColor(Color color) {
            this.buttonColor = color;
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            if (!isEnabled()) {
                g2.setColor(new Color(60, 60, 60));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            } else {
                if (isHovered) {
                    g2.setColor(new Color(buttonColor.getRed(), buttonColor.getGreen(), buttonColor.getBlue(), 100));
                    g2.fillRoundRect(-3, -3, getWidth() + 6, getHeight() + 6, 18, 18);
                }
                g2.setColor(buttonColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.setColor(buttonColor.brighter());
                g2.setStroke(new BasicStroke(isHovered ? 2 : 1));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
