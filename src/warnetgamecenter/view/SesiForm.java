/*
 * SesiForm - Professional Cyber Cafe Gaming Theme
 * Dark Navy Blue with Statistics Dashboard
 */
package warnetgamecenter.view;

import java.awt.*;
import java.awt.event.*;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import warnetgamecenter.dao.MemberDAO;
import warnetgamecenter.dao.PaketDAO;
import warnetgamecenter.dao.SesiDAO;
import warnetgamecenter.model.Member;
import warnetgamecenter.model.Paket;
import warnetgamecenter.model.Sesi;
import warnetgamecenter.model.User;

public class SesiForm extends JFrame {
    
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
    private static final Color BTN_ORANGE = new Color(230, 126, 34);
    
    private User currentUser;
    private SesiDAO sesiDAO;
    private MemberDAO memberDAO;
    private PaketDAO paketDAO;
    
    private DefaultTableModel tableModel;
    private JTextField txtNoSesi, txtNoKomputer, txtCari;
    private JComboBox<String> cmbMember, cmbPaket, cmbStatus;
    private JLabel lblDurasi, lblBiaya;
    private JTable tableSesi;
    private JLabel lblTotalSesi, lblSesiAktif, lblTotalPendapatan;
    
    private CyberButton btnAdd, btnUpdate, btnDelete, btnReset, btnSearch, btnRefresh, btnBack;
    
    private int selectedId = -1;
    private List<Member> listMember;
    private List<Paket> listPaket;
    
