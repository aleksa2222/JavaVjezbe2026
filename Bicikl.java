
public class Bicikl extends Vozilo implements Ekonomican {

	private static final float FAKTOR_BRZINE = 0.5f;
	
	
	public Bicikl(int id, int maxBrzina) {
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
