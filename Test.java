import java.time.LocalDate;
import java.util.ArrayList;
public class Test {
	
	    public static void main(String[] args) {

	       
	        Hrana h = new Hrana("Mlijeko",12345,"Srbija",2025,2.0,60,  LocalDate.now().plusMonths(3));
	        Garderoba g = new Garderoba("Majica",23456, "Italija",2026,20.0,"Pamuk","Ljeto");
	        HemijskiProizvodi hp = new HemijskiProizvodi("Sredstvo za ciscenje",34567,"Njemacka",2025,10.0,15.0f,true);

	        
	        ArrayList<Proizvodi> listaProizvoda = new ArrayList<>();

	        listaProizvoda.add(h);
	        listaProizvoda.add(g);
	        listaProizvoda.add(hp);

	        
	        for (Proizvodi p : listaProizvoda) {
	            p.izracunajCijenu();
	            System.out.println(p);
	            System.out.println("-------------------------");
	        }
	       
	    
	}

}
