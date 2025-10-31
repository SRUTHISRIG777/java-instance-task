package obectsInJava;

public class Faculty {

	 
	static String universityName;
	String facultyName;
	String department;
	public void showFacultyDetails() {
		System.out.println("university name: "+universityName);
		System.out.println("faculty name: "+facultyName);
		System.out.println("faculty department: "+department);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		universityName="Stanford University";
		Faculty f1=new Faculty();
		Faculty f2=new Faculty();
		f1.facultyName="Dr. Robert Brown";
		f1.department="Computer Science";
		f2.facultyName="Dr. Lisa Green";
		f2.department="Physics";
		System.out.println("faculty-1 details:");
		f1.showFacultyDetails();
		System.out.println("faculty-2 details:");
		f2.showFacultyDetails();

	}

}
