/*
 * PaketForm - Professional Cyber Cafe Gaming Theme
 * Dark Navy Blue with Statistics Dashboard
 */
package warnetgamecenter.view;

import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import warnetgamecenter.dao.PaketDAO;
import warnetgamecenter.model.Paket;
import warnetgamecenter.model.User;

public class PaketForm extends JFrame {
    
    // Professional Cyber Cafe Color Palette
    private static final Color BG_DARK = new Color(7, 27, 52);           // #071B34
    private static final Color PANEL_BG = new Color(22, 58, 99);         // #163A63
    private static final Color BORDER_BLUE = new Color(79, 137, 200);    // #4F89C8
    private static final Color HEADER_BLUE = new Color(126, 167, 206);   // #7EA7CE
    private static final Color TEXT_WHITE = new Color(255, 255, 255);
    private static final Color BTN_GREEN = new Color(46, 204, 113);
    private static final Color BTN_BLUE = new Color(52, 152, 219);
    private static final Color BTN_RED = new Color(231, 76, 60);
    private static final Color BTN_GRAY = new Color(149, 165, 166);
    
    private User currentUser;
    private PaketDAO paketDAO;
    private DefaultTableModel tableModel;
    
    private JTextField txtKodePaket, txtNamaPaket, txtDurasi, txtHarga, txtCari;
    private JTextArea txtDeskripsi;
    private JTable tablePaket;
    private JLabel lblTotalPaket, lblAvgHarga, lblTotalDurasi;
    
    private CyberButton btnAdd, btnUpdate, btnDelete, btnReset, btnSearch, btnRefresh, btnBack;
    
    private int selectedId = -1;
    
    public PaketForm(User user) {
        this.currentUser = user;
        this.paketDAO = new PaketDAO();
        initComponents();
        loadTableData();
        updateStatistics();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("DATA PAKET - Warnet Game Center Management");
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
        
        JLabel lblTitle = new JLabel("DATA PAKET");
        lblTitle.setFont(new Font("Consolas", Font.BOLD, 32));
        lblTitle.setForeground(new Color(7, 27, 52)); // Dark Navy - kontras dengan header
        lblTitle.setBounds(30, 25, 400, 40);
        headerPanel.add(lblTitle);
        
        btnBack = new CyberButton("← BACK");
        btnBack.setBounds(1030, 25, 140, 40);
        btnBack.setFont(new Font("Consolas", Font.BOLD, 14));
        btnBack.setButtonColor(new Color(7, 27, 52)); // Dark navy button
        btnBack.addActionListener(e -> kembaliAction());
        headerPanel.add(btnBack);
        
        mainPanel.add(headerPanel);
        
        // ===== LEFT PANEL - FORM (30%) =====
        CyberPanel formPanel = new CyberPanel();
        formPanel.setBounds(20, 110, 340, 560);
        formPanel.setLayout(null);
        
        JLabel lblFormTitle = new JLabel("[ FORM DATA PAKET ]", SwingConstants.CENTER);
        lblFormTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblFormTitle.setForeground(HEADER_BLUE);
        lblFormTitle.setBounds(0, 15, 340, 25);
        formPanel.add(lblFormTitle);
        
        int yPos = 50, gap = 58;
        
        // Kode Paket
        addLabel(formPanel, "Kode Paket", 20, yPos);
        txtKodePaket = new CyberTextField();
        txtKodePaket.setBounds(20, yPos + 20, 300, 32);
        txtKodePaket.setEditable(false);
        formPanel.add(txtKodePaket);
        yPos += gap;
        
        // Nama Paket
        addLabel(formPanel, "Nama Paket", 20, yPos);
        txtNamaPaket = new CyberTextField();
        txtNamaPaket.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtNamaPaket);
        yPos += gap;
        
