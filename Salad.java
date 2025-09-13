//23AJ119 •½’ËŸ©–ç
public class Salad implements SideDish{
	private String food;
	private int price;
	public Salad(String food, int price){
		this.food = food;
		this.price = price;
	}
	public String getFood(){
		return this.food;
	}
	public int getPrice(){
		return this.price;
	}
	public String getName(){
		return this.food + "ƒTƒ‰ƒ_";
	}
	public void print(){
		System.out.println(this.getName() + this.price + "‰~");
	}
}