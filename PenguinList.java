import java.util.ArrayList;
import java.util.List;

public class PenguinList{
	private List<Penguin> list = new ArrayList<Penguin>();
	public PenguinList(){
	
	}
	public void add(Penguin penguin){
		this.list.add(penguin);
	}
	public Penguin get(int index){
		return this.list.get(index);
	}
	public Penguin remove(int index){
		return this.list.remove(index);
	}
	public int size(){
		return this.list.size();
	}
}