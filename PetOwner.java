import java.util.ArrayList;
import java.util.List;

public class PetOwner{
	private String name
	private List<Pet> list = new ArrayList<Pet>();
	public PetOwner(String name){
		name = this.name;
	}
	public void add(Pet pet){
		this.list.add(pet);
	}
	public Pet get(int index){
		return this.list.get(index);
	}
	public Pet remove(int index){
		return this.list.remove(index);
	}
	public int size(){
		return this.list.size();
	}
	public String talkToPets(String s){
		if(s.contains(this.name)){
			System.out.println(this.name + " [ " + s + " ] " + );
		}
	}
}