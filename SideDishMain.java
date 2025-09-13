//23AJ119 •½’ËŸ©–ç
public class SideDishMain{
	public static void main(String[] args){
		SideDish sideDish1 = new Salad("‚½‚Ü‚²", 200);
		SideDish sideDish2 = new Soup("–ìØ", 100);
		System.out.println(sideDish1.getFood());
		System.out.println(sideDish2.getPrice());
		sideDish1.print();
		sideDish2.print();
	}
}