    public SesiForm(User user) {
        this.currentUser = user;
        this.sesiDAO = new SesiDAO();
        this.memberDAO = new MemberDAO();
        this.paketDAO = new PaketDAO();
        initComponents();
        loadMemberData();
        loadPaketData();
        loadTableData();
        updateStatistics();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        setTitle("DATA SESI - Warnet Game Center Management");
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
        
        JLabel lblTitle = new JLabel("DATA SESI");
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
        
        JLabel lblFormTitle = new JLabel("[ FORM DATA SESI ]", SwingConstants.CENTER);
        lblFormTitle.setFont(new Font("Consolas", Font.BOLD, 16));
        lblFormTitle.setForeground(HEADER_BLUE);
        lblFormTitle.setBounds(0, 15, 340, 25);
        formPanel.add(lblFormTitle);
        
        int yPos = 50, gap = 58;
        
        // No Sesi
        addLabel(formPanel, "No. Sesi", 20, yPos);
        txtNoSesi = new CyberTextField();
        txtNoSesi.setBounds(20, yPos + 20, 300, 32);
        txtNoSesi.setEditable(false);
        formPanel.add(txtNoSesi);
        yPos += gap;
        
        // Member Dropdown
        addLabel(formPanel, "Member", 20, yPos);
        cmbMember = new JComboBox<>();
        cmbMember.setBounds(20, yPos + 20, 300, 32);
        cmbMember.setFont(new Font("Consolas", Font.PLAIN, 11));
        cmbMember.setForeground(TEXT_WHITE);
        cmbMember.setBackground(BG_DARK);
        cmbMember.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        cmbMember.addActionListener(e -> memberSelected());
        formPanel.add(cmbMember);
        yPos += gap;
        
        // Paket Dropdown
        addLabel(formPanel, "Paket", 20, yPos);
        cmbPaket = new JComboBox<>();
        cmbPaket.setBounds(20, yPos + 20, 300, 32);
        cmbPaket.setFont(new Font("Consolas", Font.PLAIN, 11));
        cmbPaket.setForeground(TEXT_WHITE);
        cmbPaket.setBackground(BG_DARK);
        cmbPaket.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 2));
        cmbPaket.addActionListener(e -> paketSelected());
        formPanel.add(cmbPaket);
        yPos += gap;
        
        // Info Durasi & Biaya
        JLabel lblInfoDurasi = new JLabel("Durasi:");
        lblInfoDurasi.setFont(new Font("Consolas", Font.BOLD, 10));
        lblInfoDurasi.setForeground(HEADER_BLUE);
        lblInfoDurasi.setBounds(20, yPos, 80, 20);
        formPanel.add(lblInfoDurasi);
        
        lblDurasi = new JLabel("-");
        lblDurasi.setFont(new Font("Consolas", Font.PLAIN, 11));
        lblDurasi.setForeground(BTN_BLUE);
        lblDurasi.setBounds(105, yPos, 200, 20);
        formPanel.add(lblDurasi);
        yPos += 22;
        
        JLabel lblInfoBiaya = new JLabel("Biaya:");
        lblInfoBiaya.setFont(new Font("Consolas", Font.BOLD, 10));
        lblInfoBiaya.setForeground(HEADER_BLUE);
        lblInfoBiaya.setBounds(20, yPos, 80, 20);
        formPanel.add(lblInfoBiaya);
        
        lblBiaya = new JLabel("-");
        lblBiaya.setFont(new Font("Consolas", Font.BOLD, 13));
        lblBiaya.setForeground(BTN_GREEN);
        lblBiaya.setBounds(105, yPos, 200, 20);
        formPanel.add(lblBiaya);
        yPos += 36;
        
        // No Komputer
        addLabel(formPanel, "No. Komputer", 20, yPos);
        txtNoKomputer = new CyberTextField();
        txtNoKomputer.setBounds(20, yPos + 20, 300, 32);
        formPanel.add(txtNoKomputer);
        yPos += gap;
        
        // Status
        addLabel(formPanel, "Status", 20, yPos);
        cmbStatus = new JComboBox<>(new String[]{"aktif", "selesai"});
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
        
        JLabel lblTableTitle = new JLabel("[ SESI LIST ]", SwingConstants.CENTER);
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
        String[] columnNames = {"ID", "No. Sesi", "Member", "Paket", "Durasi", "Biaya", "Tgl Sesi", "PC", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableSesi = new JTable(tableModel);
        tableSesi.setFont(new Font("Consolas", Font.PLAIN, 10));
        tableSesi.setRowHeight(28);
        tableSesi.setForeground(TEXT_WHITE);
        tableSesi.setBackground(BG_DARK);
        tableSesi.setSelectionBackground(BORDER_BLUE);
        tableSesi.setSelectionForeground(TEXT_WHITE);
        tableSesi.setGridColor(new Color(79, 137, 200, 80));
        tableSesi.setShowGrid(true);
        
        JTableHeader header = tableSesi.getTableHeader();
        header.setFont(new Font("Consolas", Font.BOLD, 10));
        header.setBackground(new Color(100, 100, 100));
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 32));
        header.setBorder(BorderFactory.createLineBorder(BORDER_BLUE, 1));
        
        tableSesi.getColumnModel().getColumn(0).setPreferredWidth(30);
        tableSesi.getColumnModel().getColumn(1).setPreferredWidth(75);
        tableSesi.getColumnModel().getColumn(2).setPreferredWidth(110);
        tableSesi.getColumnModel().getColumn(3).setPreferredWidth(110);
        tableSesi.getColumnModel().getColumn(4).setPreferredWidth(60);
        tableSesi.getColumnModel().getColumn(5).setPreferredWidth(85);
        tableSesi.getColumnModel().getColumn(6).setPreferredWidth(130);
        tableSesi.getColumnModel().getColumn(7).setPreferredWidth(50);
        tableSesi.getColumnModel().getColumn(8).setPreferredWidth(60);
        
        tableSesi.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tableClickAction();
            }
        });
        
        JScrollPane scrollTable = new JScrollPane(tableSesi);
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
        
        // Total Sesi
        JLabel lblTotalTitle = new JLabel("TOTAL SESI", SwingConstants.CENTER);
        lblTotalTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblTotalTitle.setForeground(HEADER_BLUE);
        lblTotalTitle.setBounds(50, 10, 200, 20);
        statsPanel.add(lblTotalTitle);
        
        lblTotalSesi = new JLabel("0", SwingConstants.CENTER);
        lblTotalSesi.setFont(new Font("Consolas", Font.BOLD, 28));
        lblTotalSesi.setForeground(TEXT_WHITE);
        lblTotalSesi.setBounds(50, 30, 200, 35);
        statsPanel.add(lblTotalSesi);
        
        // Sesi Aktif
        JLabel lblAktifTitle = new JLabel("SESI AKTIF", SwingConstants.CENTER);
        lblAktifTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblAktifTitle.setForeground(BTN_GREEN);
        lblAktifTitle.setBounds(280, 10, 200, 20);
        statsPanel.add(lblAktifTitle);
        
        lblSesiAktif = new JLabel("0", SwingConstants.CENTER);
        lblSesiAktif.setFont(new Font("Consolas", Font.BOLD, 28));
        lblSesiAktif.setForeground(BTN_GREEN);
        lblSesiAktif.setBounds(280, 30, 200, 35);
        statsPanel.add(lblSesiAktif);
        
        // Total Pendapatan
        JLabel lblPendapatanTitle = new JLabel("TOTAL PENDAPATAN", SwingConstants.CENTER);
        lblPendapatanTitle.setFont(new Font("Consolas", Font.BOLD, 11));
        lblPendapatanTitle.setForeground(BTN_ORANGE);
        lblPendapatanTitle.setBounds(510, 10, 200, 20);
        statsPanel.add(lblPendapatanTitle);
        
        lblTotalPendapatan = new JLabel("Rp 0", SwingConstants.CENTER);
        lblTotalPendapatan.setFont(new Font("Consolas", Font.BOLD, 18));
        lblTotalPendapatan.setForeground(BTN_ORANGE);
        lblTotalPendapatan.setBounds(510, 35, 200, 35);
        statsPanel.add(lblTotalPendapatan);
        
        tablePanel.add(statsPanel);
        mainPanel.add(tablePanel);
        
        add(mainPanel);
        generateNoSesi();
    }
    
    private void addLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Consolas", Font.BOLD, 11));
        label.setForeground(HEADER_BLUE);
        label.setBounds(x, y, 300, 16);
        panel.add(label);
    }
    
    private void generateNoSesi() {
        String noSesi = sesiDAO.generateNoSesi();
        txtNoSesi.setText(noSesi);
    }
    
    private void loadMemberData() {
        cmbMember.removeAllItems();
        cmbMember.addItem("-- Pilih Member --");
        listMember = memberDAO.getAllMember();
        
        for (Member m : listMember) {
            cmbMember.addItem(m.getNoMember() + " - " + m.getNama());
        }
    }
    
    private void loadPaketData() {
        cmbPaket.removeAllItems();
        cmbPaket.addItem("-- Pilih Paket --");
        listPaket = paketDAO.getAllPaket();
        
        for (Paket p : listPaket) {
            cmbPaket.addItem(p.getKodePaket() + " - " + p.getNamaPaket());
        }
    }
    
    private void memberSelected() {
        // Reset info jika index 0 dipilih
        if (cmbMember.getSelectedIndex() == 0) {
            lblDurasi.setText("-");
            lblBiaya.setText("-");
        }
    }
    
    private void paketSelected() {
        int index = cmbPaket.getSelectedIndex();
        if (index > 0) {
            Paket paket = listPaket.get(index - 1);
            NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
            lblDurasi.setText(paket.getDurasi() + " menit");
            lblBiaya.setText("Rp " + currencyFormat.format(paket.getHarga()));
        } else {
            lblDurasi.setText("-");
            lblBiaya.setText("-");
        }
    }
    
    private void loadTableData() {
        tableModel.setRowCount(0);
        var listSesi = sesiDAO.getAllSesi();
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        
        for (Sesi sesi : listSesi) {
            Object[] row = {
                sesi.getId(), 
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
    
    private void updateStatistics() {
        var listSesi = sesiDAO.getAllSesi();
        int total = listSesi.size();
        int sesiAktif = sesiDAO.getJumlahSesiAktif();
        double totalPendapatan = sesiDAO.getTotalPendapatan();
        
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        
        lblTotalSesi.setText(String.valueOf(total));
        lblSesiAktif.setText(String.valueOf(sesiAktif));
        lblTotalPendapatan.setText("Rp " + currencyFormat.format(totalPendapatan));
    }
    
    private void tambahAction() {
        if (!validateInput()) return;
        try {
            int memberIndex = cmbMember.getSelectedIndex();
            int paketIndex = cmbPaket.getSelectedIndex();
            
            Member member = listMember.get(memberIndex - 1);
            Paket paket = listPaket.get(paketIndex - 1);
            
            Sesi sesi = new Sesi();
            sesi.setNoSesi(txtNoSesi.getText().trim());
            sesi.setIdMember(member.getId());
            sesi.setKodePaket(paket.getKodePaket());
            sesi.setNamaMember(member.getNama());
            sesi.setNamaPaket(paket.getNamaPaket());
            sesi.setDurasi(paket.getDurasi());
            sesi.setBiaya(paket.getHarga());
            sesi.setTanggalSesi(new Timestamp(System.currentTimeMillis()));
            sesi.setNoKomputer(txtNoKomputer.getText().trim());
            sesi.setStatus(cmbStatus.getSelectedItem().toString());
            
            if (sesiDAO.tambahSesi(sesi)) {
                JOptionPane.showMessageDialog(this, "Data sesi berhasil ditambahkan!", "Success", JOptionPane.INFORMATION_MESSAGE);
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
            int memberIndex = cmbMember.getSelectedIndex();
            int paketIndex = cmbPaket.getSelectedIndex();
            
            Member member = listMember.get(memberIndex - 1);
            Paket paket = listPaket.get(paketIndex - 1);
            
            Sesi sesi = new Sesi();
            sesi.setId(selectedId);
            sesi.setNoSesi(txtNoSesi.getText().trim());
            sesi.setIdMember(member.getId());
            sesi.setKodePaket(paket.getKodePaket());
            sesi.setNamaMember(member.getNama());
            sesi.setNamaPaket(paket.getNamaPaket());
            sesi.setDurasi(paket.getDurasi());
            sesi.setBiaya(paket.getHarga());
            sesi.setTanggalSesi(new Timestamp(System.currentTimeMillis()));
            sesi.setNoKomputer(txtNoKomputer.getText().trim());
            sesi.setStatus(cmbStatus.getSelectedItem().toString());
            
            if (sesiDAO.updateSesi(sesi)) {
                JOptionPane.showMessageDialog(this, "Data sesi berhasil diupdate!", "Success", JOptionPane.INFORMATION_MESSAGE);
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
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data sesi ini?", 
                                                    "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            if (sesiDAO.hapusSesi(selectedId)) {
                JOptionPane.showMessageDialog(this, "Data sesi berhasil dihapus!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadTableData();
                updateStatistics();
                batalAction();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void batalAction() {
        txtNoSesi.setText("");
        cmbMember.setSelectedIndex(0);
        cmbPaket.setSelectedIndex(0);
        lblDurasi.setText("-");
        lblBiaya.setText("-");
        txtNoKomputer.setText("");
        cmbStatus.setSelectedIndex(0);
        selectedId = -1;
        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);
        generateNoSesi();
        tableSesi.clearSelection();
    }
    
    private void cariAction() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadTableData();
            updateStatistics();
            return;
        }
        tableModel.setRowCount(0);
        var listSesi = sesiDAO.cariSesi(keyword);
        NumberFormat currencyFormat = NumberFormat.getInstance(Locale.GERMANY);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        
        for (Sesi sesi : listSesi) {
            Object[] row = {
                sesi.getId(), 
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
        if (listSesi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan!", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void tableClickAction() {
        int row = tableSesi.getSelectedRow();
        if (row != -1) {
            selectedId = (int) tableModel.getValueAt(row, 0);
            txtNoSesi.setText(tableModel.getValueAt(row, 1).toString());
            
            // Set member
            String memberName = tableModel.getValueAt(row, 2).toString();
            for (int i = 0; i < cmbMember.getItemCount(); i++) {
                if (cmbMember.getItemAt(i).contains(memberName)) {
                    cmbMember.setSelectedIndex(i);
                    break;
                }
            }
            
            // Set paket
            String paketName = tableModel.getValueAt(row, 3).toString();
            for (int i = 0; i < cmbPaket.getItemCount(); i++) {
                if (cmbPaket.getItemAt(i).contains(paketName)) {
                    cmbPaket.setSelectedIndex(i);
                    break;
                }
            }
            
            txtNoKomputer.setText(tableModel.getValueAt(row, 7).toString());
            cmbStatus.setSelectedItem(tableModel.getValueAt(row, 8).toString());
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
        if (cmbMember.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Pilih member terlebih dahulu!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (cmbPaket.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Pilih paket terlebih dahulu!", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (txtNoKomputer.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No. Komputer tidak boleh kosong!", "Warning", JOptionPane.WARNING_MESSAGE);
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
