package customer_service_management_system;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

@FunctionalInterface
interface addCustomer {
	void add(Customer cs);
}

interface displayCustomer {
	default void view(Customer cs) {
		System.out.println(cs);
	}
}

public class Services {

	Queue<Customer> q = new LinkedList<Customer>();

	Map<Integer, Customer> map = new HashMap<>();

	// logic for add new customer in queue

	void addnewCustomer(int id, String name, String issueType) {
		addCustomer ac = (cs) -> q.offer(cs);
		ac.add(new Customer(id, name, issueType));

		System.out.println("Customer addedd successfully to the queue...");

	}

	// view next customer

	void viewNextCustomer() {
		if(!q.isEmpty()) {
		Supplier<Customer> s = () -> q.peek();
		System.out.println(s.get());
	}
		else {
			System.out.println("[ There is no Customer ] ");
		}
		}
		

	// view allCustomer in the waitingList

	void waitingCustomer() {
		System.out.println("Overall Customers");

		if (q.isEmpty())
			System.out.println("[ No waiting Customer ]");

		Consumer<Customer> cs = System.out::println;
		q.forEach(cs);
	}

	// served customer
	void serveCustomer() {
		
		if(q.isEmpty()) {
			System.out.println("[ Please wait as soon as we forward it ]");
		}
		else {
		Customer c = q.poll();
		map.put(c.getCustomerId(), c);
		System.out.println("Successfully served..");
	}
		}

	// view customer overall customer who finished the query

	void CompletedCustomer() {

		BiConsumer<Integer, Customer> cc = (i, c) -> System.out.println(c);

		if (map.isEmpty()) {
			System.out.println("Sorry, no records os here");
			return;
		}

		for (Map.Entry<Integer, Customer> v : map.entrySet()) {
			cc.accept(v.getKey(), v.getValue());
		}

	}

}
