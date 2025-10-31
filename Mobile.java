package obectsInJava;

public class Mobile {
	static String storeName;
	String brand;
	int price;
	public void showDetails() {
		System.out.println("Store name: "+storeName);
		System.out.println("Mobile brand: "+brand);
		System.out.println("Mobile Price:"+price);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		storeName="Tech World";
		Mobile mob1=new Mobile();
		Mobile mob2=new Mobile();
		mob1.brand="Apple";
		mob1.price=65000;
		mob2.brand="Samsung";
		mob2.price=80000;
		System.out.println("mobile-1 details: ");
		mob1.showDetails();
		System.out.println("mobile-2 details: ");
		mob2.showDetails();

	}

}
