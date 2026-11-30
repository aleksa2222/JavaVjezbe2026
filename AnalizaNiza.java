public class AnalizaNiza {

    private int[] niz;

    public AnalizaNiza(int[] noviNiz) {
        this.niz = noviNiz;
    }

    public double prosjekParniPozitivni() {
        double suma = 0;
        int brojac = 0;

        for (int i = 0; i < this.niz.length; i++) {
            if (this.niz[i] > 0 && this.niz[i] % 2 == 0) {
                suma = suma + this.niz[i];
                brojac++;
            }
        }

        if (brojac == 0) {
            return 0;
        }

        return suma / brojac;
    }

    public static void main(String[] args) {

        int duzinaNiza = 10;
        int noviNiz[] = new int[duzinaNiza];

        for (int i = 0; i < 10; i++) {
            noviNiz[i] = 0;
        }

        AnalizaNiza niz2 = new AnalizaNiza(noviNiz);

        System.out.println(niz2.prosjekParniPozitivni());
    }
}