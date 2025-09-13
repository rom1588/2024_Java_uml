public class RecordSystemGUI{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		EducateeListManager em = new EducateeListManager(educateeList);
		UI ui = new GUI();
		Application apl = new Viewer(em, ui);
		apl.execute();
	}
}