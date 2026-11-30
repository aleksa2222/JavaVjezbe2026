
import java.util.Scanner;

public class DrugiZadatak {

    public static boolean jePalindrom(String s) {
    	
    	s = s.replace(" ", "");
    	s = s.toLowerCase();
        String original = s;
        String obrnuti = new StringBuilder(s).reverse().toString();
        
        

        if (obrnuti.equals(original)) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite recenicu:");

        String recenica = sc.nextLine().trim();

        System.out.println("Recenica je palindrom: " + jePalindrom(recenica));

        sc.close();
    }
}
