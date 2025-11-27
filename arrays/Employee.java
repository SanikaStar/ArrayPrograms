package arrays;

public class Employee {
	String name;
	int empId;
	int depNo;
	int managerNo;
	String hireDate;
	double salary;
	double comm;
	String job;
	
	public Employee() {
		
	}

	public Employee(String name, int empId, int depNo, int managerNo,String job, double salary, double comm,
			 String hireDate) {
		super();
		this.name = name;
		this.empId = empId;
		this.depNo = depNo;
		this.managerNo = managerNo;
		this.hireDate = hireDate;
		this.salary = salary;
		this.comm = comm;
		this.job = job;
	}

	@Override
	public String toString() {
		return "[name=" + name + ", empId=" + empId + ", depNo=" + depNo + ", managerNo=" + managerNo
				+ ", hireDate=" + hireDate + ", salary=" + salary + ", comm=" + comm + ", job=" + job + "]";
	}
	
	

}
