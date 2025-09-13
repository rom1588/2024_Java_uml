public class U10_K1{
	public static void main(String[] args){
		EducateeList educateeList = RecordDB.getEducateeList();
		String keyId = "s001";
		System.out.println("search");
		Educatee educatee = search(educateeList, keyId);
		RecordUtils.print(educatee);
	}
	public static Educatee search(EducateeList educateeList, String keyId){
		int size = educateeList.size();
		for(int i = 0; i < size; i++){
			Educatee educatee = educateeList.get(i);
			if(keyId == educateeList.get(i).getId()){
				return educateeList.get(i);
			}
		}
		return null;
	}
}