public class U8_K1{
	public static void main(String[] args){
		Subject subject = new Subject("コンピュータプログラミング");
		Task task1 = new Task("課題", 1);
		task1.setScore(85);
		subject.add(task1);
		Task task2 = new Task("課題", 2);
		task2.setScore(80);
		subject.add(task2);
		Report report = new Report("レポート");
		report.setScore(95);
		subject.add(report);
		Test test = new Test("試験");
		test.setScore(90);
		subject.add(test);
		print(subject);
	}
	public static void print(Record record){
		System.out.println(record.getString()); 
	}
	public static void print(Subject subject){
		System.out.println(subject.getName());
		for(int i = 0; i < subject.size(); i++){
			Record record = subject.get(i);
			print(record);
		}
	}
}