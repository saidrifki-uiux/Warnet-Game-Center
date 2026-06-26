/*
 * MenuUtama - Professional Cyber Cafe Gaming Theme
 * EXACT MATCH with LoginForm & MemberForm Design
 */
package warnetgamecenter.view;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import warnetgamecenter.model.User;

public class MenuUtama extends JFrame {
    
    // EXACT SAME Color Palette
    private static final Color BG_DARK = new Color(7, 27, 52);           // #071B34
    private static final Color PANEL_BG = new Color(22, 58, 99);         // #163A63
    private static final Color BORDER_BLUE = new Color(79, 137, 200);    // #4F89C8
    private static final Color HEADER_BLUE = new Color(126, 167, 206);   // #7EA7CE
    private static final Color TEXT_WHITE = new Color(255, 255, 255);
    
    // Menu Colors
    private static final Color MENU_GREEN = new Color(39, 174, 96);
    private static final Color MENU_PURPLE = new Color(142, 68, 173);
    private static final Color MENU_ORANGE = new Color(230, 126, 34);
    private static final Color MENU_BLUE = new Color(52, 152, 219);
    private static final Color MENU_RED = new Color(231, 76, 60);
    
    private User currentUser;
    
    public MenuUtama(User user) {
        this.currentUser = user;
        initComponents();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("Menu Utama - Warnet Game Center");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Main Panel - Dark Navy Background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(BG_DARK);
        
        // ===== HEADER PANEL (SAME AS MEMBERFORM) =====
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, HEADER_BLUE, 0, getHeight(), BORDER_BLUE);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setBounds(0, 0, 1100, 100);
        headerPanel.setLayout(null);
        headerPanel.setOpaque(false);
        
        JLabel lblTitle = new JLabel("MENU UTAMA");
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 32));
        lblTitle.setForeground(new Color(7, 27, 52)); // Dark Navy
        lblTitle.setBounds(30, 30, 400, 40);
        headerPanel.add(lblTitle);
        
        // User Info
        JLabel lblUserInfo = new JLabel("Welcome, " + currentUser.getNamaLengkap() + " | " + currentUser.getLevel().toUpperCase());
        lblUserInfo.setFont(new Font("Consolas", Font.PLAIN, 13));
        lblUserInfo.setForeground(new Color(7, 27, 52));
        lblUserInfo.setBounds(30, 65, 600, 20);
        headerPanel.add(lblUserInfo);
        
        mainPanel.add(headerPanel);
        
        // ===== MENU CARDS CONTAINER =====
        JPanel cardsPanel = new JPanel();
        cardsPanel.setOpaque(false);
        cardsPanel.setLayout(null);
        cardsPanel.setBounds(50, 130, 1000, 530);
        
        // Title
        JLabel lblMenuTitle = new JLabel("[ SELECT MENU ]", SwingConstants.CENTER);
        lblMenuTitle.setFont(new Font("Consolas", Font.BOLD, 18));
        lblMenuTitle.setForeground(HEADER_BLUE);
        lblMenuTitle.setBounds(0, 0, 1000, 30);
        cardsPanel.add(lblMenuTitle);
        
        // Row 1 - 3 Cards with emoji icons (smaller size)
        createMenuCard(cardsPanel, "\uD83D\uDC65", "DATA MEMBER", "Kelola data member warnet", 
                      MENU_GREEN, 60, 50, e -> openMemberForm());
        
        createMenuCard(cardsPanel, "\uD83D\uDCE6", "DATA PAKET", "Kelola paket layanan warnet", 
                      MENU_PURPLE, 360, 50, e -> openPaketForm());
        
        createMenuCard(cardsPanel, "\uD83C\uDFAE", "DATA SESI", "Kelola sesi bermain member", 
                      MENU_ORANGE, 660, 50, e -> openSesiForm());
        
        // Row 2 - 2 Cards (centered)
        createMenuCard(cardsPanel, "\uD83D\uDCCA", "LAPORAN", "Lihat laporan transaksi", 
                      MENU_BLUE, 210, 290, e -> openLaporanForm());
        
        createMenuCard(cardsPanel, "\uD83D\uDEAA", "LOGOUT", "Keluar dari aplikasi", 
                      MENU_RED, 510, 290, e -> logoutAction());
        
        mainPanel.add(cardsPanel);
        add(mainPanel);
    }
    
    private void createMenuCard(JPanel parent, String icon, String title, String description,
                               Color color, int x, int y, ActionListener action) {
        
        CyberPanel card = new CyberPanel();
        card.setBounds(x, y, 270, 210);
        card.setLayout(null);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Icon - Emoji with smaller size and better font
        JLabel lblIcon = new JLabel(icon, SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40)); // Smaller: 40 instead of 56
        lblIcon.setBounds(0, 40, 270, 55);
        card.add(lblIcon);
        
        // Title
        JLabel lblTitle = new JLabel(title, SwingConstants.CENTER);
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblTitle.setForeground(color);
        lblTitle.setBounds(0, 105, 270, 25);
        card.add(lblTitle);
        
        // Description
        JLabel lblDesc = new JLabel("<html><center>" + description + "</center></html>", 
                                    SwingConstants.CENTER);
        lblDesc.setFont(new Font("Consolas", Font.PLAIN, 11));
        lblDesc.setForeground(new Color(149, 165, 166));
        lblDesc.setBounds(10, 135, 250, 45);
        card.add(lblDesc);
        
        // Hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setHovered(true);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                card.setHovered(false);
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                action.actionPerformed(new ActionEvent(card, ActionEvent.ACTION_PERFORMED, null));
            }
        });
        
        parent.add(card);
    }
    
    private void openMemberForm() {
        this.dispose();
        new MemberForm(currentUser).setVisible(true);
    }
    
    private void openPaketForm() {
        this.dispose();
        new PaketForm(currentUser).setVisible(true);
    }
    
    private void openSesiForm() {
        this.dispose();
        new SesiForm(currentUser).setVisible(true);
    }
    
    private void openLaporanForm() {
        this.dispose();
        new LaporanForm(currentUser).setVisible(true);
    }
    
    private void logoutAction() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin logout?",
            "Konfirmasi Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginForm().setVisible(true);
        }
    }
    
    // ==================== CUSTOM COMPONENTS ====================
    
    class CyberPanel extends JPanel {
        private boolean isHovered = false;
        
        public CyberPanel() {
            setOpaque(false);
        }
        
        public void setHovered(boolean hovered) {
            this.isHovered = hovered;
            repaint();
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Background
            if (isHovered) {
                g2.setColor(new Color(PANEL_BG.getRed(), PANEL_BG.getGreen(), PANEL_BG.getBlue(), 200));
            } else {
                g2.setColor(PANEL_BG);
            }
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            
            // Border
            if (isHovered) {
                g2.setColor(HEADER_BLUE);
                g2.setStroke(new BasicStroke(3));
            } else {
                g2.setColor(BORDER_BLUE);
                g2.setStroke(new BasicStroke(2));
            }
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            
            g2.dispose();
            super.paintComponent(g);
        }
    }
}
