import java.util.Arrays;
import java.util.List;

public class Viewer implements Application{
	private EducateeListManager em;
	private UI ui;
	public Viewer(EducateeListManager em, UI ui){
		this.em = em;
		this.ui = ui;
	}
	public void execute(){
		//学籍番号入力
		String keyId = this.ui.inputString("学籍番号");
		if(this.em.searchEducateeById(keyId) == null){
			this.ui.print("エラーです");
			return;
		} 
		//メニュー選択
		List<String> menu = Arrays.asList("全科目", "科目名一覧");
		int a = ui.select(menu, "選択");
		//分岐
		if(a == 0){
			//全科目の成績表示
			Educatee educatee = this.em.searchEducateeById(keyId);
			Printable printable = new EducateeAdapter(educatee);
			this.ui.print(printable.getString());
			return;
		}
		if(a == 1){
			//科目名一覧選択
			List<String> list = this.em.searchSubjectNamesById(keyId);
			int index = this.ui.select(list, "選択");
			if((0 <= index) && (index < list.size())){
				//科目の成績表示
				String keySubjectName = list.get(index);
				Subject subject = this.em.searchSubjectById(keyId, keySubjectName);
				Printable printable = new SubjectAdapter(subject);
				this.ui.print(printable.getString());
				return;
			}
		}
		this.ui.print("エラーです");
	}
}