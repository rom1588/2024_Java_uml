public class U5_K1{
	public static void main(String[] args){
		TeacherList teacherList = new TeacherList();
		Teacher teacher1 = new Teacher("t001", "î•ñ‘¾˜Y");
		Laboratory laboratory1 = new Laboratory("AŒ¤‹†º", 50997);
		teacher1.setLaboratory(laboratory1);
		teacherList.add(teacher1);
		Teacher teacher2 = new Teacher("t002", "“d‘å‰Ôq");
		Laboratory laboratory2 = new Laboratory("BŒ¤‹†º", 50998);
		teacher2.setLaboratory(laboratory2);
		teacherList.add(teacher2);
		
		print(teacherList);
	}
	public static void print(TeacherList teacherList){
		for(int i = 0; i < teacherList.size(); i++){
			Teacher teacher = teacherList.get(i);
			System.out.println(teacher.getId() + " " 
				+ teacher.getName() + " " 
				+ teacher.getLaboratory().getName() + " " 
				+ teacher.getLaboratory().getNumber()); 
		}
	}
}