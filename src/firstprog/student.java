package firstprog;

public class student {
	protected String Name;
	private String Department;
	private int RollNo;
	private int Age;
	
	private static String Collegename="KIET";
	
	public student(String Name,String Department,int RollNo,int Age)
	{
		this.Name =Name;
		this.Department=Department;
		this.RollNo=RollNo;
		this.Age=Age;
		
	
	}
	public student() {
		this.Name=null;
		this.Department=null;
		this.RollNo=0;
		this.Age=0;
	}
	
	public void studying(int No_Of_Hours) 
	{
		System.out.println("The student"+Name+"is studying for"+No_Of_Hours);
	}
	public void readAndwrite() 
	{
		System.out.println("The student can read and write");
	}
	public void displayInfo() 
	{
		System.out.println("student name is "+Name);
		System.out.println("student Department is "+Department);
		System.out.println("student Age is "+Age);
		System.out.println("student RollNo is "+RollNo);
		System.out.println(" ");
		
	}
	public void payFee()
	{
		System.out.println("The student "+ Name+" paid the tutuion fee");
	}
	public static void Search(int rollno) {
		System.out.println("Searching by the roll no : "+rollno);
	}
	public static void Search(int rollno,String name) {
		System.out.println("Searching by the roll no : "+rollno +" and name : "+name);
	}
	public static void Search(String name,int rollno) {
		System.out.println("Searching by the name : "+name + " and rollno : " + rollno);
	}
	public static void main(String args[]) {
		student student1 = new student();
		student student2 = new student("Rohan","AI",1,19);
		//student1.Name = "Tushar Sharma";
		//student1.Age = 80;
		//student1.RollNo = 69;
		student1.displayInfo();
		
		student2.displayInfo();
		
		//System.out.println("college name is "+student2.Collegename);
		
		student.Collegename="ABES";
		student.Collegename="AKG";
		//System.out.println("college name is "+student1.Collegename);
		//System.out.println("college name is "+student2.Collegename);
		Search(04);
		Search(05,"abc");
		
	}
	public String getName() {
		return Name;
	}
	public  void setName(String Name) {
		this.Name =Name;
	}
	public int getAge() {
		return Age;
	}
	public  void setAge(int Age) {
		this.Age =Age;
	}
	public String getDepartment() {
		return Department;
	}
	public  void setDepartment(String Department) {
		this.Department =Department;
 }
	public int getRollNo() {
		return RollNo;
	}
	public  void setRollNo(int RollNo) {
		this.RollNo =RollNo;
	}

}
