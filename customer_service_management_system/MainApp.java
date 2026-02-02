package customer_service_management_system;

import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {

		Services s = new Services();
		System.out.println("<<<<<<<<<<<<<<<<   Welcome to The Customer Management System  >>>>>>>>>>>");

		while (true) {

			System.out.println("1. Add Customer");
			System.out.println("2. Serve Customer");
			System.out.println("3. View Next Customer");
			System.out.println("4. Waiting Customer");
			System.out.println("5. Completed Customer");
			System.out.println("6. Exit");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your options here - ");
			int option = sc.nextInt();
			switch (option) {

			case 1:

				System.out.println("Enter a id: ");
				int id = sc.nextInt();

				sc.nextLine();
				System.out.println("Enter a name: ");
				String name = sc.nextLine();

				System.out.println("Enter a issue type: ");
				String issue = sc.nextLine();

				s.addnewCustomer(id, name, issue);

				break;

			case 2:
				s.serveCustomer();
				System.out.println();

				break;

			case 3:
				s.viewNextCustomer();
				System.out.println();

				break;
			case 4:
				s.waitingCustomer();
				System.out.println();
				break;
			case 5:
				s.CompletedCustomer();
				System.out.println();
				break;
			case 6:
				System.out.println("Thank you");
				System.exit(0);

			}
		}

	}

}
