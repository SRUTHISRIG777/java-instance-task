package obectsInJava;

public class Car {
	
	static String showroomName;
	String modelName;
	int price;
	public void displayDetails() {
		System.out.println("showroom name: "+showroomName);
		System.out.println("car model name: "+modelName);
		System.out.println("car price: "+price);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		showroomName="elite motors";
        Car car1=new Car();
        Car car2=new Car();
        car1.modelName="Tesla Model S";
        car1.price=80000;
        car2.modelName="BMW X5";
        car2.price=90000;
        System.out.println("car-1 details:");
        car1.displayDetails();
        System.out.println("car-2 details:");
        car2.displayDetails();
	}

}
