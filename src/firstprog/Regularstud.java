package firstprog;

public class Regularstud extends student{
	int attendance_percentage;
	String class_room;
	
	public Regularstud(String name, String department, int rollno, int age, int attendance_percentage, String class_room) {
		super(name , department , rollno , age);
		this.attendance_percentage = attendance_percentage;
		this.class_room = class_room;
		
	}
	public Regularstud()
	{
		this.attendance_percentage = 0;
		this.class_room = null;
	}
	public void payFee()
	{
		System.out.println("The student "+ Name +" paid the tution fee + lab fees");
	}
	
	
	
	

}
