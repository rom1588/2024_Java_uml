public class U4_K1{
	public static void main(String[] args){
		StudentList studentList = new StudentList();
		Student student0 = new Student("s001", "Taro");
		studentList.add(student0);
		Student student1 = new Student("s002", "Hanako");
		studentList.add(student1);
		Student student2 = new Student("s003", "Jiro");
		studentList.add(student2);
		print(studentList);
	}
	public static void print(StudentList studentList){
		for(int i = 0; i < studentList.size(); i++){
			Student student = studentList.get(i);
			System.out.println(student.getId() + " " + student.getName());
		}
	}
}