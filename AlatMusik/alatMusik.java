package AlatMusik;

public class alatMusik {
	private String nama;
	private String bahanUtama;
	
	public alatMusik(String nama, String bahanUtama) {
		this.nama = nama;
		this.bahanUtama = bahanUtama;
	}
	
	public void mainkanNada(String nada) {
		System.out.println(this.getNama() + " memainkan nada " + nada + " ");
	}
	
	public String getNama() {
		return nama;
	}
	
	public void setNama(String nama) {
		this.nama = nama;
	}
	
	public String getbahanUtama() {
		return bahanUtama;
	}
	
	public void setBahanUtama(String bahanUtama) {
		this.bahanUtama = bahanUtama;
	}
}  