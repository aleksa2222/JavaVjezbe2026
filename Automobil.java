
public class Automobil extends Vozilo {

	
	
	public Automobil(int id, int maxBrzina) {
		super(id, maxBrzina);
	}
	
	@Override
	public double potrosnjaPoKm() {
		return 0.0;
	}
	
	@Override
	public double izracunajVrijemeDostave(double udaljenost) {
		return udaljenost/getMaxBrzina();
	}

}
