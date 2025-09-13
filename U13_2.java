public class U13_2{
	public static void main(String[] args){
		Cashbook cashbook = CashbookDB.getCashbook();
		CashbookManager cm = new CashbookManager(cashbook);
		//
		System.out.println(cm.getName());
		String name = "éxèo";
		Cashbook cashbook2 = cm.searchItemName(name);
		cashbook2.setName;
		CashbookManager cm2 = new CashbookManager(cashbook2);
		//
		System.out.println(cm2.getName());
		System.out.println("åèêî" + cm2.size());
		System.out.println("----");
		cm2.print();
		System.out.println("----");
		System.out.println("çáåv" + cm2.getSum());
	}
}