import java.util.List;

public class U11_2{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager eManager = new EducateeListManager(educateeList);
		//
		String keyId = "s001";
		System.out.println("search");
		List<String> list = eManager.searchSubjectNamesById(keyId);
		for(String s : list){
			System.out.println(s);
		}
	}
}