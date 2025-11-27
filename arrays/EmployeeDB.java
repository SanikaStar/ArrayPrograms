package arrays;
import java.util.Arrays;

public class EmployeeDB {
	 private String user;
	 private String pass;
	 
	 
	 private boolean connect;
	 
	 private Employee[] db=new Employee[10];
	 private int count=0; 
	 private int index=0;
	 
	 private EmployeeDB() {
		 
	 }

	
	public EmployeeDB(String user, String pass) {
		super();
		this.user = user;
		this.pass = pass;
		System.out.println("DB Created!");
	}
	
	public void login(String user,String pass)
	{
		if(this.user.equals(user)&& this.pass.equals(pass))
		{
			connect=true;
			System.out.println("Database connected!");
		}else
		{
			System.out.println("Database not connected!");
		}
	}
	
	
	public boolean addEmployee(String name,int empId ,int depNo,
			int managerNo,String job, String hireDate, double salary, double comm)
			
	{
		if(connect && count<0.75*db.length)
		{
			db[index]=new Employee(name,empId,depNo,managerNo,job,salary,comm,hireDate);
					count++;
			index++;
//			System.out.println(name+" Employee added");
			return true;
		}else if(connect)
		{
			Employee[] temp=new Employee[db.length*2];
			for(int i=0;i<db.length;i++)
			{
				temp[i]=db[i];
			}
			db=temp;
			db[index]=new Employee(name,empId,depNo,managerNo,job,salary,comm,hireDate);
					count++;
			index++;
//			System.out.println(name+" Employee Added!!!");
			return true;
		}
		else
		{
			System.out.println("could not resolve the connect identifier specified");
			return false;
		}
		}
	
	public void showDB()
	{
		if(connect)
		{
			for(int i=0;i<count ;i++)
			{
				System.out.println(db[i]);
			}
		}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
	}
	
	public void searchByJob(String job)
	{
		boolean check=false;
		if(connect)
		{
			for(int i=0;i<count;i++)
			{
				if(db[i].job.equalsIgnoreCase(job))
				{ check=true;
					System.out.println(db[i]);
				}
			}
			if(!check)
			{
				System.out.println("no rows selected");
			}
		}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		
	}
	public void searchByDeptNo(int depNo)
	{
		if(connect) {
			for(int i=0;i<count ;i++)
			{
				if(db[i].depNo==depNo)
				{
					System.out.println(db[i]);
				}
			}
		}
	}
	
	public void searchBySal(char ch,double salary)
	{
		boolean check=false;
		
		if(connect)
		{
		
			switch(ch) {
			case '>':
				for(int i=0;i<count;i++)
				{
				if(db[i].salary>salary)
				{
					check=true;
					System.out.println(db[i]);
				}
				}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;	
				
			case '<':
				for(int i=0;i<count;i++)
				{
				if(db[i].salary<salary)
				{
					check=true;
					System.out.println(db[i]);
				}}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;
				
				
			case '=':
				for(int i=0;i<count;i++)
				{
				if(db[i].salary==salary)
				{
					check=true;
					System.out.println(db[i]);
				}
				}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;
			default:
				System.out.println("Invalid relational operator");
				
				}
			
			
		
		}
	else {
		System.out.println("could not resolve the connect identifier specified");
	}
	}
	
	public void searchByMagId(int managerNo)
	{
		if(connect)
		{
			for(int i=0;i<count ;i++)
			{
				if((db[i].managerNo==managerNo))
				{
					System.out.println(db[i]);
				}
			}
		}
	}
	
