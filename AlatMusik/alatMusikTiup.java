package AlatMusik;

public class alatMusikTiup extends alatMusik{
	private String jenisKatup;
	
	public alatMusikTiup(String nama, String bahanUtama, String jenisKatup) {
		super(nama, bahanUtama);
		this.jenisKatup = jenisKatup;
	}
	
	public void tiup() {
		System.out.println("Suuut! udara ditiupkan ke dalam " + getNama() + ".");
	}
	
	public void mainkanNada(String nada) {
		System.out.print(getNama() + " (katup: " + jenisKatup + "): ");
		tiup();
	}
	
	public String getJenisKatup() {
		return jenisKatup;
	}
	
	public void setJenisKatup(String jenisKatup) {
		this.jenisKatup = jenisKatup;
	}
}
