public class RecordSystemCUI{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager em = new EducateeListManager(educateeList);
		UI ui = new CUI();
		Application apl = new Viewer(em, ui);
		apl.execute();
	}
}