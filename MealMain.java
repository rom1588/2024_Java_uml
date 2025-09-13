//23AJ119 •½’ËŸ©–ç
public class MealMain{
	public static void main(String[] args){
		Meal meal = new Meal();
		meal.setStapleFood(new StapleFood("‚²‚Í‚ñ", 400));
		meal.addSideDish(new Salad("‚½‚Ü‚²", 200));
		meal.addSideDish(new Soup("–ìØ", 100));
		meal.print();
		System.out.println("‡Œv" + meal.getTotalPrice() + "‰~");
	}
}