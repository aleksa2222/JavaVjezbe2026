import java.util.Scanner;
public class PrviZadatak {
	
	public static int brojRijeci(String s) {
		String rijeci[] = s.split(" ");
		return rijeci.length;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Unesite recenicu:");
		
		String recenica = sc.nextLine().trim();
		
		System.out.println(brojRijeci(recenica));
		
		sc.close();
	}

}

