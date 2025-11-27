package arrays;

public class Student{
	String name;
	String college;
	int age;
	int id;
	Student(){
		
	}
	public Student(String name, String college, int age, int id) {
		super();
		this.name = name;
		this.college = college;
		this.age = age;
		this.id = id;
	}
	
	public String toString() {
		return "[name:"+name+",College:"+college+", Age:"+age+", ID:"+id+"]";
	}
	
	

}
