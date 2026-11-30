
public class Proizvodi {

		private String opis_proizvoda;
		private int barkod;
		private String zemlja_proizvodnje;
		private int godina_prizvodnje;
		private double uvozna_cijena;
		
		public Proizvodi(String opis_proizvoda, int barkod, String zemlja_proizvodnje, 
				int godina_proizvodnje, double uvozna_cijena) {
			this.opis_proizvoda = opis_proizvoda;
			this.barkod = barkod;
			this.zemlja_proizvodnje = zemlja_proizvodnje;
			this.godina_prizvodnje = godina_proizvodnje;
			this.uvozna_cijena = uvozna_cijena;
			
		}
		

		public String getOpis_proizvoda() {
			return opis_proizvoda;
		}

		public void setOpis_proizvoda(String opis_proizvoda) {
			this.opis_proizvoda = opis_proizvoda;
		}

		public int getBarkod() {
			return barkod;
		}

		public void setBarkod(int barkod) {
			this.barkod = barkod;
		}

		public String getZemlja_proizvodnje() {
			return zemlja_proizvodnje;
		}

		public void setZemlja_proizvodnje(String zemlja_proizvodnje) {
			this.zemlja_proizvodnje = zemlja_proizvodnje;
		}

		public int getGodina_prizvodnje() {
			return godina_prizvodnje;
		}

		public void setGodina_prizvodnje(int godina_prizvodnje) {
			this.godina_prizvodnje = godina_prizvodnje;
		}

		public double getUvozna_cijena() {
			return uvozna_cijena;
		}

		public void setUvozna_cijena(double uvozna_cijena) {
			this.uvozna_cijena = uvozna_cijena;
		}


		public void izracunajCijenu() {
			
		}
		

			@Override
			public String toString() {
				return "Opis proizvoda: " + opis_proizvoda +
	           "\nBarkod: " + barkod +
	           "\nZemlja proizvodnje: " + zemlja_proizvodnje +
	           "\nGodina proizvodnje: " + godina_prizvodnje +
	           "\nUvozna cijena: " + uvozna_cijena + " €";
}

		
}
