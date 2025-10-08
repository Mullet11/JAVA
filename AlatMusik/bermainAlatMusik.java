package AlatMusik;

public class bermainAlatMusik {

	public static void main(String[] args) {
		System.out.println("Selamat Datang di musik akustik"+ " Dunia Maya");
		
		alatMusikPetik gitar = new alatMusikPetik("Gitar Akustik", "Kayu Mahoni", 6);
		alatMusikTiup trompet = new alatMusikTiup("Trompet", "Kuningan", "Piston");
		alatMusikPukul cajon = new alatMusikPukul("Cajon", "kayu Lapis", "Tangan");
		alatMusikPukul xylophone = new alatMusikPukul("xylophone", "batang kayu", "Mallet");
		
		System.out.println("Musikkk!!!");
		
		gitar.mainkanNada("G");
		trompet.mainkanNada("C");
		cajon.mainkanNada("Bass");
		xylophone.mainkanNada("E");
		
		
		System.out.println("Musik Selesai");
	}
}