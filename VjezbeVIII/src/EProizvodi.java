
	public class EProizvodi {
	
	private String opis_proizvoda;
	private int sifre_proivoda;
	private int uvozna_cijena;
	private int Cijena;
	
	public EProizvodi(String opis_proizvoda, int sifre_proivoda, int uvozna_cijena, int cijena) {
		super();
		this.opis_proizvoda = opis_proizvoda;
		this.sifre_proivoda = sifre_proivoda;
		this.uvozna_cijena = uvozna_cijena;
		Cijena = cijena;
	}

	private String getOpis_proizvoda(){return opis_proizvoda;}
	private void setOpis_proizvoda(String opis_proizvoda){this.opis_proizvoda = opis_proizvoda;}

	private int getSifre_proivoda(){return sifre_proivoda;}
	private void setSifre_proivoda(int sifre_proivoda){this.sifre_proivoda = sifre_proivoda;}

	private int getUvozna_cijena() {return uvozna_cijena;}
	private void setUvozna_cijena(int uvozna_cijena) {this.uvozna_cijena = uvozna_cijena;}

	private int getCijena() {return Cijena;}
	private void setCijena(int cijena) {Cijena = cijena;}
	
	

	@Override
	public String toString() {
		return "EProizvodi [opis_proizvoda=" + opis_proizvoda + ", sifre_proivoda=" + sifre_proivoda
				+ ", uvozna_cijena=" + uvozna_cijena + ", Cijena=" + Cijena + "]";
	}
	
	
		
	}