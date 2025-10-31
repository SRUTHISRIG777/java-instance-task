package obectsInJava;

public class Patient {
	
	static String hospitalName;
	String patientName;
	int age;
	public void printDetails() {
		System.out.println("hospital name: "+hospitalName);
		System.out.println("patient name: "+patientName);
		System.out.println("patient age: "+age);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		hospitalName="City Care Hospital";
		Patient pat1=new Patient();
		Patient pat2=new Patient();
		pat1.patientName="John Doe";
		pat1.age=45;
		pat2.patientName="Emma Watson";
		pat2.age=30;
		System.out.println("patient-1 details: ");
		pat1.printDetails();
		System.out.println("patient-2 details: ");
		pat2.printDetails();

	}

}
