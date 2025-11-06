//+10% ako je veci od 65 inca
public class TV {

	private int velicina_ekrana;
	private String sifra_proizvoda;
	
	public TV(int velicina_ekrana, String sifra_proizvoda) {
		super();
		this.velicina_ekrana = velicina_ekrana;
		this.sifra_proizvoda = sifra_proizvoda;
	}

	private int getVelicina_ekrana() {
		return velicina_ekrana;
	}

	private void setVelicina_ekrana(int velicina_ekrana) {
		this.velicina_ekrana = velicina_ekrana;
	}

	private String getSifra_proizvoda() {
		return sifra_proizvoda;
	}

	private void setSifra_proizvoda(String sifra_proizvoda) {
		this.sifra_proizvoda = sifra_proizvoda;
	}

	@Override
	public String toString() {
		return "TV [velicina_ekrana=" + velicina_ekrana + ", sifra_proizvoda=" + sifra_proizvoda + "]";
	}
		
	

	}


