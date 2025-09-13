public class U14_3{
	public static void main(String[] args){
		Planet planet = new Planet("Earth", 123456);
		Satellite satellite = new Satellite("Moon", 3474);
		//(a)
		print(planet);
		print(satellite);
	}
	public static void print(Star star){
		System.out.println(star.getName() + " " + star.getStarName()); 
	}
}