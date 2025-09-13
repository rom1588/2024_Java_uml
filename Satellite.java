public class Satellite implements Star{
	private String name = "Satellite";
	private String starName;
	private int diameter;
	public Planet(String starName, int diameter){
		this.starName = starName;
		this.diameter = diameter;
	}
	@Override
	public String getStarName(){
		return this.starName;
	}
	@Override
	public String getName(){
		return this.name;
	}
	@Override
	public int getDiameter(){
		return this.diameter;
	}
	@Override
	public String getString(){
		return this.starName + " " + this.name + " " + this.diameter;