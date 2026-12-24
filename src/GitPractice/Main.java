package GitPractice;

public class Main {
	
}

class Student{
	int marks;
	String name; 
	String module;
}

class Marks{
	Student s = new Student();
	
	public void calMarks() {
		System.out.println("Marks is:" + s.marks);
	}
}
