import java.util.Scanner;
public class TreciZadatak {
	
	public static int BrojTransakcije(String ulaz) {
		
		String [] rijeci = ulaz.split(" ");
		int suma = 0;
		for( int = 0; i < rijeci.length; i++) {
			if(rijeci[i].charAt(0) == '5') {
				String vrijednost = rijeci[i].substring(1);
				suma += Integer.parseInt(vrijednost);
			}else {
				String vrijednost = rijeci[i].substring(1);
				suma -= Integer.parseInt(vrijednost);
			}
			
			return suma;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
System.out.println("Unesite recenicu:");
		
		String recenica = sc.nextLine().trim();
		
		System.out.println(BrojTransakcije(recenica));
		
		
		
		
		
		sc.close();
	}

}
