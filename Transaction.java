public abstract class Transaction {
	protected double amount;
	protected String description;
	protected String category;

	public Transaction(double amount, String description, String category) {
		this.amount = amount;
		this.description = description;
		this.category = category;
	}

	public abstract double apply(double balance);

	public String getDescription() {
		return description;
	}

	public String getCategory() {
		return category;
	}

	public double getAmount() {
		return amount;
	}
}
