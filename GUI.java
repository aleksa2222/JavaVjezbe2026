import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.io.IOException;
import java.nio.file.*;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;

public class GUI {
    private final JTextField ime = new JTextField("Harry Potter");
    private final JTextField hp = new JTextField("90");
    private final JTextField x = new JTextField("12");
    private final JTextField y = new JTextField("0");
    private final JComboBox<String> kolajder = new JComboBox<>(
            new String[]{"Pravougaonik 40 × 24", "Kvadrat 32 × 32"});
    private final JTextArea rezultat = new JTextArea(16, 40);
    private final JButton sacuvaj = new JButton("Sačuvaj");
    
    // Odavde Swing pokreće prozor.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI().otvoriProzor());
    }

    private void otvoriProzor() {
        JFrame prozor = new JFrame("Podešavanje igre");
        prozor.setContentPane(napraviPanel());
        prozor.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        prozor.pack();
        prozor.setLocationRelativeTo(null);
        prozor.setVisible(true);
    }
    
    // Forma i dugmad idu levo, a rezultat desno.
    private JPanel napraviPanel() { 
        JPanel forma = new JPanel(new GridLayout(0, 2, 6, 6));
        forma.setBorder(BorderFactory.createTitledBorder("Igrač"));
        dodajPolje(forma, "Ime", ime);
        dodajPolje(forma, "Početni HP (0–100)", hp);
        dodajPolje(forma, "X pozicija", x);
        dodajPolje(forma, "Y pozicija", y);
        dodajPolje(forma, "Kolajder", kolajder);

        JButton pokreni = new JButton("Pokreni igru");
        pokreni.addActionListener(e -> prikaziPodatke()); // Klik pokreće novu partiju.
        sacuvaj.setEnabled(false);
        sacuvaj.addActionListener(e -> sacuvajRezultat());
        JPanel dugmad = new JPanel(new GridLayout(2, 1, 0, 4));
        dugmad.add(pokreni);
        dugmad.add(sacuvaj);
        JPanel levo = new JPanel(new BorderLayout());
        levo.add(forma, BorderLayout.NORTH);
        levo.add(dugmad, BorderLayout.SOUTH);

        rezultat.setEditable(false);
        JScrollPane skrol = new JScrollPane(rezultat);
        skrol.setBorder(BorderFactory.createTitledBorder("Rezultat"));
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(levo, BorderLayout.WEST);
        panel.add(skrol, BorderLayout.CENTER);
        return panel;
    }

    private void dodajPolje(JPanel forma, String naziv, JComponent polje) {
        forma.add(new JLabel(naziv));
        forma.add(polje);
    }

    private void prikaziPodatke() {
        sacuvaj.setEnabled(false);
        try {
            String naziv = ime.getText().trim();
            int zdravlje = Integer.parseInt(hp.getText().trim()); // Tekst iz polja pretvaramo u broj.
            int pozicijaX = Integer.parseInt(x.getText().trim());
            int pozicijaY = Integer.parseInt(y.getText().trim());
            if (naziv.isEmpty() || zdravlje < 0 || zdravlje > 100) {
                rezultat.setText("Unesi ime i početni HP između 0 i 100.");
                return;
            }
            Game igra = new Game(zdravlje, pozicijaX, pozicijaY, kolajder.getSelectedIndex() == 1);
            igra.obradiNeprijatelje(ucitajNeprijatelje()); // Game računa štetu, a forma prikazuje ishod.
            String ishod = igra.ishod(naziv);
            String igrac = "Početni HP: " + zdravlje + "\nPreostali HP: " + igra.hp
                    + "\nPozicija: (" + pozicijaX + ", " + pozicijaY + ")"
                    + "\nKolajder: " + kolajder.getSelectedItem();
            rezultat.setText(ishod + "\n" + igrac + "\n\nNeprijatelji:\n" + igra.spisak);
            rezultat.setCaretPosition(0);
            sacuvaj.setEnabled(true);
            JOptionPane.showMessageDialog(rezultat, ishod, "Kraj igre", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            rezultat.setText("HP, X i Y moraju biti celi brojevi.");
        } catch (IOException e) {
            rezultat.setText("Greška pri radu sa enemies.txt: " + e.getMessage());
        }
    }

    private void sacuvajRezultat() { // U fajl upisujemo isti tekst koji je na ekranu.
        try {
            Files.write(Paths.get("rezultat.txt"), rezultat.getText().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            JOptionPane.showMessageDialog(rezultat, "Podaci su sačuvani u rezultat.txt.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(rezultat, "Čuvanje nije uspelo: " + e.getMessage());
        }
    }

    private List<String> ucitajNeprijatelje() throws IOException {
        Path fajl = Paths.get("enemies.txt");
        if (Files.notExists(fajl)) { // Ako fajl nedostaje, pravimo primer sa šest neprijatelja.
            Files.write(fajl, Arrays.asList(
                    "tip,klasa,damage,health,x,y,oblik,dimenzije",
                    "Goblin,melee,20,60,12,5,square,32,32",
                    "Goblin King,boss,25,90,15,7,square,32,32",
                    "Orc,melee,30,80,100,100,rectangle,40,24",
                    "Orc Shaman,boss,33,70,18,4,square,16,16",
                    "Skeleton Archer,melee,15,50,10,6,rectangle,24,40",
                    "Lich Lord,boss,40,100,200,150,square,18,18"), StandardOpenOption.CREATE_NEW);
        }

        return Files.readAllLines(fajl);
    }

    static class Game {
        int hp;
        final Rectangle igrac; // Kolajder je površina koju igrač zauzima.
        final StringBuilder spisak = new StringBuilder();

        Game(int hp, int x, int y, boolean kvadrat) {
            this.hp = hp;
            igrac = kvadrat ? new Rectangle(x, y, 32, 32) : new Rectangle(x, y, 40, 24);
        }

        void obradiNeprijatelje(List<String> redovi) throws IOException {
            // Red 0 je zaglavlje. Svaki sledeći red opisuje jednog neprijatelja.
            for (int i = 1; i < redovi.size(); i++) {
                String red = redovi.get(i).trim();
                if (red.isEmpty()) continue;
                String[] p = red.split("\\s*,\\s*", -1);
                if (p.length != 9) throw new IOException("Očekuje se 9 podataka u redu " + (i + 1));
                try {
                    int steta = Integer.parseInt(p[2]);
                    int x = Integer.parseInt(p[4]), y = Integer.parseInt(p[5]);
                    int sirina = Integer.parseInt(p[7]), visina = Integer.parseInt(p[8]);
                    if (steta < 0 || steta > 100 || sirina <= 0 || visina <= 0)
                        throw new IOException("Neispravna šteta ili dimenzije u redu " + (i + 1));
                    spisak.append(p[0]);
                    if (igrac.intersects(new Rectangle(x, y, sirina, visina))) { // Preklapanje znači sudar.
                        if (p[1].equals("boss")) steta *= 2; // Boss nanosi dvostruku štetu.
                        hp = Math.max(0, hp - steta); // Posle udarca HP može pasti najniže na 0.
                        spisak.append(" (sudar, šteta: ").append(steta).append(")");
                    }
                    spisak.append('\n');
                } catch (NumberFormatException e) {
                    throw new IOException("Neispravan broj u redu " + (i + 1), e);
                }
            }
        }

        String ishod(String ime) { // Posle svih sudara igrač preživljava ako mu je ostao bar 1 HP.
            if (hp == 0) return "Igrač " + ime + " je poražen!";
            return "Igrač " + ime + " je preživeo sa " + hp + " HP!";
        }
    }
}
