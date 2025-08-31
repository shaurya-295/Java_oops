package firstprog;

public class Hostelstud extends Regularstud {
	String hostelname ;
	int room_no;
	public  Hostelstud(String name, String department, int rollno, int age, int attendance_percentage, String class_room,String hostelname, int room_no) {
		super(name , department , rollno , age, attendance_percentage,class_room);
		this.hostelname = hostelname;
		this.room_no = room_no;
	}
	public Hostelstud(){
		this.hostelname = null;
		this.room_no = 0;
	}
	public void PayFee() {
		System.out.println("The student "+ name +" paid the tutuion fee + Hostel fees");
	}
	
}
