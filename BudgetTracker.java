public class BudgetTracker {
	private Account account;
	
	public BudgetTracker(double startingBalance) {
		account = new Account(startingBalance);
	}
	
	public void addIncome(double amt, String desc, String cat) {
		account.addTransaction(new Income(amt, desc, cat));
	}
	
	public void addExpense(double amt, String desc, String cat) {
		account.addTransaction(new Expense(amt, desc, cat));
	}
	
	public void showBalance() {
		System.out.println("\nCurrent Balance: $" + account.getBalance());
	}
	
	public void showAll() {
		account.printTransactions();
		showBalance();
	}
}
