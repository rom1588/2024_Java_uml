//23AJ119 平塚洸也
public class StapleFoodMain{
	public static void main(String[] args){
		StapleFood stapleFood1 = new StapleFood("ごはん", 400);
		StapleFood stapleFood2 = new StapleFood("カレーライス", 550);
		System.out.println(stapleFood1.getName());
		System.out.println(stapleFood2.getPrice());
		stapleFood1.print();
		stapleFood2.print();
	}
}