package StudentManagementSystem;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

interface Bonusmark {

	int grace();
}

interface Display {
	void display();
}

class Students {
	private int id;
	private String name;
	private int marks;

	public Students(int id, String name, int marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

}

class Services {
	Scanner sc = new Scanner(System.in);
	Map<Integer, Students> stumap = new HashMap<>();

	void addStudents() {

		int increment = (int) Math.round(Math.random() * 99);

		Supplier<Integer> sup = () -> (int) Math.round(Math.random() * 99);

		int genid = sup.get();

		System.out.println("Enter Student name: ");
		String stdname = sc.nextLine();

		System.out.println("Enter student maths marks");
		int mathsMarks = sc.nextInt();
		sc.nextLine();

		stumap.put(increment, new Students(genid, stdname, mathsMarks));
		System.out.println("Sucessfully registred");

		System.out.println();

	}

	void rest() {

		Predicate<Students> predict = (Students t) -> (t.getMarks() >= 40) ? true : false;

		// calculate grade
		Function<Students, Character> setGrade = (Students t) -> {
			// TODO Auto-generated method stub
			if (t.getMarks() >= 90)
				return 'A';
			else if (t.getMarks() >= 75)
				return 'B';
			else if (t.getMarks() >= 50)
				return 'C';
			else
				return 'D';
		};

		// Biconsumer

		System.out.println("Add Grace Pass Mark: ");

		Bonusmark bons = () -> 10;

		BiConsumer<Integer, Students> addmarks = (Integer t, Students u) -> {
			u.setMarks(u.getMarks() + bons.grace());
			System.out.println(u.getMarks());
		};

		Consumer<Students> cons = (s) -> {
			System.out.println("Name: " + s.getName());
			System.out.println("ID: " + s.getId());
			System.out.println("Marks: " + s.getMarks());
			System.out.println("Status: " + (predict.test(s) ? "Pass" : "Fail"));
			System.out.println("Grade: " + setGrade.apply(s));
			System.out.println("--------------------");

		};
		for (Map.Entry<Integer, Students> s : stumap.entrySet()) {

			if (predict.test(s.getValue())) {
				cons.accept(s.getValue());
			} else {
				addmarks.accept(s.getKey(), s.getValue());
				cons.accept(s.getValue());
			}
		}

	}
}

public class SMS {
	

	public static void main(String[] args) {

		Services enroll = new Services();
		enroll.addStudents();
		enroll.rest();

	}
}
