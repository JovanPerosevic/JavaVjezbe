
public class Racunar {
//+*0.05
	private String procesor;
	private int memorija;
	private String sifra_proizvoda;
	
	public Racunar(String procesor, int memorija, String sifra_proizvoda) {
		super();
		this.procesor = procesor;
		this.memorija = memorija;
		this.sifra_proizvoda = sifra_proizvoda;
	}

	private String getProcesor() {
		return procesor;
	}

	private void setProcesor(String procesor) {
		this.procesor = procesor;
	}

	private int getMemorija() {
		return memorija;
	}

	private void setMemorija(int memorija) {
		this.memorija = memorija;
	}

	private String getSifra_proizvoda() {
		return sifra_proizvoda;
	}

	private void setSifra_proizvoda(String sifra_proizvoda) {
		this.sifra_proizvoda = sifra_proizvoda;
	}

	@Override
	public String toString() {
		return "Racunar [procesor=" + procesor + ", memorija=" + memorija + ", sifra_proizvoda=" + sifra_proizvoda
				+ "]";
	}
	
	
}
