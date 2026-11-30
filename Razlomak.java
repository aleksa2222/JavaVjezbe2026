
public class Razlomak {
	private int im;
	private int br;
	
	public Razlomak(){
		this(0,1);
	}
	public Razlomak(int br, int im) {
		super();
		this.setBr(br);
		this.setIm(im);;
	}
	
	public int getIm() {
		return im;
	}
	
	public void setIm(int im) {
		this.im = im;
	}
	
	public int getBr() {
		return br;
	}
	
	public void setBr(int br) {
		this.br = br;
	}
	@Override
	public String toString() {
		if(this.getBr() >= 0 && this.getIm() >= 0) {
			return String.format("%d/%d", this.getBr(), this.getIm());
		}
		
		if(this.getBr() <= 0 && this.getIm() >= 0) {
			return String.format("%d/%d", this.getBr(), this.getIm());
		}
		
		if(this.getBr() >= 0 && this.getIm() < 0) {
			return String.format("%d/%d", this.getBr(), -this.getIm());
		}
		
		
		return String.format("%d/%d", -this.getBr(), -this.getIm());
		
	}
	
	public void skrati() {
	    for (int i = 2; i <= Math.min(Math.abs(this.getBr()), Math.abs(this.getIm())); i++) {
	    	while(this.getBr() % i == 0 && this.getIm() % i == 0) {
	    		this.im /= i;
	    		this.br /= i;
	    	}
	    }
	}
	
	public static Razlomak saberi(Razlomak a, Razlomak b) {
		Razlomak r = new Razlomak(a.getBr() * b.getIm() + a.getIm() * b.getBr(), br);
	}
	
	
}
