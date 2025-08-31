package firstprog;

public class secndprog {

	public static void main(String[] args) {
		student s1 =  new student("aman","aiml",23,20);
		System.out.println("the name of the student is " + s1.getName());
		Regularstud rs = new Regularstud("anand","Ai",90,01,03,"703");
		Hostelstud hs =new Hostelstud("sam","Aiml",90,01,03,"704","arya",101);
		s1.displayInfo();
		rs.displayInfo();
		hs.displayInfo();
		rs.payFee();//function over-riding(same name of function);
		s1.payFee();//function over-riding(same args)
		hs.PayFee();//function over-riding(different classes)
	}

}