        // Durasi
        addLabel(formPanel, "Durasi (Menit)", 20, yPos);
        txtDurasi = new CyberTextField();
        txtDurasi.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtDurasi);
        yPos += gap;
        
        // Harga
        addLabel(formPanel, "Harga (Rp)", 20, yPos);
        txtHarga = new CyberTextField();
        txtHarga.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtHarga);
        yPos += gap;
        
        // Deskripsi
        addLabel(formPanel, "Deskripsi", 20, yPos);
        txtDeskripsi = new JTextArea();
        txtDeskripsi.setFont(new Font("Consolas", Font.PLAIN, 11));
        txtDeskripsi.setForeground(TEXT_WHITE);
        txtDeskripsi.setBackground(BG_DARK);
        txtDeskripsi.setCaretColor(HEADER_BLUE);
        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        txtDeskripsi.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_BLUE, 2),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        scrollDeskripsi.setBounds(20, yPos + 20, 300, 50);
        scrollDeskripsi.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        scrollDeskripsi.getViewport().setBackground(BG_DARK);
        formPanel.add(scrollDeskripsi);
        yPos += 78;
        
        // Buttons Row 1
        btnAdd = new CyberButton("+ ADD");
        btnAdd.setBounds(20, yPos, 145, 36);
        btnAdd.setFont(new Font("Consolas", Font.BOLD, 12));
        btnAdd.setButtonColor(BTN_GREEN);
        btnAdd.addActionListener(e -> tambahAction());
        formPanel.add(btnAdd);
        
        btnUpdate = new CyberButton("✎ UPDATE");
        btnUpdate.setBounds(175, yPos, 145, 36);
        btnUpdate.setFont(new Font("Consolas", Font.BOLD, 12));
        btnUpdate.setButtonColor(BTN_BLUE);
        btnUpdate.setEnabled(false);
        btnUpdate.addActionListener(e -> updateAction());
        formPanel.add(btnUpdate);
        yPos += 44;
        
        // Buttons Row 2
        btnDelete = new CyberButton("✖ DELETE");
        btnDelete.setBounds(20, yPos, 145, 36);
        btnDelete.setFont(new Font("Consolas", Font.BOLD, 12));
        btnDelete.setButtonColor(BTN_RED);
        btnDelete.setEnabled(false);
        btnDelete.addActionListener(e -> hapusAction());
        formPanel.add(btnDelete);
        
        btnReset = new CyberButton("↺ RESET");
        btnReset.setBounds(175, yPos, 145, 36);
        btnReset.setFont(new Font("Consolas", Font.BOLD, 12));
        btnReset.setButtonColor(BTN_GRAY);
        btnReset.addActionListener(e -> batalAction());
        formPanel.add(btnReset);
        
        mainPanel.add(formPanel);
        
        // ===== RIGHT PANEL - TABLE & STATISTICS (70%) =====
        CyberPanel tablePanel = new CyberPanel();
        tablePanel.setBounds(380, 110, 800, 560);
        tablePanel.setLayout(null);
        
        JLabel lblTableTitle = new JLabel("[ PAKET LIST ]", SwingConstants.CENTER);
        lblTableTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblTableTitle.setForeground(HEADER_BLUE);
        lblTableTitle.setBounds(0, 15, 800, 25);
        tablePanel.add(lblTableTitle);
        
        // Search Toolbar
        JLabel lblSearch = new JLabel("SEARCH:");
        lblSearch.setFont(new Font("Consolas", Font.BOLD, 11));
        lblSearch.setForeground(TEXT_WHITE);
        lblSearch.setBounds(20, 50, 70, 32);
        tablePanel.add(lblSearch);
        
        txtCari = new CyberTextField();
        txtCari.setBounds(95, 50, 430, 32);
        tablePanel.add(txtCari);
        
        btnSearch = new CyberButton("⚲ SEARCH");
        btnSearch.setBounds(535, 50, 120, 32);
        btnSearch.setFont(new Font("Consolas", Font.BOLD, 11));
        btnSearch.setButtonColor(BTN_BLUE);
        btnSearch.addActionListener(e -> cariAction());
        tablePanel.add(btnSearch);
        
        btnRefresh = new CyberButton("↻ REFRESH");
        btnRefresh.setBounds(665, 50, 120, 32);
        btnRefresh.setFont(new Font("Consolas", Font.BOLD, 11));
        btnRefresh.setButtonColor(BORDER_BLUE);
        btnRefresh.addActionListener(e -> { loadTableData(); updateStatistics(); });
        tablePanel.add(btnRefresh);
        
        // Table
        String[] columnNames = {"ID", "Kode Paket", "Nama Paket", "Durasi (min)", "Harga (Rp)", "Deskripsi"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablePaket = new JTable(tableModel);
        tablePaket.setFont(new Font("Consolas", Font.PLAIN, 11));
        tablePaket.setRowHeight(28);
        tablePaket.setForeground(TEXT_WHITE);
        tablePaket.setBackground(BG_DARK);
        tablePaket.setSelectionBackground(BORDER_BLUE);
        tablePaket.setSelectionForeground(TEXT_WHITE);
        tablePaket.setGridColor(new Color(79, 137, 200, 80));
        tablePaket.setShowGrid(true);
        
        JTableHeader header = tablePaket.getTableHeader();
        header.setFont(new Font("Consolas", Font.BOLD, 11));
        header.setBackground(new Color(100, 100, 100));
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 1));
        
        tablePaket.getColumnModel().getColumn(0).setPreferredWidth(40);
        tablePaket.getColumnModel().getColumn(1).setPreferredWidth(90);
        tablePaket.getColumnModel().getColumn(2).setPreferredWidth(150);
        tablePaket.getColumnModel().getColumn(3).setPreferredWidth(90);
        tablePaket.getColumnModel().getColumn(4).setPreferredWidth(110);
        tablePaket.getColumnModel().getColumn(5).setPreferredWidth(180);
        
        tablePaket.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableClickAction();
            }
        });
        
        JScrollPane scrollTable = new JScrollPane(tablePaket);
        scrollTable.setBounds(20, 95, 760, 340);
        scrollTable.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        scrollTable.getViewport().setBackground(BG_DARK);
        tablePanel.add(scrollTable);
        
        // STATISTICS SECTION
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(null);
        statsPanel.setBounds(20, 450, 760, 80);
        statsPanel.setBackground(PANEL_BG);
        statsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_BLUE, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Total Paket
        JLabel lblTotalTitle = new JLabel("TOTAL PAKET", SwingConstants.CENTER);
        lblTotalTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblTotalTitle.setForeground(HEADER_BLUE);
        lblTotalTitle.setBounds(50, 10, 200, 20);
        statsPanel.add(lblTotalTitle);
        
        lblTotalPaket = new JLabel("0", SwingConstants.CENTER);
        lblTotalPaket.setFont(new Font("Consolas", Font.BOLD, 28));
        lblTotalPaket.setForeground(TEXT_WHITE);
        lblTotalPaket.setBounds(50, 30, 200, 35);
        statsPanel.add(lblTotalPaket);
        
        // Rata-rata Harga
        JLabel lblAvgTitle = new JLabel("RATA-RATA HARGA", SwingConstants.CENTER);
        lblAvgTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblAvgTitle.setForeground(BTN_GREEN);
        lblAvgTitle.setBounds(280, 10, 200, 20);
        statsPanel.add(lblAvgTitle);
        
        lblAvgHarga = new JLabel("Rp 0", SwingConstants.CENTER);
        lblAvgHarga.setFont(new Font("Consolas", Font.BOLD, 20));
        lblAvgHarga.setForeground(BTN_GREEN);
        lblAvgHarga.setBounds(280, 35, 200, 35);
        statsPanel.add(lblAvgHarga);
        
        // Total Durasi
        JLabel lblDurasiTitle = new JLabel("TOTAL DURASI", SwingConstants.CENTER);
        lblDurasiTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblDurasiTitle.setForeground(new Color(230, 126, 34)); // Orange
        lblDurasiTitle.setBounds(510, 10, 200, 20);
        statsPanel.add(lblDurasiTitle);
        
        lblTotalDurasi = new JLabel("0 min", SwingConstants.CENTER);
        lblTotalDurasi.setFont(new Font("Consolas", Font.BOLD, 20));
        lblTotalDurasi.setForeground(new Color(230, 126, 34));
        lblTotalDurasi.setBounds(510, 35, 200, 35);
        statsPanel.add(lblTotalDurasi);
        
        tablePanel.add(statsPanel);
        mainPanel.add(tablePanel);
        
        add(mainPanel);
        generateKodePaket();
    }
    
    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.BOLD, 11));
        label.setForeground(HEADER_BLUE);
        label.setBounds(x, y, 300, 16);
        panel.add(label);
    }
    
    private void generateKodePaket() {
        String kodePaket = paketDAO.generateKodePaket();
        txtKodePaket.setText(kodePaket);
    }
    
    private void loadTableData() {
        tableModel.setRowCount(0);
        var listPaket = paketDAO.getAllPaket();
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        
        for (Paket paket : listPaket) {
            Object[] row = {
                paket.getId(), 
                paket.getKodePaket(), 
                paket.getNamaPaket(),
                paket.getDurasi(),
                currencyFormat.format(paket.getHarga()),
                paket.getDeskripsi()
            };
            tableModel.addRow(row);
        }
    }
    
    private void updateStatistics() {
        var listPaket = paketDAO.getAllPaket();
        int total = listPaket.size();
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        
        // Calculate average price
        double avgHarga = 0;
        int totalDurasi = 0;
        if (total > 0) {
            double sumHarga = listPaket.stream().mapToDouble(Paket::getHarga).sum();
            avgHarga = sumHarga / total;
            totalDurasi = listPaket.stream().mapToInt(Paket::getDurasi).sum();
        }
        
        lblTotalPaket.setText(String.valueOf(total));
        lblAvgHarga.setText("Rp " + currencyFormat.format(avgHarga));
        lblTotalDurasi.setText(totalDurasi + " min");
    }
    
    private void tambahAction() {
        if (!validateInput()) return;
        try {
            Paket paket = new Paket();
            paket.setKodePaket(txtKodePaket.getText().trim());
            paket.setNamaPaket(txtNamaPaket.getText().trim());
            paket.setDurasi(Integer.parseInt(txtDurasi.getText().trim()));
            paket.setHarga(Double.parseDouble(txtHarga.getText().trim()));
            paket.setDeskripsi(txtDeskripsi.getText().trim());
            
            if (paketDAO.tambahPaket(paket)) {
                JOptionPane.showMessageDialog(this, "Data paket berhasil ditambahkan!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Durasi dan Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateAction() {
        if (!validateInput()) return;
        try {
            Paket paket = new Paket();
            paket.setId(selectedId);
            paket.setKodePaket(txtKodePaket.getText().trim());
            paket.setNamaPaket(txtNamaPaket.getText().trim());
            paket.setDurasi(Integer.parseInt(txtDurasi.getText().trim()));
            paket.setHarga(Double.parseDouble(txtHarga.getText().trim()));
            paket.setDeskripsi(txtDeskripsi.getText().trim());
            
            if (paketDAO.updatePaket(paket)) {
                JOptionPane.showMessageDialog(this, "Data paket berhasil diupdate!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Durasi dan Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void hapusAction() {
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data paket ini?", 
                                                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (paketDAO.hapusPaket(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data paket berhasil dihapus!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void batalAction() {
        txtKodePaket.setText("");
        txtNamaPaket.setText("");
        txtDurasi.setText("");
        txtHarga.setText("");
        txtDeskripsi.setText("");
        selectedId = -1;
        txtKodePaket.setEditable(false);
        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        generateKodePaket();
        tablePaket.clearSelection();
    }
    
    private void cariAction() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadTableData();
            updateStatistics();
            return;
        }
        tableModel.setRowCount(0);
        var listPaket = paketDAO.cariPaket(keyword);
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        
        for (Paket paket : listPaket) {
            Object[] row = {
                paket.getId(), 
                paket.getKodePaket(), 
                paket.getNamaPaket(),
                paket.getDurasi(),
                currencyFormat.format(paket.getHarga()),
                paket.getDeskripsi()
            };
            tableModel.addRow(row);
        }
        if (listPaket.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void tableClickAction() {
        int row = tablePaket.getSelectedRow();
        if (row != -1) {
            selectedId = (int) tableModel.getValueAt(row, 0);
            txtKodePaket.setText(tableModel.getValueAt(row, 1).toString());
            txtNamaPaket.setText(tableModel.getValueAt(row, 2).toString());
            txtDurasi.setText(tableModel.getValueAt(row, 3).toString());
            // Remove formatting dari harga
            String hargaStr = tableModel.getValueAt(row, 4).toString().replace(".", "").replace(",", ".");
            txtHarga.setText(hargaStr);
            txtDeskripsi.setText(tableModel.getValueAt(row, 5).toString());
            btnAdd.setEnabled(false);
            btnUpdate.setEnabled(true);
            btnDelete.setEnabled(true);
        }
    }
    
    private void kembaliAction() {
        int confirm = JOptionPane.showConfirmDialog(this, "Kembali ke Menu Utama?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new MenuUtama(currentUser).setVisible(true);
        }
    }
    
    private boolean validateInput() {
        if (txtKodePaket.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode Paket tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (txtNamaPaket.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Paket tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            int durasi = Integer.parseInt(txtDurasi.getText().trim());
            if (durasi <= 0) {
                JOptionPane.showMessageDialog(this, "Durasi harus lebih dari 0!", "Warning", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Durasi harus berupa angka!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            if (harga <= 0) {
                JOptionPane.showMessageDialog(this, "Harga harus lebih dari 0!", "Warning", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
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
    
    class CyberTextField extends JTextField {
        public CyberTextField() {
            super();
            setOpaque(false);
            setFont(new Font("Consolas", Font.PLAIN, 12));
            setForeground(TEXT_WHITE);
            setCaretColor(HEADER_BLUE);
            setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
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
