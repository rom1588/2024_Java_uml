//23AJ119 •½’ËŸ©–ç

import java.util.ArrayList;
public class Meal{
	private StapleFood stapleFood = null;
	private ArrayList<SideDish> list = new ArrayList<SideDish>();
	public Meal(){
	}
	public void setStapleFood(StapleFood stapleFood){
		this.stapleFood = stapleFood;
	}
	public void addSideDish(SideDish sideDish){
		this.list.add(sideDish);
	}
	public int getTotalPrice(){
		int sum;
		sum = stapleFood.getPrice();
		int size = this.list.size();
		for(int i = 0; i < size; i++){
			SideDish sideDish = this.list.get(i);
			sum = sum + sideDish.getPrice();
		}
		return sum;
	}
	public void print(){
		System.out.println(stapleFood.getName() + stapleFood.getPrice() + "‰~");
		for(int i = 0; i < this.list.size(); i++){
			SideDish sideDish = this.list.get(i);
			System.out.println(sideDish.getName() + sideDish.getPrice() + "‰~");
		}
	}
}