/*
 * MemberForm - Professional Cyber Cafe Gaming Theme
 * Dark Navy Blue with Statistics Dashboard
 */
package warnetgamecenter.view;

import warnetgamecenter.dao.MemberDAO;
import warnetgamecenter.model.Member;
import warnetgamecenter.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.text.SimpleDateFormat;

public class MemberForm extends JFrame {
    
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
    private MemberDAO memberDAO;
    private DefaultTableModel tableModel;
    
    private JTextField txtNoMember, txtNama, txtTelepon, txtTanggalDaftar, txtCari;
    private JTextArea txtAlamat;
    private JComboBox<String> cmbStatus;
    private JTable tableMember;
    private JLabel lblTotalMember, lblMemberAktif, lblMemberNonaktif;
    
    private CyberButton btnAdd, btnUpdate, btnDelete, btnReset, btnSearch, btnRefresh, btnBack;
    
    private int selectedId = -1;
    
    public MemberForm(User user) {
        this.currentUser = user;
        this.memberDAO = new MemberDAO();
        initComponents();
        loadTableData();
        updateStatistics();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("DATA MEMBER - Warnet Game Center Management");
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
        
        JLabel lblTitle = new JLabel("DATA MEMBER");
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
        
        JLabel lblFormTitle = new JLabel("[ FORM DATA MEMBER ]", SwingConstants.CENTER);
        lblFormTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblFormTitle.setForeground(HEADER_BLUE);
        lblFormTitle.setBounds(0, 15, 340, 25);
        formPanel.add(lblFormTitle);
        
        int yPos = 50, gap = 58;
        
        // No Member
        addLabel(formPanel, "No Member", 20, yPos);
        txtNoMember = new CyberTextField();
        txtNoMember.setBounds(20, yPos + 20, 300, 32);
        txtNoMember.setEditable(false);
        formPanel.add(txtNoMember);
        yPos += gap;
        
        // Nama Lengkap
        addLabel(formPanel, "Nama Lengkap", 20, yPos);
        txtNama = new CyberTextField();
        txtNama.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtNama);
        yPos += gap;
        
