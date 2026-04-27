public class Expense extends Transaction {
	public Expense(double amount, String description, String category) {
		super(amount, description, category);
	}

	@Override
	public double apply(double balance) {
		return balance - amount;
	}
}
