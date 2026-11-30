import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Konverter extends JFrame implements ActionListener {

    private final JTextField eurField = new JTextField(12);
    private final JTextField usdField = new JTextField(12);
    private final JTextField gbpField = new JTextField(12);

    // npr. "EUR_USD" -> 1.17
    private final Map<String, Double> rates = new HashMap<>();

    public Konverter() {
        super("Konverter valuta");

        if (!ucitajKurseve("rates.json")) {
            System.exit(1);
        }

        setLayout(new GridLayout(3, 2, 8, 8));
        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(new JLabel("EUR"));
        add(eurField);
        add(new JLabel("USD"));
        add(usdField);
        add(new JLabel("GBP"));
        add(gbpField);

        // Jedan listener na sva tri polja
        eurField.addActionListener(this);
        usdField.addActionListener(this);
        gbpField.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    /** Ručno parsiranje JSON-a: samo replace(), split(), trim(), parseDouble(). */
    private boolean ucitajKurseve(String putanja) {
        try {
            String sadrzaj = new String(Files.readAllBytes(Paths.get(putanja)));

            sadrzaj = sadrzaj.replace("{", "")
                             .replace("}", "")
                             .replace("\"", "")
                             .replace("\n", "")
                             .replace("\r", "")
                             .trim();

            String[] parovi = sadrzaj.split(",");
            for (String par : parovi) {
                if (par.trim().isEmpty()) continue;
                String[] kv = par.split(":");
                String kljuc = kv[0].trim();
                double vrijednost = Double.parseDouble(kv[1].trim());
                rates.put(kljuc, vrijednost);
            }
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Greška pri učitavanju rates.json: " + e.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /** Kurs iz valute 'from' u valutu 'to' (koristi i inverzni kurs ako treba). */
    private double kurs(String from, String to) {
        if (from.equals(to)) return 1.0;
        Double direktan = rates.get(from + "_" + to);
        if (direktan != null) return direktan;
        Double obrnut = rates.get(to + "_" + from);
        if (obrnut != null) return 1.0 / obrnut;
        throw new IllegalStateException("Nema kursa za " + from + " -> " + to);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object izvor = e.getSource();

        String valuta;
        JTextField polje;
        if (izvor == eurField) {
            valuta = "EUR"; polje = eurField;
        } else if (izvor == usdField) {
            valuta = "USD"; polje = usdField;
        } else {
            valuta = "GBP"; polje = gbpField;
        }

        try {
            String tekst = polje.getText().trim().replace(",", ".");
            double iznos = Double.parseDouble(tekst);

            if (!valuta.equals("EUR")) eurField.setText(format(iznos * kurs(valuta, "EUR")));
            if (!valuta.equals("USD")) usdField.setText(format(iznos * kurs(valuta, "USD")));
            if (!valuta.equals("GBP")) gbpField.setText(format(iznos * kurs(valuta, "GBP")));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Neispravan unos! Unesite broj (npr. 100 ili 12.5).",
                    "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String format(double v) {
        return String.format(java.util.Locale.US, "%.2f", v);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Konverter().setVisible(true));
    }
}