        // Alamat
        addLabel(formPanel, "Alamat", 20, yPos);
        txtAlamat = new JTextArea();
        txtAlamat.setFont(new Font("Consolas", Font.PLAIN, 11));
        txtAlamat.setForeground(TEXT_WHITE);
        txtAlamat.setBackground(BG_DARK);
        txtAlamat.setCaretColor(HEADER_BLUE);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        txtAlamat.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_BLUE, 2),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        scrollAlamat.setBounds(20, yPos + 20, 300, 50);
        scrollAlamat.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        scrollAlamat.getViewport().setBackground(BG_DARK);
        formPanel.add(scrollAlamat);
        yPos += 78;
        
        // Telepon
        addLabel(formPanel, "Telepon", 20, yPos);
        txtTelepon = new CyberTextField();
        txtTelepon.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtTelepon);
        yPos += gap;
        
        // Tanggal Daftar
        addLabel(formPanel, "Tanggal Daftar (YYYY-MM-DD)", 20, yPos);
        txtTanggalDaftar = new CyberTextField();
        txtTanggalDaftar.setBounds(20, yPos + 20, 300, 32);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        txtTanggalDaftar.setText(sdf.format(new java.util.Date()));
        formPanel.add(txtTanggalDaftar);
        yPos += gap;
        
        // Status
        addLabel(formPanel, "Status", 20, yPos);
        cmbStatus = new JComboBox<>(new String[]{"aktif", "nonaktif"});
        cmbStatus.setBounds(20, yPos + 20, 300, 32);
        cmbStatus.setFont(new Font("Consolas", Font.PLAIN, 11));
        cmbStatus.setForeground(TEXT_WHITE);
        cmbStatus.setBackground(BG_DARK);
        cmbStatus.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        formPanel.add(cmbStatus);
        yPos += 60;
        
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
        
        JLabel lblTableTitle = new JLabel("[ MEMBER LIST ]", SwingConstants.CENTER);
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
        String[] columnNames = {"ID", "No. Member", "Nama", "Alamat", "Telepon", "Tgl Daftar", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableMember = new JTable(tableModel);
        tableMember.setFont(new Font("Consolas", Font.PLAIN, 11));
        tableMember.setRowHeight(28);
        tableMember.setForeground(TEXT_WHITE);
        tableMember.setBackground(BG_DARK);
        tableMember.setSelectionBackground(BORDER_BLUE);
        tableMember.setSelectionForeground(TEXT_WHITE);
        tableMember.setGridColor(new Color(79, 137, 200, 80));
        tableMember.setShowGrid(true);
        
        JTableHeader header = tableMember.getTableHeader();
        header.setFont(new Font("Consolas", Font.BOLD, 11));
        header.setBackground(new Color(100, 100, 100));
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 1));
        
        tableMember.getColumnModel().getColumn(0).setPreferredWidth(40);
        tableMember.getColumnModel().getColumn(1).setPreferredWidth(90);
        tableMember.getColumnModel().getColumn(2).setPreferredWidth(140);
        tableMember.getColumnModel().getColumn(3).setPreferredWidth(160);
        tableMember.getColumnModel().getColumn(4).setPreferredWidth(100);
        tableMember.getColumnModel().getColumn(5).setPreferredWidth(90);
        tableMember.getColumnModel().getColumn(6).setPreferredWidth(70);
        
        tableMember.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableClickAction();
            }
        });
        
        JScrollPane scrollTable = new JScrollPane(tableMember);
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
        
        // Total Member
        JLabel lblTotalTitle = new JLabel("TOTAL MEMBER", SwingConstants.CENTER);
        lblTotalTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblTotalTitle.setForeground(HEADER_BLUE);
        lblTotalTitle.setBounds(50, 10, 200, 20);
        statsPanel.add(lblTotalTitle);
        
        lblTotalMember = new JLabel("0", SwingConstants.CENTER);
        lblTotalMember.setFont(new Font("Consolas", Font.BOLD, 28));
        lblTotalMember.setForeground(TEXT_WHITE);
        lblTotalMember.setBounds(50, 30, 200, 35);
        statsPanel.add(lblTotalMember);
        
        // Member Aktif
        JLabel lblAktifTitle = new JLabel("MEMBER AKTIF", SwingConstants.CENTER);
        lblAktifTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblAktifTitle.setForeground(BTN_GREEN);
        lblAktifTitle.setBounds(280, 10, 200, 20);
        statsPanel.add(lblAktifTitle);
        
        lblMemberAktif = new JLabel("0", SwingConstants.CENTER);
        lblMemberAktif.setFont(new Font("Consolas", Font.BOLD, 28));
        lblMemberAktif.setForeground(BTN_GREEN);
        lblMemberAktif.setBounds(280, 30, 200, 35);
        statsPanel.add(lblMemberAktif);
        
        // Member Nonaktif
        JLabel lblNonaktifTitle = new JLabel("MEMBER NONAKTIF", SwingConstants.CENTER);
        lblNonaktifTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblNonaktifTitle.setForeground(BTN_RED);
        lblNonaktifTitle.setBounds(510, 10, 200, 20);
        statsPanel.add(lblNonaktifTitle);
        
        lblMemberNonaktif = new JLabel("0", SwingConstants.CENTER);
        lblMemberNonaktif.setFont(new Font("Consolas", Font.BOLD, 28));
        lblMemberNonaktif.setForeground(BTN_RED);
        lblMemberNonaktif.setBounds(510, 30, 200, 35);
        statsPanel.add(lblMemberNonaktif);
        
        tablePanel.add(statsPanel);
        mainPanel.add(tablePanel);
        
        add(mainPanel);
        generateNoMember();
    }
    
    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.BOLD, 11));
        label.setForeground(HEADER_BLUE);
        label.setBounds(x, y, 300, 16);
        panel.add(label);
    }
    
    private void generateNoMember() {
        String noMember = memberDAO.generateNoMember();
        txtNoMember.setText(noMember);
    }
    
    private void loadTableData() {
        tableModel.setRowCount(0);
        var listMember = memberDAO.getAllMember();
        for (Member member : listMember) {
            Object[] row = {member.getId(), member.getNoMember(), member.getNama(), 
                           member.getAlamat(), member.getTelepon(), member.getTanggalDaftar(), member.getStatus()};
            tableModel.addRow(row);
        }
    }
    
    private void updateStatistics() {
        var listMember = memberDAO.getAllMember();
        int total = listMember.size();
        int aktif = (int) listMember.stream().filter(m -> "aktif".equals(m.getStatus())).count();
        int nonaktif = total - aktif;
        
        lblTotalMember.setText(String.valueOf(total));
        lblMemberAktif.setText(String.valueOf(aktif));
        lblMemberNonaktif.setText(String.valueOf(nonaktif));
    }
    
    private void tambahAction() {
        if (!validateInput()) return;
        try {
            Member member = new Member();
            member.setNoMember(txtNoMember.getText().trim());
            member.setNama(txtNama.getText().trim());
            member.setAlamat(txtAlamat.getText().trim());
            member.setTelepon(txtTelepon.getText().trim());
            member.setTanggalDaftar(Date.valueOf(txtTanggalDaftar.getText().trim()));
            member.setStatus(cmbStatus.getSelectedItem().toString());
            
            if (memberDAO.tambahMember(member)) {
                JOptionPane.showMessageDialog(this, "Data member berhasil ditambahkan!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateAction() {
        if (!validateInput()) return;
        try {
            Member member = new Member();
            member.setId(selectedId);
            member.setNoMember(txtNoMember.getText().trim());
            member.setNama(txtNama.getText().trim());
            member.setAlamat(txtAlamat.getText().trim());
            member.setTelepon(txtTelepon.getText().trim());
            member.setTanggalDaftar(Date.valueOf(txtTanggalDaftar.getText().trim()));
            member.setStatus(cmbStatus.getSelectedItem().toString());
            
            if (memberDAO.updateMember(member)) {
                JOptionPane.showMessageDialog(this, "Data member berhasil diupdate!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal mengupdate data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void hapusAction() {
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data member ini?", 
                                                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (memberDAO.hapusMember(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data member berhasil dihapus!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void batalAction() {
        txtNoMember.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        txtTanggalDaftar.setText(sdf.format(new java.util.Date()));
        cmbStatus.setSelectedIndex(0);
        selectedId = -1;
        txtNoMember.setEditable(false);
        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        generateNoMember();
        tableMember.clearSelection();
    }
    
    private void cariAction() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadTableData();
            updateStatistics();
            return;
        }
        tableModel.setRowCount(0);
        var listMember = memberDAO.cariMember(keyword);
        for (Member member : listMember) {
            Object[] row = {member.getId(), member.getNoMember(), member.getNama(), 
                           member.getAlamat(), member.getTelepon(), member.getTanggalDaftar(), member.getStatus()};
            tableModel.addRow(row);
        }
        if (listMember.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void tableClickAction() {
        int row = tableMember.getSelectedRow();
        if (row != -1) {
            selectedId = (int) tableModel.getValueAt(row, 0);
            txtNoMember.setText(tableModel.getValueAt(row, 1).toString());
            txtNama.setText(tableModel.getValueAt(row, 2).toString());
            txtAlamat.setText(tableModel.getValueAt(row, 3).toString());
            txtTelepon.setText(tableModel.getValueAt(row, 4).toString());
            txtTanggalDaftar.setText(tableModel.getValueAt(row, 5).toString());
            cmbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());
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
        if (txtNoMember.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. Member tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (txtTelepon.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Telepon tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            Date.valueOf(txtTanggalDaftar.getText().trim());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan YYYY-MM-DD", "Warning", JOptionPane.WARNING_MESSAGE);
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
