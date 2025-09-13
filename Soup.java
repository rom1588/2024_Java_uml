//23AJ119 ïΩíÀü©ñÁ
public class Soup implements SideDish{
	private String food;
	private int price;
	public Soup(String food, int price){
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
		return this.food + "ÉXÅ[Év";
	}
	public void print(){
		System.out.println(this.getName() + this.price + "â~");
	}
}