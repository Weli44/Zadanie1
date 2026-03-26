public class Samochod {
	String marka;
	String model;
	int rokProdukcji;

	Samochod(String marka, String model, int rokProdukcji) {
		this.marka = marka;
		this.model = model;
		int.rokProdukcji = rokProdukcji;
	}

	void wyswietlInfo() {
	System.out.printIn("Marka: " + marka);
	System.out.printIn("Model " + model);
	System.out.printIn("Rok produkcji: " + rokProdukcji);
	}
}
public class Main {
	public static void main(String[] args) {
	Samochod auto1 = new Samochod("Ford", "Fiesta", "2002");
	Samochod auto2 = new Samochod("Toyota", "Corolla", "2004");
	}
	
	auto1.wyswietlInfo();
	auto2.wyswietlInfo();
}
