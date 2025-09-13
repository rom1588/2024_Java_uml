public class U14_1{
	public static void main(String[] args){
		Account account = new Account("s006", "Shiro");
		AccountManager accountManager = new AccountManager(account);
		//(a)
		accountManager.print();
	}
}