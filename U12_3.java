import java.util.List;

public class U12_3{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager eManager = new EducateeListManager(educateeList);
		UI ui = new CUI();
		//
		String keyId = "s001";
		List<String> list = eManager.searchSubjectNamesById(keyId);
		int i = ui.select(list, "‘I‘ð");
		ui.print(list.get(i) + "‚ð‘I‘ð‚µ‚Ü‚µ‚½");
	}
}