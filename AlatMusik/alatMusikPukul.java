package AlatMusik;

public class alatMusikPukul extends alatMusik{
	private String caraMemukul;
	
	public alatMusikPukul(String nama, String bahanUtama, String caraMemukul) {
		super(nama, bahanUtama);
		this.caraMemukul = caraMemukul;
	}
	
	public void pukul() {
		System.out.println("Dummm! permukaan " + getNama() + " dipukul dengan " + caraMemukul + ".");
	}
	
	public void mainkanNada(String nada) {
		System.out.print(getNama() + " (Cara: " + caraMemukul + "): ");
		pukul();
	}
	
	public String getCaraMemukul() {
		return caraMemukul;
	}
	
	public void setCaraMemukul(String caraMemukul) {
		this.caraMemukul = caraMemukul;
	}
}
