public class U8_1{
	public static void main(String[] args){
		Subject subject = new Subject("UML‰‰K");
		Task task = new Task("‰Û‘è", 1);
		task.setScore(90);
		subject.add(task);
		Report report = new Report("ƒŒƒ|[ƒg");
		report.setScore(85);
		subject.add(report);
		Test test = new Test("Œ±");
		test.setScore(95);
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