import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;

public class CafeWahyu extends JFrame {
    // Deklarasi komponen
    JCheckBox pecelAyam, ayamGeprek, mieNas, nasiGoreng, mieGorengPedas, mieRebus, martabakMie;
    JCheckBox jusMangga, jusPokat, jusJeruk, tehTelur, fantaSusu, extraJos, minumSerbaBlender, popIce, tehEs, tehPanas, nutrisari, kopiHitam, kopiSusu, tehTelurTapai;
    JTextField harga1, jumlah1, harga2, jumlah2, total;
    JButton hapus, selesai;
    JLabel bungkus1, bungkus2, title;

    public CafeWahyu() {
        setTitle("Cafe Wahyu");
        setSize(600, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(Color.decode("#E6F3FF"));

        // Judul
        title = new JLabel("Cafe Wahyu", SwingConstants.CENTER);
        title.setBounds(0, 10, 600, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        // Label Makanan
        JLabel makananLabel = new JLabel("Makanan");
        makananLabel.setBounds(20, 45, 60, 20);
        add(makananLabel);

        // Checkbox Menu Makanan
        pecelAyam = new JCheckBox("Pecel Ayam");
        pecelAyam.setBounds(20, 70, 140, 20);
        pecelAyam.setBackground(Color.WHITE);
        add(pecelAyam);

        ayamGeprek = new JCheckBox("Ayam Geprek");
        ayamGeprek.setBounds(20, 90, 140, 20);
        ayamGeprek.setBackground(Color.WHITE);
        add(ayamGeprek);

        mieNas = new JCheckBox("Mie Nas");
        mieNas.setBounds(20, 110, 140, 20);
        mieNas.setBackground(Color.WHITE);
        add(mieNas);

        nasiGoreng = new JCheckBox("Nasi Goreng");
        nasiGoreng.setBounds(20, 130, 140, 20);
        nasiGoreng.setBackground(Color.WHITE);
        add(nasiGoreng);

        mieGorengPedas = new JCheckBox("Mie Goreng Pedas");
        mieGorengPedas.setBounds(20, 150, 140, 20);
        mieGorengPedas.setBackground(Color.WHITE);
        add(mieGorengPedas);

        mieRebus = new JCheckBox("Mie Rebus");
        mieRebus.setBounds(20, 170, 140, 20);
        mieRebus.setBackground(Color.WHITE);
        add(mieRebus);

        martabakMie = new JCheckBox("Martabak Mie");
        martabakMie.setBounds(20, 190, 140, 20);
        martabakMie.setBackground(Color.WHITE);
        add(martabakMie);

        // Label Minuman
        JLabel minumanLabel = new JLabel("Minuman");
        minumanLabel.setBounds(200, 45, 60, 20);
        add(minumanLabel);

        // Checkbox Minuman
        jusMangga = new JCheckBox("Jus Mangga");
        jusMangga.setBounds(200, 70, 140, 20);
        jusMangga.setBackground(Color.WHITE);
        add(jusMangga);

        jusPokat = new JCheckBox("Jus Pokat");
        jusPokat.setBounds(200, 90, 140, 20);
        jusPokat.setBackground(Color.WHITE);
        add(jusPokat);

        jusJeruk = new JCheckBox("Jus Jeruk");
        jusJeruk.setBounds(200, 110, 140, 20);
        jusJeruk.setBackground(Color.WHITE);
        add(jusJeruk);

        tehTelur = new JCheckBox("Teh Telur");
        tehTelur.setBounds(200, 130, 140, 20);
        tehTelur.setBackground(Color.WHITE);
        add(tehTelur);

        fantaSusu = new JCheckBox("Fanta Susu");
        fantaSusu.setBounds(200, 150, 140, 20);
        fantaSusu.setBackground(Color.WHITE);
        add(fantaSusu);

        extraJos = new JCheckBox("Extra Jos");
        extraJos.setBounds(200, 170, 140, 20);
        extraJos.setBackground(Color.WHITE);
        add(extraJos);

        minumSerbaBlender = new JCheckBox("Minum Serba Blender");
        minumSerbaBlender.setBounds(200, 190, 160, 20);
        minumSerbaBlender.setBackground(Color.WHITE);
        add(minumSerbaBlender);

        popIce = new JCheckBox("Pop Ice");
        popIce.setBounds(370, 70, 140, 20);
        popIce.setBackground(Color.WHITE);
        add(popIce);

        tehEs = new JCheckBox("Teh Es");
        tehEs.setBounds(370, 90, 140, 20);
        tehEs.setBackground(Color.WHITE);
        add(tehEs);

        tehPanas = new JCheckBox("Teh Panas");
        tehPanas.setBounds(370, 110, 140, 20);
        tehPanas.setBackground(Color.WHITE);
        add(tehPanas);

        nutrisari = new JCheckBox("Nutrisari");
        nutrisari.setBounds(370, 130, 140, 20);
        nutrisari.setBackground(Color.WHITE);
        add(nutrisari);

        kopiHitam = new JCheckBox("Kopi Hitam");
        kopiHitam.setBounds(370, 150, 140, 20);
        kopiHitam.setBackground(Color.WHITE);
        add(kopiHitam);

        kopiSusu = new JCheckBox("Kopi Susu");
        kopiSusu.setBounds(370, 170, 140, 20);
        kopiSusu.setBackground(Color.WHITE);
        add(kopiSusu);

        tehTelurTapai = new JCheckBox("Teh Telur Tapai");
        tehTelurTapai.setBounds(370, 190, 140, 20);
        tehTelurTapai.setBackground(Color.WHITE);
        add(tehTelurTapai);

        // ItemListener untuk menu makanan
        pecelAyam.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("12000");
            } else {
                harga1.setText("");
            }
        });

