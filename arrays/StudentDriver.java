package arrays;

public class StudentDriver {
	public static void main(String[] args) {
		
	
	
	Student [] db=new Student[5];
    db[0]=new Student("Sanika","DYP",23,149);
    db[1]=new Student("Samruddhi","DYP",22,144);
    db[2]=new Student("Komal","DYP",22,103);
    db[3]=new Student("Shweta","DYP",23,148);
    db[4]=new Student("Mrunal","DYP",23,146);
    for(int i=0;i<db.length;i++) {
    	System.out.println(db[i]);
    	
    }
}
}