	public void searchByComm(int comm,int ch)
	{
		boolean check=false;
		if(connect)
		{
			switch(ch) {
			case '<':
				for(int i=0;i<count;i++)
				{
				if(db[i].comm>comm)
				{
					check=true;
					System.out.println(db[i]);
				}
				}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;	
				
			case '>':
				for(int i=0;i<count;i++)
				{
				if(db[i].comm<comm)
				{
					check=true;
					System.out.println(db[i]);
				}}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;
				
				
			case '=':
				for(int i=0;i<count;i++)
				{
				if(db[i].comm==comm)
				{
					check=true;
					System.out.println(db[i]);
				}
				}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				break;
			default:
				System.out.println("Invalid relational operator");
				
				}
		}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		
	}
	
	
		public void searchByManager()
	{
		if(connect)
		{
			for(int i=0;i<count ;i++)
			{
				if(db[i].managerNo==-1)
				{
					System.out.println(db[i]);
				}
			}
		}
	}
	public void searchMax()
	{
		if(connect)
		{
			double  max=0;
			int maxIndex=0;
			for(int i=0;i<count ;i++)
			{
				if(db[i].salary>max)

				{
					maxIndex=i;
					max=db[i].salary;				
				}
			}
				System.out.println(db[maxIndex]);
		}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		}
	
	
	
	
	public void secMaxSalary()
	{
		if(connect)
		{
			double  max=0,secMax=0;
			int indexOfMax=0,indexOfSecMax=0;
			for(int i=0;i<count ;i++)
			{
				if(db[i].salary>max)
				{
					secMax=max;
					indexOfSecMax=indexOfMax;
					max=db[i].salary;
					indexOfMax=i;
				}
				else if(db[i].salary>secMax)
				{
					indexOfSecMax=i;
					secMax=db[i].salary;
				}
				
				}
			System.out.println(db[indexOfSecMax]);
				
			}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		
	}
	
	
	public void searchMin()
	{
		if(connect)
		{
			double  min=0;
			int minIndex=0;
			for(int i=0;i<count ;i++)
			{
				if(db[i].salary<min)

				{
					minIndex=i;
					min=db[i].salary;				
				}
			}
				System.out.println(db[minIndex]);
		}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		}
	
	
	public void secMinSalary()
	{
		if(connect)
		{
			double  min=0,secMin=0;
			int indexOfMin=0,indexOfSecMin=0;
			for(int i=0;i<count ;i++)
			{
				if(db[i].salary<min)
				{
					secMin=min;
					indexOfSecMin=indexOfMin;
					min=db[i].salary;
					indexOfMin=i;
				}
				else if(db[i].salary<secMin)
				{
					indexOfSecMin=i;
					secMin=db[i].salary;
				}
				
				}
			System.out.println(db[indexOfSecMin]);
				
			}
		else {
			System.out.println("could not resolve the connect identifier specified");
		}
		
	}
	

	public void workingUnderManager(String name)
	{
		boolean check=false;
		if(connect)
		{
			int id=searchName(name);
			if(id>=0)
			{
				for(int i=0;i<count;i++)
				{
					if(db[i].managerNo==id)
					{
						check=true;
						System.out.println(db[i]);
					}
				}
				if(!check)
				{
					System.out.println("no rows selected");
				}
				
			}
			else {
				System.out.println("could not resolve the connect identifier specified");
			}
		}
	}
		
		
		private int searchName(String name) {
			
			
			boolean check=false;
			if(connect) {
			for(int i=0;i<count;i++){
				if(db[i].name.equalsIgnoreCase(name));
				{
					check=true;
					System.out.println(db[i]);
				}
					
				}
			if(!check)
			{
				return -1;
			}
			}else {
				System.out.println("could not resolve the connect identifier specified");
			}
			return -1;
			}
	
		
		public int searchByName(String name)
		{
			boolean check=false;
			if(connect) {
				for(int i=0;i<count;i++){
					if(db[i].name.equalsIgnoreCase(name))
					{
						check=true;
						System.out.println(db[i]);
						return db[i].empId;
					}
				}
				if(!check)
				{
					System.out.println("no rows selected");
					return -1;
				}
				}else {
					System.out.println("could not resolve the connect identifier specified");
				}
			return -1;
			
		}
		
}
