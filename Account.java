import java.util.ArrayList;

public class Account {
	private double balance;
	private ArrayList<Transaction> transactions;
	
	public Account(double startingBalance) {
		this.balance = startingBalance;
		this.transactions = new ArrayList<>();
	}
	
	public void addTransaction(Transaction t) {
		balance = t.apply(balance);
		transactions.add(t);
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void printTransactions() {
		System.out.println("\n--- Transaction History ---");
		for (Transaction t : transactions) {
			System.out.println(
					"- " + t.getDescription() +
					" | $" + t.getAmount() +
					" | " + t.getCategory()
			);
		}
	}

}


