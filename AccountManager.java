public class AccountManager{
	private Account account;
	public AccountManager(Account account){
		this.account = account;
	}
	public String getString(){
		return this.account.getId() + " " + this.account.getName();
	}
	public void print(){
		System.out.println(this.getString());
	}
}