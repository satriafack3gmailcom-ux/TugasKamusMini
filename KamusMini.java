import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.HashMap;

/**
 * Kamus Mini (Inggris -> Indonesia)
 * Aplikasi GUI Java (Swing) yang memakai java.util.HashMap sebagai penyimpan kosakata.
 */
public class KamusMini {

    // ------------------------------------------------------------------
    // Exception khusus: dilempar jika kata tidak ditemukan (get(k) == null)
    // ------------------------------------------------------------------
    static class KataTidakDitemukanException extends Exception {
        KataTidakDitemukanException(String pesan) {
            super(pesan);
        }
    }

    // ------------------------------------------------------------------
    // Data kamus: HashMap<Inggris, Indonesia>
    // ------------------------------------------------------------------
    static final HashMap<String, String> kamus = new HashMap<>();

    static {
        String[][] data = {
                // benda & tempat
                {"apple", "apel"}, {"book", "buku"}, {"computer", "komputer"}, {"house", "rumah"},
                {"car", "mobil"}, {"bicycle", "sepeda"}, {"school", "sekolah"}, {"table", "meja"},
                {"chair", "kursi"}, {"door", "pintu"}, {"window", "jendela"}, {"room", "kamar"},
                {"kitchen", "dapur"}, {"bed", "tempat tidur"}, {"street", "jalan"}, {"city", "kota"},
                {"village", "desa"}, {"country", "negara"}, {"phone", "telepon"}, {"money", "uang"},
                // orang & keluarga
                {"teacher", "guru"}, {"student", "siswa"}, {"friend", "teman"}, {"family", "keluarga"},
                {"mother", "ibu"}, {"father", "ayah"}, {"brother", "saudara laki-laki"},
                {"sister", "saudara perempuan"}, {"child", "anak"}, {"man", "laki-laki"},
                {"woman", "perempuan"}, {"baby", "bayi"},
                // hewan
                {"dog", "anjing"}, {"cat", "kucing"}, {"bird", "burung"}, {"fish", "ikan"},
                {"horse", "kuda"}, {"cow", "sapi"}, {"chicken", "ayam"}, {"rabbit", "kelinci"},
                // makanan & minuman
                {"water", "air"}, {"food", "makanan"}, {"rice", "nasi"}, {"bread", "roti"},
                {"milk", "susu"}, {"egg", "telur"}, {"meat", "daging"}, {"vegetable", "sayur"},
                {"fruit", "buah"}, {"coffee", "kopi"}, {"tea", "teh"}, {"sugar", "gula"}, {"salt", "garam"},
                // alam
                {"fire", "api"}, {"tree", "pohon"}, {"sea", "laut"}, {"river", "sungai"},
                {"mountain", "gunung"}, {"forest", "hutan"}, {"beach", "pantai"}, {"sun", "matahari"},
                {"moon", "bulan"}, {"star", "bintang"}, {"sky", "langit"}, {"rain", "hujan"},
                {"wind", "angin"}, {"cloud", "awan"}, {"earth", "bumi"}, {"flower", "bunga"},
                {"grass", "rumput"}, {"stone", "batu"}, {"sand", "pasir"},
                // warna
                {"red", "merah"}, {"blue", "biru"}, {"green", "hijau"}, {"yellow", "kuning"},
                {"black", "hitam"}, {"white", "putih"},
                // kata sifat
                {"big", "besar"}, {"small", "kecil"}, {"long", "panjang"}, {"short", "pendek"},
                {"hot", "panas"}, {"cold", "dingin"}, {"new", "baru"}, {"old", "lama"},
                {"good", "baik"}, {"bad", "buruk"}, {"beautiful", "cantik"}, {"happy", "senang"},
                {"sad", "sedih"}, {"fast", "cepat"}, {"slow", "lambat"}, {"easy", "mudah"},
                {"difficult", "sulit"},
                // kata kerja
                {"run", "berlari"}, {"walk", "berjalan"}, {"eat", "makan"}, {"drink", "minum"},
                {"sleep", "tidur"}, {"read", "membaca"}, {"write", "menulis"}, {"speak", "berbicara"},
                {"listen", "mendengarkan"}, {"see", "melihat"}, {"learn", "belajar"},
                {"teach", "mengajar"}, {"work", "bekerja"}, {"play", "bermain"}, {"buy", "membeli"},
                {"sell", "menjual"}, {"open", "membuka"}, {"close", "menutup"}, {"love", "cinta"},
                {"hate", "benci"},
                // waktu & lain-lain
                {"time", "waktu"}, {"day", "hari"}, {"night", "malam"}, {"morning", "pagi"},
                {"week", "minggu"}, {"month", "bulan"}, {"year", "tahun"}, {"language", "bahasa"},
                {"number", "angka"}, {"hello", "halo"}, {"thanks", "terima kasih"}
        };
        for (String[] pasangan : data) {
            kamus.put(pasangan[0], pasangan[1]);
        }
    }

