import java.time.LocalDate;

public class Hrana extends Proizvodi{
	
	private int brojKalorija;
	private LocalDate rokUpotrebe;
	
	public Hrana(String opis_proizvoda, int barkod, String zemlja_proizvodnje, int godina_proizvodnje,
			double uvozna_cijena, int brojKalorija, LocalDate rokUpotrebe) {
		super(opis_proizvoda, barkod, zemlja_proizvodnje, godina_proizvodnje, uvozna_cijena);
		 this.setBrojKalorija(brojKalorija);
		 this.setRokUpotrebe(rokUpotrebe);
	}

	public int getBrojKalorija() {
		return brojKalorija;
	}

	public void setBrojKalorija(int brojKalorija) {
		this.brojKalorija = brojKalorija;
	}

	public LocalDate getRokUpotrebe() {
		return rokUpotrebe;
	}

	public void setRokUpotrebe(LocalDate rokUpotrebe) {
		this.rokUpotrebe = rokUpotrebe;
	}
	
	public void izracunajCijenu() {
	    LocalDate danas = LocalDate.now();

	    if (!rokUpotrebe.isBefore(danas) &&
	        rokUpotrebe.isBefore(danas.plusMonths(6))) {
	    	this.setUvozna_cijena(getUvozna_cijena() * 1.05);
	    }else {
	    	this.setUvozna_cijena(getUvozna_cijena() * 1.10);
	    }
	}
	
	
	

}
