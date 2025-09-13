public class Cat implements Pet{
	private String name;
	public Cat(String name){
		this.name = name;
	}
	@Override
	public String getName(){
		return this.name;
	}
	@Override
	public String talk(String s){
		if(s.contains(this.name)){
			return "Ç…Ç·Å[";
		}
		return "";
	}
}