    /** Mencari arti kata. Melempar exception jika hasil get(k) adalah null. */
    static String terjemahkan(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata.trim().toLowerCase());
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    // ------------------------------------------------------------------
    // Tampilan GUI
    // ------------------------------------------------------------------
    static class KamusPanel extends JPanel {
        final JTextField txtKata = new JTextField(14);
        final JTextField txtHasil = new JTextField(14);
        final JLabel lblStatus = new JLabel(" ", SwingConstants.CENTER);
        final JButton btnTerjemah = new JButton("Terjemahkan");

        KamusPanel() {
            setBackground(new Color(0xC3CAD8));
            setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));
            setLayout(new GridBagLayout());
            GridBagConstraints c = new GridBagConstraints();
            c.insets = new Insets(8, 5, 8, 5);

            JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
            judul.setFont(new Font("SansSerif", Font.PLAIN, 24));
            c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL;
            c.insets = new Insets(0, 5, 20, 5);
            add(judul, c);

            c.gridwidth = 1; c.insets = new Insets(8, 5, 8, 5);
            c.gridy = 1; c.gridx = 0; c.weightx = 0;
            add(buatLabel("Kata"), c);
            c.gridx = 1; c.weightx = 1;
            txtKata.setFont(new Font("SansSerif", Font.PLAIN, 14));
            add(txtKata, c);

            c.gridy = 2; c.gridx = 0; c.weightx = 0;
            add(buatLabel("Terjemahan"), c);
            c.gridx = 1; c.weightx = 1;
            txtHasil.setEditable(false);
            txtHasil.setFont(new Font("SansSerif", Font.PLAIN, 14));
            add(txtHasil, c);

            c.gridy = 3; c.gridx = 1; c.weightx = 0; c.fill = GridBagConstraints.NONE;
            c.anchor = GridBagConstraints.WEST;
            add(btnTerjemah, c);

            lblStatus.setFont(new Font("SansSerif", Font.BOLD, 12));
            c.gridy = 4; c.gridx = 0; c.gridwidth = 2; c.fill = GridBagConstraints.HORIZONTAL;
            c.insets = new Insets(12, 5, 5, 5);
            add(lblStatus, c);

            JLabel footer = new JLabel("Copyright by UMM 2026", SwingConstants.CENTER);
            footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
            c.gridy = 5; c.weighty = 1; c.anchor = GridBagConstraints.SOUTH;
            add(footer, c);

            // tombol diklik ATAU tekan Enter di kolom Kata
            btnTerjemah.addActionListener(e -> aksiTerjemahkan());
            txtKata.addActionListener(e -> aksiTerjemahkan());
        }

        private JLabel buatLabel(String teks) {
            JLabel l = new JLabel(teks);
            l.setFont(new Font("SansSerif", Font.PLAIN, 15));
            return l;
        }

        void aksiTerjemahkan() {
            String kata = txtKata.getText();
            if (kata.trim().isEmpty()) {
                txtHasil.setText("");
                tampilkanPeringatan("Masukkan kata terlebih dahulu");
                return;
            }
            try {
                String arti = terjemahkan(kata);
                txtHasil.setText(arti);
                lblStatus.setForeground(new Color(0x1B5E20));
                lblStatus.setText("Kata ditemukan");
            } catch (KataTidakDitemukanException ex) {
                txtHasil.setText("");
                tampilkanPeringatan(ex.getMessage());
            }
        }

        private void tampilkanPeringatan(String pesan) {
            lblStatus.setForeground(new Color(0xB71C1C));
            lblStatus.setText(pesan);
            if (!GraphicsEnvironment.isHeadless()) {
                JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Kamus Mini");
            frame.setContentPane(new KamusPanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(380, 400);
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}