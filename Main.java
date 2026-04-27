import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.print("Enter starting balance: ");
		double start = input.nextDouble();
		input.nextLine();
		BudgetTracker tracker = new BudgetTracker(start);
		int choice;
		
		do {
			System.out.println("\n==== Budget Tracker Menu ====");
			System.out.println("1. Add Income");
			System.out.println("2. Add Expense");
			System.out.println("3. View Transactions");
			System.out.println("4. View Balance");
			System.out.println("5. Exit");
			System.out.print("Choose an option: ");
			choice = input.nextInt();
			input.nextLine(); 
			
			if (choice == 1) {
				System.out.print("Enter amount: ");
				double amt = input.nextDouble();
				input.nextLine();
				System.out.print("Enter description: ");
				String desc = input.nextLine();
				System.out.print("Enter category: ");
				String cat = input.nextLine();
				tracker.addIncome(amt, desc, cat);
				System.out.println("Income added!");
			
			} else if (choice == 2) {
				System.out.print("Enter amount: ");
				double amt = input.nextDouble();
				input.nextLine();
				System.out.print("Enter description: ");
				String desc = input.nextLine();
				System.out.print("Enter category: ");
				String cat = input.nextLine();
				tracker.addExpense(amt, desc, cat);
				System.out.println("Expense added!");
			
			} else if (choice == 3) {
				tracker.showAll();
			
			} else if (choice == 4) {
				tracker.showBalance();
			
			} else if (choice == 5) {
				System.out.println("Goodbye!");
			
			} else {
				System.out.println("Invalid choice.");
			}
		
		} while (choice != 5);
		input.close();
	}
}

