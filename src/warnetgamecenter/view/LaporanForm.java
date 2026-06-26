/*
 * LaporanForm - Professional Cyber Cafe Gaming Theme
 * Dark Navy Blue with Statistics Dashboard & Reporting
 */
package warnetgamecenter.view;

import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import warnetgamecenter.dao.MemberDAO;
import warnetgamecenter.dao.PaketDAO;
import warnetgamecenter.dao.SesiDAO;
import warnetgamecenter.model.Sesi;
import warnetgamecenter.model.User;

public class LaporanForm extends JFrame {
    
    // Professional Cyber Cafe Color Palette
    private static final Color BG_DARK = new Color(7, 27, 52);           // #071B34
    private static final Color PANEL_BG = new Color(22, 58, 99);         // #163A63
    private static final Color BORDER_BLUE = new Color(79, 137, 200);    // #4F89C8
    private static final Color HEADER_BLUE = new Color(126, 167, 206);   // #7EA7CE
    private static final Color TEXT_WHITE = new Color(255, 255, 255);
    private static final Color BTN_GREEN = new Color(46, 204, 113);
    private static final Color BTN_BLUE = new Color(52, 152, 219);
    private static final Color BTN_ORANGE = new Color(230, 126, 34);
    private static final Color BTN_PURPLE = new Color(155, 89, 182);
    
    private User currentUser;
    private SesiDAO sesiDAO;
    private MemberDAO memberDAO;
    private PaketDAO paketDAO;
    
    private DefaultTableModel tableModel;
    private JTable tableLaporan;
    private JLabel lblTotalPendapatan, lblJumlahSesi, lblSesiAktif, lblTotalMember, lblTotalPaket;
    
    private CyberButton btnBack, btnPrint, btnRefresh;
    
    public LaporanForm(User user) {
        this.currentUser = user;
        this.sesiDAO = new SesiDAO();
        this.memberDAO = new MemberDAO();
        this.paketDAO = new PaketDAO();
        initComponents();
        loadLaporanData();
        loadStatistik();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("LAPORAN - Warnet Game Center Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(BG_DARK);
        
        // ===== HEADER PANEL =====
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
        headerPanel.setBounds(0, 0, 1200, 90);
        headerPanel.setLayout(null);
        headerPanel.setOpaque(false);
        
        JLabel lblTitle = new JLabel("LAPORAN");
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 32));
        lblTitle.setForeground(new Color(7, 27, 52));
        lblTitle.setBounds(30, 25, 400, 40);
        headerPanel.add(lblTitle);
        
        btnBack = new CyberButton("← BACK");
        btnBack.setBounds(1030, 25, 140, 40);
        btnBack.setFont(new Font("Consolas", Font.BOLD, 14));
        btnBack.setButtonColor(new Color(7, 27, 52));
        btnBack.addActionListener(e -> kembaliAction());
        headerPanel.add(btnBack);
        
        mainPanel.add(headerPanel);
        
        // ===== STATISTICS CARDS (5 Cards) =====
        int xPos = 20;
        int cardWidth = 224;
        int cardHeight = 100;
        int gap = 12;
        int yPos = 110;
        
        // Card 1: Total Pendapatan
        CyberPanel card1 = createStatCard("💰", "TOTAL PENDAPATAN", "Rp 0", BTN_GREEN, xPos, yPos, cardWidth, cardHeight);
        lblTotalPendapatan = (JLabel) card1.getComponent(2);
        mainPanel.add(card1);
        xPos += cardWidth + gap;
        
        // Card 2: Jumlah Sesi
        CyberPanel card2 = createStatCard("🎮", "TOTAL SESI", "0", BTN_BLUE, xPos, yPos, cardWidth, cardHeight);
        lblJumlahSesi = (JLabel) card2.getComponent(2);
        mainPanel.add(card2);
        xPos += cardWidth + gap;
        
        // Card 3: Sesi Aktif
        CyberPanel card3 = createStatCard("✅", "SESI AKTIF", "0", BTN_ORANGE, xPos, yPos, cardWidth, cardHeight);
        lblSesiAktif = (JLabel) card3.getComponent(2);
        mainPanel.add(card3);
        xPos += cardWidth + gap;
        
        // Card 4: Total Member
        CyberPanel card4 = createStatCard("👥", "TOTAL MEMBER", "0", BTN_PURPLE, xPos, yPos, cardWidth, cardHeight);
        lblTotalMember = (JLabel) card4.getComponent(2);
        mainPanel.add(card4);
        xPos += cardWidth + gap;
        
        // Card 5: Total Paket
        CyberPanel card5 = createStatCard("📦", "TOTAL PAKET", "0", BORDER_BLUE, xPos, yPos, cardWidth, cardHeight);
        lblTotalPaket = (JLabel) card5.getComponent(2);
        mainPanel.add(card5);
        
        // ===== TABLE PANEL =====
        CyberPanel tablePanel = new CyberPanel();
        tablePanel.setBounds(20, 230, 1160, 440);
        tablePanel.setLayout(null);
        
        JLabel lblTableTitle = new JLabel("[ RIWAYAT TRANSAKSI ]", SwingConstants.CENTER);
        lblTableTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblTableTitle.setForeground(HEADER_BLUE);
        lblTableTitle.setBounds(0, 15, 1160, 25);
        tablePanel.add(lblTableTitle);
        
