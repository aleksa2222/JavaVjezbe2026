
public abstract class Vozilo {
	
	private int id;
	private int maxBrzina;
	
	public Vozilo(int id, int maxBrzina) {
		this.id = id;
		this.maxBrzina = maxBrzina;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getMaxBrzina() {
		return maxBrzina;
	}
	public void setMaxBrzina(int maxBrzina) {
		this.maxBrzina = maxBrzina;
	}

	
	public void info() {
		System.out.println("Vozilo [id=" + id + ", maxBrzina=" + maxBrzina + "]");
	}
	
	public abstract double izracunajVrijemeDostave(double udaljenost);

	public double potrosnjaPoKm() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
}
