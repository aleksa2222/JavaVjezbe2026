
public class HemijskiProizvodi extends Proizvodi {
	
	private float temperaturaSkladistenja;
	private boolean zapaljivo;
	
	
	
	public HemijskiProizvodi(String opis_proizvoda, int barkod, String zemlja_proizvodnje, int godina_proizvodnje,
			double uvozna_cijena, float temperaturaSkladistenja, boolean zapaljivo) {
		super(opis_proizvoda, barkod, zemlja_proizvodnje, godina_proizvodnje, uvozna_cijena);
		this.temperaturaSkladistenja = temperaturaSkladistenja;
		this.zapaljivo = zapaljivo;
	
	}
	
	
	public float getTemperaturaSkladistenja() {
		return temperaturaSkladistenja;
	}
	public void setTemperaturaSkladistenja(float temperaturaSkladistenja) {
		this.temperaturaSkladistenja = temperaturaSkladistenja;
	}
	public boolean isZapaljivo() {
		return zapaljivo;
	}
	public void setZapaljivo(boolean zapaljivo) {
		this.zapaljivo = zapaljivo;
	}
	
	public void izracunajCijenu() {
		if(this.zapaljivo) {
			this.setUvozna_cijena(getUvozna_cijena()* 1.125);
		}else {
			this.setUvozna_cijena(getUvozna_cijena() * 1.1);
		}
	}
	

}
