package arrays;

public class EmployeeDBDriver {

	public static void main(String[] args) {
		EmployeeDB ref=new EmployeeDB("Scott","tiger");
		ref.login("Scott", "tiger");
//		ref.showDB();
		ref.addEmployee("Smith", 7369, 20, 7902,"Clerk","17/12/1980", 800.0, 0.0);
		ref.addEmployee("Allen", 7499, 30, 7698,"Salesman","20/02/1981", 1600.0, 300.0);
		ref.addEmployee("Ward", 7521, 30, 7698,"Salesman","22/20/1981", 1250.0, 500.0);
		ref.addEmployee("Jones", 7566, 20, 7839,"Manager","17/12/1981", 2975.0, 0.0);
		ref.addEmployee("Martin", 7654, 30, 7698,"Salesman","02/04/1981", 1250.0, 1400.0);
		ref.addEmployee("Blake", 7698, 30, 7839,"Manager","28/09/1981", 2850.0, 0.0);
		ref.addEmployee("Clark", 7782, 10, 7839,"Manager","01/04/1981", 2450.0, 0.0);
		ref.addEmployee("Scott", 7788, 20, 7566,"Analyst","09/06/1981", 3000.0, 0.0);
		ref.addEmployee("King", 7839, 10, -1,"President","19/04/1981", 5000.0, 0.0);
		ref.addEmployee("Turner", 744, 30, 7698,"Salesman","17/11/1981", 1500.0, 0.0);
		ref.addEmployee("Adams", 7876, 20, 7788,"Clerk","08/09/1981", 1100.0, 0.0);
		ref.addEmployee("James", 7900, 30, 7698,"Clerk","03/12/1981", 950.0, 0.0);
		ref.addEmployee("Ford", 7902, 20, 7566,"Analyst","03/12/1981", 3000.0, 0.0);
		ref.addEmployee("Miller", 7934, 10, 7782,"Clerk","23/01/1980", 1300.0, 0.0);

//	ref.searchByDeptNo(20);
//	ref.searchBySal('=',1000.0);
//	ref.searchByMagId(7698);
		
//   ref.searchByComm(500,'=');
//   ref.searchByName("king");
//   ref.searchByName("sanika");
//	ref.workingUnderManager("Smith");
//		ref.secMinSalary();
//		ref.searchMin();
        ref.secMaxSalary();		
	
//	ref.showDB();

//		ref.searchByDeptNo(20);
//		ref.searchByJob("manager");	
		
//		ref.searchByManager();
//		ref.searchMax();
	}
}