        ayamGeprek.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("12000");
            } else {
                harga1.setText("");
            }
        });

        mieNas.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("12000");
            } else {
                harga1.setText("");
            }
        });

        nasiGoreng.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("10000");
            } else {
                harga1.setText("");
            }
        });

        mieGorengPedas.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("10000");
            } else {
                harga1.setText("");
            }
        });

        mieRebus.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                martabakMie.setSelected(false);
                harga1.setText("10000");
            } else {
                harga1.setText("");
            }
        });

        martabakMie.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                harga1.setText("12000");
            } else {
                harga1.setText("");
            }
        });

        // ItemListener untuk menu minuman
        jusMangga.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("10000");
            } else {
                harga2.setText("");
            }
        });

        jusPokat.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("10000");
            } else {
                harga2.setText("");
            }
        });

        jusJeruk.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("6000");
            } else {
                harga2.setText("");
            }
        });

        tehTelur.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("10000");
            } else {
                harga2.setText("");
            }
        });

        fantaSusu.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("8000");
            } else {
                harga2.setText("");
            }
        });

        extraJos.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("7000");
            } else {
                harga2.setText("");
            }
        });

        minumSerbaBlender.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("7000");
            } else {
                harga2.setText("");
            }
        });

        popIce.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("5000");
            } else {
                harga2.setText("");
            }
        });

        tehEs.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("5000");
            } else {
                harga2.setText("");
            }
        });

        tehPanas.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("3000");
            } else {
                harga2.setText("");
            }
        });

        nutrisari.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("4000");
            } else {
                harga2.setText("");
            }
        });

        kopiHitam.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("5000");
            } else {
                harga2.setText("");
            }
        });

        kopiSusu.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                tehTelurTapai.setSelected(false);
                harga2.setText("5000");
            } else {
                harga2.setText("");
            }
        });

        tehTelurTapai.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                harga2.setText("12000");
            } else {
                harga2.setText("");
            }
        });

        // Harga dan Jumlah untuk makanan
        JLabel labelHarga1 = new JLabel("Harga:");
        labelHarga1.setBounds(20, 220, 50, 20);
        add(labelHarga1);

        harga1 = new JTextField();
        harga1.setBounds(70, 220, 80, 25);
        harga1.setBackground(Color.WHITE);
        add(harga1);

        JLabel labelX1 = new JLabel("X");
        labelX1.setBounds(160, 220, 20, 25);
        add(labelX1);

        jumlah1 = new JTextField();
        jumlah1.setBounds(180, 220, 50, 25);
        jumlah1.setBackground(Color.WHITE);
        add(jumlah1);

        bungkus1 = new JLabel("Bungkus");
        bungkus1.setBounds(240, 220, 60, 25);
        add(bungkus1);

        // Harga dan Jumlah untuk minuman
        JLabel labelHarga2 = new JLabel("Harga:");
        labelHarga2.setBounds(20, 250, 50, 20);
        add(labelHarga2);

        harga2 = new JTextField();
        harga2.setBounds(70, 250, 80, 25);
        harga2.setBackground(Color.WHITE);
        add(harga2);

        JLabel labelX2 = new JLabel("X");
        labelX2.setBounds(160, 250, 20, 25);
        add(labelX2);

        jumlah2 = new JTextField();
        jumlah2.setBounds(180, 250, 50, 25);
        jumlah2.setBackground(Color.WHITE);
        add(jumlah2);

        bungkus2 = new JLabel("Bungkus");
        bungkus2.setBounds(240, 250, 60, 25);
        add(bungkus2);

        // Total
        JLabel labelTotal = new JLabel("Total:");
        labelTotal.setBounds(20, 290, 50, 20);
        add(labelTotal);

        total = new JTextField();
        total.setBounds(70, 290, 150, 25);
        total.setEditable(false);
        total.setBackground(Color.WHITE);
        add(total);

        // Tombol Hapus
        hapus = new JButton("Hapus");
        hapus.setBounds(100, 330, 80, 30);
        add(hapus);

        // Tombol Selesai
        selesai = new JButton("Selesai");
        selesai.setBounds(200, 330, 80, 30);
        add(selesai);

        // Event tombol Hapus
        hapus.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pecelAyam.setSelected(false);
                ayamGeprek.setSelected(false);
                mieNas.setSelected(false);
                nasiGoreng.setSelected(false);
                mieGorengPedas.setSelected(false);
                mieRebus.setSelected(false);
                martabakMie.setSelected(false);
                jusMangga.setSelected(false);
                jusPokat.setSelected(false);
                jusJeruk.setSelected(false);
                tehTelur.setSelected(false);
                fantaSusu.setSelected(false);
                extraJos.setSelected(false);
                minumSerbaBlender.setSelected(false);
                popIce.setSelected(false);
                tehEs.setSelected(false);
                tehPanas.setSelected(false);
                nutrisari.setSelected(false);
                kopiHitam.setSelected(false);
                kopiSusu.setSelected(false);
                tehTelurTapai.setSelected(false);

                harga1.setText("");
                jumlah1.setText("");
                harga2.setText("");
                jumlah2.setText("");
                total.setText("");
            }
        });

        // Event tombol Selesai
        selesai.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (harga1.getText().isEmpty() && !jumlah1.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lengkapi harga untuk item pertama!");
                    return;
                }
                if (harga2.getText().isEmpty() && !jumlah2.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Lengkapi harga untuk item kedua!");
                    return;
                }
                try {
                    int totalHarga = 0;
                    if (!harga1.getText().isEmpty()) {
                        int jumlah1Val = jumlah1.getText().isEmpty() ? 1 : Integer.parseInt(jumlah1.getText());
                        totalHarga += Integer.parseInt(harga1.getText()) * jumlah1Val;
                    }
                    if (!harga2.getText().isEmpty()) {
                        int jumlah2Val = jumlah2.getText().isEmpty() ? 1 : Integer.parseInt(jumlah2.getText());
                        totalHarga += Integer.parseInt(harga2.getText()) * jumlah2Val;
                    }
                    total.setText(String.valueOf(totalHarga));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Masukkan harga dan jumlah dengan benar!");
                }
            }
        });
    }

    public static void main(String[] args) {
        new CafeWahyu().setVisible(true);
    }
}
