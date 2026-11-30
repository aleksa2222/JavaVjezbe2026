
public class Garderoba extends Proizvodi {
	
	private String materijalProizvoda;
	private String sezona;
	
	public Garderoba(String opis_proizvoda, int barkod, String zemlja_proizvodnje, int godina_proizvodnje,
			double uvozna_cijena, String materijalProizvoda, String sezona) {
		super(opis_proizvoda, barkod, zemlja_proizvodnje, godina_proizvodnje, uvozna_cijena);
		this.setMaterijalProizvoda(materijalProizvoda);
		this.setSezona(sezona);
		
	}

	public String getMaterijaProizvoda() {
		return materijalProizvoda;
	}

	public void setMaterijalProizvoda(String materijalProizvoda) {
		this.materijalProizvoda = materijalProizvoda;
	}

	public String getSezona() {
		return sezona;
	}

	public void setSezona(String sezona) {
		this.sezona = sezona;
	}
	
	public void izracunajCijenu() {
		this.setUvozna_cijena(getUvozna_cijena() * 1.05);
	}
	
	
	

}
