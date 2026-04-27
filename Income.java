public class Income extends Transaction {
	public Income(double amount, String description, String category) {
		super(amount, description, category);
	}

	@Override
	public double apply(double balance) {
		return balance + amount;
	}
}

