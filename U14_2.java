public class U14_2{
	public static void main(String[] args){
		Penguin penguin1 = new Penguin("King",1400);
		Penguin penguin2 = new Penguin("Emperor",3000);
		PenguinList penguinList = new PenguinList();
		penguinList.add(penguin1);
		penguinList.add(penguin2);
		
		print(penguinList);
	}
	public static void print(PenguinList penguinList){
		//(a)
		int size = penguinList.size();
		for(int i = 0; i < size; i++){
			Penguin penguin = penguinList.get(i);
			System.out.print(penguin.getName() + " ");
			System.out.println(penguin.getWeight());
		}
	}
}