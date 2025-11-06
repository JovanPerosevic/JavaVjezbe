//ako je ekran veci od 6inca + 3%
public class Telefon {

	private String operativni_sistem;
	private int velicina_ekrana;
	private String sifra_proizvoda;
	
	public Telefon(String operativni_sistem, int velicina_ekrana, String sifra_proizvoda) {
		super();
		this.operativni_sistem = operativni_sistem;
		this.velicina_ekrana = velicina_ekrana;
		this.sifra_proizvoda = sifra_proizvoda;
	}

	private String getOperativni_sistem() {
		return operativni_sistem;
	}

	private void setOperativni_sistem(String operativni_sistem) {
		this.operativni_sistem = operativni_sistem;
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

	public Telefon extends EProizvod(String opis_proizvoda, int sifre_proivoda,int uvozna_cijena, int Cijena); {
		Cijena = 100;
		if(Velicina_ekrana > 6) {
		Cijena = (int) (Cijena * 0.03);
 
	}
	@Override
	public String toString() {
		return "Telefon [operativni_sistem=" + operativni_sistem + ", velicina_ekrana=" + velicina_ekrana
				+ ", sifra_proizvoda=" + sifra_proizvoda +  "]";
	}
	
	}


