import java.util.List;

public class U11_K1{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager eManager = new EducateeListManager(educateeList);
		//
		String keyId = "s001";
		System.out.println("search");
		Educatee educatee = eManager.searchEducateeById(keyId);
		Printable printable = new EducateeAdapter(educatee);
		System.out.println(printable.getString());
	}
}