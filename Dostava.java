
import java.util.ArrayList;
import java.util.Random;

public class Dostava {

    public static void main(String[] args) {

        ArrayList<Vozilo> vozila = new ArrayList<Vozilo>();

        vozila.add(new Bicikl(0, 10));
        vozila.add(new Bicikl(1, 12));
        vozila.add(new Motor(2, 15));
        vozila.add(new Motor(3, 17));
        vozila.add(new Automobil(4, 25));
        vozila.add(new Automobil(5, 30));

        Random random = new Random();

        for (Vozilo x : vozila) {

            double udaljenost = 10.0 + random.nextDouble();

            x.info();

            System.out.println("Vrijeme dostave: "
                    + Math.round(x.izracunajVrijemeDostave(udaljenost)));

            if (x instanceof Ekonomican e) {
                System.out.println(
                    "Vozilo je ekonomicno, a potrosnja je: "
                    + e.potrosnjaPoKm()
                );
            }

            System.out.println();
        }
    }
}