        // Toolbar
        btnPrint = new CyberButton("🖨 PRINT");
        btnPrint.setBounds(20, 50, 120, 32);
        btnPrint.setFont(new Font("Consolas", Font.BOLD, 11));
        btnPrint.setButtonColor(BTN_BLUE);
        btnPrint.addActionListener(e -> printAction());
        tablePanel.add(btnPrint);
        
        btnRefresh = new CyberButton("↻ REFRESH");
        btnRefresh.setBounds(150, 50, 120, 32);
        btnRefresh.setFont(new Font("Consolas", Font.BOLD, 11));
        btnRefresh.setButtonColor(BORDER_BLUE);
        btnRefresh.addActionListener(e -> { loadLaporanData(); loadStatistik(); });
        tablePanel.add(btnRefresh);
        
        // Table
        String[] columnNames = {"No. Sesi", "Member", "Paket", "Durasi", "Biaya (Rp)", "Tanggal", "PC", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableLaporan = new JTable(tableModel);
        tableLaporan.setFont(new Font("Consolas", Font.PLAIN, 10));
        tableLaporan.setRowHeight(28);
        tableLaporan.setForeground(TEXT_WHITE);
        tableLaporan.setBackground(BG_DARK);
        tableLaporan.setSelectionBackground(BORDER_BLUE);
        tableLaporan.setSelectionForeground(TEXT_WHITE);
        tableLaporan.setGridColor(new Color(79, 137, 200, 80));
        tableLaporan.setShowGrid(true);
        
        JTableHeader header = tableLaporan.getTableHeader();
        header.setFont(new Font("Consolas", Font.BOLD, 11));
        header.setBackground(new Color(100, 100, 100));
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 1));
        
        tableLaporan.getColumnModel().getColumn(0).setPreferredWidth(85);
        tableLaporan.getColumnModel().getColumn(1).setPreferredWidth(140);
        tableLaporan.getColumnModel().getColumn(2).setPreferredWidth(140);
        tableLaporan.getColumnModel().getColumn(3).setPreferredWidth(70);
        tableLaporan.getColumnModel().getColumn(4).setPreferredWidth(100);
        tableLaporan.getColumnModel().getColumn(5).setPreferredWidth(140);
        tableLaporan.getColumnModel().getColumn(6).setPreferredWidth(60);
        tableLaporan.getColumnModel().getColumn(7).setPreferredWidth(70);
        
        JScrollPane scrollTable = new JScrollPane(tableLaporan);
        scrollTable.setBounds(20, 95, 1120, 325);
        scrollTable.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        scrollTable.getViewport().setBackground(BG_DARK);
        tablePanel.add(scrollTable);
        
        mainPanel.add(tablePanel);
        add(mainPanel);
    }
    
    private CyberPanel createStatCard(String icon, String title, String value, Color color, int x, int y, int width, int height) {
        CyberPanel card = new CyberPanel();
        card.setBounds(x, y, width, height);
        card.setLayout(null);
        
        // Icon
        JLabel lblIcon = new JLabel(icon, SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        lblIcon.setBounds(10, 15, 50, 50);
        card.add(lblIcon);
        
        // Title
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 9));
        lblTitle.setForeground(HEADER_BLUE);
        lblTitle.setBounds(70, 20, 140, 16);
        card.add(lblTitle);
        
        // Value
        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Consolas", Font.BOLD, 16));
        lblValue.setForeground(color);
        lblValue.setBounds(70, 42, 140, 30);
        card.add(lblValue);
        
        return card;
    }
    
    private void loadLaporanData() {
        tableModel.setRowCount(0);
        var listSesi = sesiDAO.getAllSesi();
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        
        for (Sesi sesi : listSesi) {
            Object[] row = {
                sesi.getNoSesi(),
                sesi.getNamaMember(),
                sesi.getNamaPaket(),
                sesi.getDurasi() + " min",
                currencyFormat.format(sesi.getBiaya()),
                sdf.format(sesi.getTanggalSesi()),
                sesi.getNoKomputer(),
                sesi.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void loadStatistik() {
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        
        // Total Pendapatan
        double totalPendapatan = sesiDAO.getTotalPendapatan();
        lblTotalPendapatan.setText("Rp " + currencyFormat.format(totalPendapatan));
        
        // Jumlah Total Sesi
        int jumlahSesi = sesiDAO.getAllSesi().size();
        lblJumlahSesi.setText(String.valueOf(jumlahSesi));
        
        // Sesi Aktif
        int sesiAktif = sesiDAO.getJumlahSesiAktif();
        lblSesiAktif.setText(String.valueOf(sesiAktif));
        
        // Total Member
        int totalMember = memberDAO.getAllMember().size();
        lblTotalMember.setText(String.valueOf(totalMember));
        
        // Total Paket
        int totalPaket = paketDAO.getAllPaket().size();
        lblTotalPaket.setText(String.valueOf(totalPaket));
    }
    
    private void printAction() {
        try {
            boolean complete = tableLaporan.print(
                JTable.PrintMode.FIT_WIDTH,
                null,
                null
            );
            
            if (complete) {
                JOptionPane.showMessageDialog(this, 
                    "Laporan berhasil dicetak!", 
                    "Print Success", 
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Proses print dibatalkan!", 
                    "Print Cancelled", 
                    JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Gagal mencetak laporan!\n" + e.getMessage(), 
                "Print Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void kembaliAction() {
        int confirm = JOptionPane.showConfirmDialog(this, "Kembali ke Menu Utama?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new MenuUtama(currentUser).setVisible(true);
        }
    }
    
    // ==================== CUSTOM COMPONENTS ====================
    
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
