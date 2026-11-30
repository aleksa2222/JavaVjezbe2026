import java.util.Scanner;
import java.util.Random;
public class ZadatakNiz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Random r2 = new Random();
		
		System.out.println("Unesite duzinu niza");
		int duzina = sc.nextInt();
		float[] niz = new float[duzina];
		
		for(int i = 0; i < niz.length; i++) {
			niz[i] = r2.nextInt(100);
			System.out.println(niz[i]);
		}
		
		for(int i = 0; i < duzina; i++) {
			if(niz[i] % 2 == 0) {
				niz[i] *= -1; 
			}else {
				niz[i] = 1 / niz[i];
			}
		}
		for(int i = 0; i < niz.length; i++) {
			System.out.println(niz[i]);
		}
		
	}

}  
