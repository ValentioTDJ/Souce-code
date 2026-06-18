package com.example.studiobookingsystem.gui;

import com.example.studiobookingsystem.entity.AlatMusik;
import com.example.studiobookingsystem.service.ReservasiService;
import com.example.studiobookingsystem.service.StudioService;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dashboard extends JFrame {

    @Autowired
    private ReservasiService reservasiService;

    @Autowired
    private StudioService studioService;

    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Font MAIN_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private DefaultTableModel modelReservasi;
    private DefaultTableModel modelAlat;

    public Dashboard() {
    }

    public void initGui() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("Table.rowHeight", 30);

            UIManager.put("TableHeader.background", new Color(240, 240, 240));
            UIManager.put("TableHeader.foreground", Color.BLACK);
            UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 14));

            UIManager.put("Table.foreground", Color.BLACK);
            UIManager.put("Table.font", this.MAIN_FONT);
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.setTitle("Studio Booking System v1.0 - Modern Dashboard");
        this.setSize(1100, 700);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setPreferredSize(new Dimension(200, 700));

        JLabel lblLogo = new JLabel("STUDIO PRO");
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblLogo.setBorder(new EmptyBorder(20, 0, 20, 0));
        sidebar.add(lblLogo);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(this.PRIMARY_COLOR);
        header.setPreferredSize(new Dimension(0, 60));

        // PERBAIKAN: Mengganti konstanta perataan teks menjadi SwingConstants yang valid
        JLabel title = new JLabel("  Management Dashboard", javax.swing.SwingConstants.LEFT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        header.add(title, BorderLayout.WEST);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.addTab("📅 Jadwal Reservasi", this.createReservasiPanel());
        tabs.addTab("🎸 Status Studio & Alat", this.createStudioPanel());
        tabs.addTab("💰 Kelola Keuangan", this.createKeuanganPanel());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(tabs, BorderLayout.CENTER);

        this.add(sidebar, BorderLayout.WEST);
        this.add(mainPanel);
        this.setVisible(true);
    }

    private JPanel createReservasiPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        this.modelReservasi = new DefaultTableModel(new String[]{"ID Booking", "Nama Pelanggan", "Nama Studio", "Waktu Mulai", "Status"}, 0);
        JTable table = new JTable(this.modelReservasi);
        table.setSelectionBackground(new Color(235, 245, 251));
        table.setSelectionForeground(Color.BLACK);

        JButton btnRefresh = new JButton("🔄 Refresh Data Database");
        btnRefresh.setBackground(this.PRIMARY_COLOR);
        btnRefresh.setForeground(Color.ORANGE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRefresh.addActionListener(e -> this.refreshData());

        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(btnRefresh, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createStudioPanel() {
        JPanel p = new JPanel(new GridLayout(1, 2, 20, 0));
        p.setBorder(new EmptyBorder(15, 15, 15, 15));

        this.modelAlat = new DefaultTableModel(new String[]{"Alat Musik", "Kondisi", "Jam Pakai", "Sisa Lifespan"}, 0);
        JTable tableAlat = new JTable(this.modelAlat);
        tableAlat.setSelectionBackground(new Color(235, 245, 251));
        tableAlat.setSelectionForeground(Color.BLACK);

        JPanel left = new JPanel(new BorderLayout());
        left.add(new JLabel("📦 Inventaris Alat Musik & Real-time Lifespan"), BorderLayout.NORTH);
        left.add(new JScrollPane(tableAlat), BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 50));
        right.setBorder(BorderFactory.createTitledBorder("Kontrol Ruangan"));

        JButton b1 = new JButton("Set Studio: DIGUNAKAN");
        b1.setBackground(new Color(231, 76, 60));
        b1.setForeground(Color.BLACK);
        b1.addActionListener(e -> {
            this.studioService.perbaruiStatusStudio("STD-A", "Digunakan");
            JOptionPane.showMessageDialog(this.rootPane, "Status diupdate ke Database!");
            this.refreshData();
        });

        JButton b2 = new JButton("Set Studio: TERSEDIA");
        b2.setBackground(this.SUCCESS_COLOR);
        b2.setForeground(Color.BLACK);
        b2.addActionListener(e -> {
            this.studioService.perbaruiStatusStudio("STD-A", "Tersedia");
            JOptionPane.showMessageDialog(this.rootPane, "Status diupdate ke Database!");
            this.refreshData();
        });

        right.add(b1);
        right.add(b2);
        p.add(left);
        p.add(right);
        return p;
    }

    private JPanel createKeuanganPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        JTextField inv = new JTextField(20);
        JTextField dnd = new JTextField(20);
        JButton btn = new JButton("💰 Terapkan Denda & Update Total");
        btn.setBackground(this.SUCCESS_COLOR);
        btn.setForeground(Color.WHITE);

        JTextField txtBookingID = new JTextField(20);
        JTextField txtInvoiceIDABC = new JTextField(20);
        JButton btnHitungABC = new JButton("⚡ Selesai Sesi & Hitung Profit ABC");
        btnHitungABC.setBackground(this.PRIMARY_COLOR);
        btnHitungABC.setForeground(Color.WHITE);

        g.gridx = 0; g.gridy = 0; p.add(new JLabel("ID Invoice:"), g);
        g.gridx = 1; p.add(inv, g);
        g.gridx = 0; g.gridy = 1; p.add(new JLabel("Jumlah Denda:"), g);
        g.gridx = 1; p.add(dnd, g);
        g.gridx = 1; g.gridy = 2; p.add(btn, g);

        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        p.add(new JLabel("---------------------------------------------------------------------------------------"), g);
        g.gridwidth = 1;

        g.gridx = 0; g.gridy = 4; p.add(new JLabel("ID Booking (ABC):"), g);
        g.gridx = 1; p.add(txtBookingID, g);
        g.gridx = 0; g.gridy = 5; p.add(new JLabel("ID Invoice (ABC):"), g);
        g.gridx = 1; p.add(txtInvoiceIDABC, g);
        g.gridx = 1; g.gridy = 6; p.add(btnHitungABC, g);

        btn.addActionListener(e -> {
            try {
                this.reservasiService.tambahDenda(inv.getText(), new BigDecimal(dnd.getText()));
                JOptionPane.showMessageDialog(this.rootPane, "Data Keuangan Berhasil Diperbarui!");
                this.refreshData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.rootPane, "Gagal: " + ex.getMessage());
            }
        });

        btnHitungABC.addActionListener(e -> {
            try {
                this.reservasiService.prosesSelesaiSesiDanHitungABC(txtBookingID.getText(), txtInvoiceIDABC.getText());
                JOptionPane.showMessageDialog(this.rootPane, "Sukses! Sesi Ditutup. Depresiasi & Profit Bersih Riil Berhasil Dihitung.");
                this.refreshData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this.rootPane, "Gagal Hitung ABC: " + ex.getMessage());
            }
        });

        return p;
    }

    private void refreshData() {
        if (this.reservasiService == null || this.studioService == null) {
            return;
        }

        this.modelReservasi.setRowCount(0);
        List<Object[]> dataJadwal = this.reservasiService.getJadwalHarian();

        if (dataJadwal == null || dataJadwal.isEmpty()) {
            this.modelReservasi.addRow(new Object[]{"...", "...", "Belum ada data masuk", "...", "..."});
            this.modelReservasi.addRow(new Object[]{"...", "...", "...", "...", "..."});
            this.modelReservasi.addRow(new Object[]{"...", "...", "...", "...", "..."});
        } else {
            for (Object[] row : dataJadwal) {
                this.modelReservasi.addRow(row);
            }
        }

        this.modelAlat.setRowCount(0);
        List<AlatMusik> dataAlat = this.studioService.getAlatMusikByStudio("STD-A");

        if (dataAlat == null || dataAlat.isEmpty()) {
            this.modelAlat.addRow(new Object[]{"...", "Belum ada aset terdaftar", "...", "..."});
            this.modelAlat.addRow(new Object[]{"...", "...", "...", "..."});
            this.modelAlat.addRow(new Object[]{"...", "...", "...", "..."});
        } else {
            for (AlatMusik a : dataAlat) {
                int sisaLifespan = a.getLifespanJam() - a.getAkumulasiJamPakai();
                if (sisaLifespan < 0) sisaLifespan = 0;

                this.modelAlat.addRow(new Object[]{
                        a.getNamaAlat(),
                        a.getKondisi(),
                        a.getAkumulasiJamPakai() + " Jam",
                        sisaLifespan + " Jam"
                });
            }
        }
    }
}