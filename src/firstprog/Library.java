package firstprog;

public class Library {
private int borrowbook;
private final int Maxbook = 5;
public void borrowbook(int borrowbook) {
	if(borrowbook>0 && borrowbook<5) borrowbook++;
}
public int getborrowbook() {
	return borrowbook;
	
}

}
