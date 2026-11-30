
public class Motor extends Vozilo implements Ekonomican {
	
	
	public Motor(int id, int maxBrzina) {
		super(id, maxBrzina);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double potrosnjaPoKm() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public double izracunajVrijemeDostave(double udaljenost) {
		// TODO Auto-generated method stub
		return udaljenost/getMaxBrzina();
	}

}
