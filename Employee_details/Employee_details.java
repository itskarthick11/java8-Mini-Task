package mini_tasks;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee {
	private String id;
	private String name;
	private int age;
	private double salary;

	public Employee(String id, String name, int age, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}

}

public class Employee_details {

	// bi predicate return
	static boolean validate(Integer age, String name) {
		return age >= 18 && name != null;
	}

	// predicate for salary
	static boolean salaryEligible(Double salary) {
		return salary >= 50000.00;
	}

	// bisconsumer

	static Double hike(Employee emp, double hike) {
		emp.setSalary(emp.getSalary() + emp.getSalary() * hike);
		return emp.getSalary();
	}

	// consumer
	static void displayEmployee(Employee emp) {
		System.out.println(emp);
	}

	public static void main(String[] args) {

		List<Employee> storeEmployee = Arrays.asList(new Employee("E101", "Amit", 25, 51000.00),
				new Employee("E102", "Bharat", 10, 100000.00), new Employee("E103", "Ezhil", 24, 40000.00),
				new Employee("E104", "kamal", 40, 200000.00), new Employee("E105", "pranav", 20, 20000.00));

		// validating

		BiPredicate<Integer, String> bipred = Employee_details::validate;

		// salary wise filter

		Predicate<Double> pred = Employee_details::salaryEligible;

		// hike

		BiConsumer<Employee, Double> bicon = Employee_details::hike;

		// display

		Consumer<Employee> con = Employee_details::displayEmployee;

		List<Employee> output = new ArrayList<>();
		for (Employee emp : storeEmployee) {

			// Step 1: Validate
			if (!bipred.test(emp.getAge(), emp.getName())) {
				System.out.println("Invalid Employee- " + emp.getName());
				continue;
			}

			// Step 2: Check salary eligibility
			if (pred.test(emp.getSalary())) {
				bicon.accept(emp, 0.10d); // apply hike
				output.add(emp);
			}
		}

		Supplier<Integer> count = () -> output.size();
		System.out.println("<<<<<<<<<< Validable EMployee are >>>>>>>>>>>>");

		output.forEach(con);
		System.out.println("Total ELigible Employee count: " + count.get());

	}
}
