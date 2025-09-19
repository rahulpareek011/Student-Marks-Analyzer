package project;

import java.util.ArrayList;
import java.util.Scanner;

class Student{
	String name;
	int maths,science,computer;
	
	Student(String name,int maths,int science,int computer){
		this.name = name;
		this.maths = maths;
		this.science = science;
		this.computer = computer;
	}
	
	int totalMarks() {
		return maths+science+computer;
	}
	
	double percentage() {
		return (totalMarks()*100.0)/300;
	}
	
	
	char grade() {
		double p = percentage();
		if (p >= 85) return 'A';
		else if (p >= 70) return 'B';
		else if (p >= 50) return 'C';
		else if (p >= 33) return 'D';
		else return 'F';
	}
	
	void display() {
	    System.out.println("********************************************************************");
	    System.out.println("Name of Student: " + name);
	    System.out.println("Marks: maths- " + maths + ", science-" + science + ", computer-" + computer);
	    System.out.println("Total Marks: " + totalMarks());
	    System.out.printf("Percentage: %.2f%%\n", percentage());  // ✅ notice %% and percentage() passed
	    System.out.println("Grade: " + grade());
	    System.out.println("********************************************************************");
	    System.out.println();
	}

}

public class Testing {
	public static void main(String[] args) {
		ArrayList<Student> a = new ArrayList<Student>();
		
		int n;
		Scanner sc = new Scanner(System.in);
		System.out.println("How many student are in class: ");
		n = sc.nextInt();
		sc.nextLine();
		
		for(int i=1; i<=n;i++) {
			System.out.println();
			System.out.println("Enter the name of Student "+i+": ");
			String name = sc.nextLine();
			
			System.out.println("Enter the marks of Maths"+": ");
			int maths = sc.nextInt();
			System.out.print("Enter the marks of Science"+": ");
			int science = sc.nextInt();
			System.out.print("Enter the marks of Computer"+": ");
			int computer = sc.nextInt();
			
			sc.nextLine();
			
			Student s = new Student(name,maths,science,computer);
			a.add(s);
		}
		
		for (Student s : a) {
			s.display();
		}
		
		sc.close();

	}
}
