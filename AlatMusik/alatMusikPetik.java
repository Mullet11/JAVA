package AlatMusik;

public class alatMusikPetik extends alatMusik {
	private int jumlahSenar;
	
	public alatMusikPetik(String nama, String bahanUtama, int jumlahSenar) {
		super(nama, bahanUtama);
		this.jumlahSenar = jumlahSenar;
	}
	
	public void petikSenar() {
		System.out.println("Jrengg! senar " + getNama() + " dipetik menghasilkan suara merdu");
	}
	
	public void mainkanNada(String nada) {
		System.out.print(getNama() + " (" + jumlahSenar + " senar): ");
		petikSenar();
	}
	
	public int getJumlahSenar() {
		return jumlahSenar;
	}
	
	public void setJumlahSenar(int jumlahSenar) {
		this.jumlahSenar = jumlahSenar;
	}
}