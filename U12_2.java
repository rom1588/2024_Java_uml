import java.util.Arrays;
import java.util.List;

public class U12_2{
	public static void main(String[] args){
		UI ui = new CUI();
		//
		List<String> menu = Arrays.asList("‘S‰È–Ú", "‰È–Ú–¼ˆê——");
		int a = ui.select(menu, "‘I‘ð");
		ui.print(menu.get(a) + "‚ð‘I‘ð‚µ‚Ü‚µ‚½");
	}
}