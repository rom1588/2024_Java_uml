public class U13_1{
	public static void main(String[] args){
		Cashbook cashbook = CashbookDB.getCashbook();
		CashbookManager cm = new CashbookManager(cashbook);
		//
		System.out.println(cm.getName());
		System.out.println("ûx");
		System.out.println("Œ”" + cm.size());
		System.out.println("----");
		cm.print();
		System.out.println("----");
		System.out.println("c‚" + cm.getRemainder2());
	}
}