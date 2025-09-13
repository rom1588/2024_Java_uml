public class U11_4{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager eManager = new EducateeListManager(educateeList);
		//
		String keyId = "s001";
		String keySubjectName = "UML‰‰K";
		Subject subject = eManager.searchSubjectById(keyId, keySubjectName);
		Printable printable = new SubjectAdapter(subject);
		System.out.println(printable.getString());
	}
}