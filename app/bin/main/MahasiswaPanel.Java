import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MahasiswaPanel extends JPanel {
    private arrayList <Mahasiswa> databaseMhs = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtSearch;
    private JButton btnSearch;
    private JButton btnReset;

    private JTextField txtNim;
    private JTextField txtNama;
    private JTextField txtEmail;
    private JLable lblFormTitle;
    private JLable lblFormError;
    private JButton btnSave;

    private int selectedRowIndex = -1;

    public MahasiswaPanel() {
        setLayout(new BorderLayout());

        databaseMhs.add(new Mahasiswa("11" , "Richtofen" , "Richtofen@ithb.ac.id"));
        databaseMhs.add(new Mahasiswa("12" , "Dempsey" , "Dempsey@ithb.ac.id"));

        JPanelTopPanel = new JPanel(new BorderLayout());

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        searchPanel.add(new JLabel("Search:"));
        txtSearch = new JTextField(15);
        searchPanel.add(txtSearch);
        
        btnSearch = new JButton("Filter");
        btnReset = new JButton("Reset");
        searchPanel.add(btnSearch);
        searchPanel.add(btnReset);
        topPanel.add(searchPanel, BorderLayout.WEST);

        JButton btnOpenAddForm = new JButton("Tambah Mahasiswa");
        JPanel btnAddWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAddWrapper.add(btnOpenAddForm);
        topPanel.add(btnAddWrapper, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"NIM", "Nama", "Email"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        refreshTable(databaseMhs);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        JPanel actionButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnTriggerEdit = new JButton("Edit Row Terpilih");
        JButton btnDelete = new JButton("Delete Row");
        actionButtonPanel.add(btnTriggerEdit);
        actionButtonPanel.add(btnDelete);
        bottomPanel.add(actionButtonPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 1, 2, 2));
        
        JPanel fRow1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblFormTitle = new JLabel("MODE: TAMBAH MAHASISWA");
        fRow1.add(lblFormTitle);
        formPanel.add(fRow1);

        JPanel fRow2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fRow2.add(new JLabel("NIM:   "));
        txtNim = new JTextField(15);
        fRow2.add(txtNim);
        formPanel.add(fRow2);

        JPanel fRow3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fRow3.add(new JLabel("Nama: "));
        txtNama = new JTextField(15);
        fRow3.add(txtNama);
        formPanel.add(fRow3);

        JPanel fRow4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fRow4.add(new JLabel("Email:"));
        txtEmail = new JTextField(15);
        fRow4.add(txtEmail);
        lblFormError = new JLabel("");
        lblFormError.setForeground(Color.RED);
        fRow4.add(lblFormError);
        formPanel.add(fRow4);

        JPanel fRow5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnSave = new JButton("Simpan Data");
        fRow5.add(btnSave);
        formPanel.add(fRow5);

        bottomPanel.add(formPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String keyword = txtSearch.getText().toLowerCase();
                ArrayList<Mahasiswa> filtered = new ArrayList<>();
                for (Mahasiswa m : databaseMhs) {
                    if (m.getNim().toLowerCase().contains(keyword) || 
                        m.getNama().toLowerCase().contains(keyword) || 
                        m.getEmail().toLowerCase().contains(keyword)) {
                        filtered.add(m);
                    }
                }
                refreshTable(filtered);
            }
        });

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtSearch.setText("");
                refreshTable(databaseMhs);
            }
        });

        btnOpenAddForm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedRowIndex = -1;
                lblFormTitle.setText("MODE: TAMBAH MAHASISWA");
                clearForm();
            }
        });

        btnTriggerEdit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(MahasiswaPanel.this, "Silakan pilih baris tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                selectedRowIndex = selectedRow;
                lblFormTitle.setText("MODE: EDIT MAHASISWA");
                
                txtNim.setText(tableModel.getValueAt(selectedRow, 0).toString());
                txtNama.setText(tableModel.getValueAt(selectedRow, 1).toString());
                txtEmail.setText(tableModel.getValueAt(selectedRow, 2).toString());
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nim = txtNim.getText().trim();
                String nama = txtNama.getText().trim();
                String email = txtEmail.getText().trim();

                if (nim.isEmpty() || nama.isEmpty() || email.isEmpty()) {
                    lblFormError.setText(" Semua field wajib diisi!");
                    return;
                }
                lblFormError.setText("");

                if (selectedRowIndex == -1) {
                    databaseMhs.add(new Mahasiswa(nim, nama, email));
                    JOptionPane.showMessageDialog(MahasiswaPanel.this, "Berhasil menambah mahasiswa baru!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    String targetNim = tableModel.getValueAt(selectedRowIndex, 0).toString();
                    for (Mahasiswa m : databaseMhs) {
                        if (m.getNim().equals(targetNim)) {
                            m.setNim(nim);
                            m.setNama(nama);
                            m.setEmail(email);
                        }
                    }
                    JOptionPane.showMessageDialog(MahasiswaPanel.this, "Berhasil memperbarui data mahasiswa!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    selectedRowIndex = -1;
                    lblFormTitle.setText("MODE: TAMBAH MAHASISWA");
                }
                clearForm();
                refreshTable(databaseMhs);
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(MahasiswaPanel.this, "Pilih data mahasiswa yang ingin didelete!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int result = JOptionPane.showConfirmDialog(MahasiswaPanel.this, "Are you sure?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    String targetNim = tableModel.getValueAt(selectedRow, 0).toString();
                    databaseMhs.removeIf(m -> m.getNim().equals(targetNim));
                    
                    refreshTable(databaseMhs);
                    JOptionPane.showMessageDialog(MahasiswaPanel.this, "Data mahasiswa berhasil dihapus.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                }
            }
        });
    }

    private void refreshTable(ArrayList<Mahasiswa> list) {
        tableModel.setRowCount(0);
        for (Mahasiswa m : list) {
            tableModel.addRow(new Object[]{m.getNim(), m.getNama(), m.getEmail()});
        }
    }

    private void clearForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtEmail.setText("");
        lblFormError.setText("");
    }
}
