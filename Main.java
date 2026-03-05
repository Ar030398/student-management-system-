package com.studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	static ArrayList<Student> studentList = new ArrayList<>();

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n======Enter below details=======");
			System.out.println("Select 1 to Enter Student");
			System.out.println("Select 2 to view Student");
			System.out.println("Select 3 to search student");
			System.out.println("Select 4 to Delete Student");
			System.out.println("Selelct 5 to Exit from the programm");
			System.out.println("====================================");

			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				addStudent(sc);
				break;

			case 2:
				viewStudent();
				break;

			case 3:
				searchStudent(sc);
				break;

			case 4:
				deleteStudent(sc);
				break;

			case 5:
				System.out.println("program ended");
				return;

			default:
				System.out.println("Invalid choice");
			}
		}
	}

	public static void addStudent(Scanner sc) {

		System.out.println("Enter Id:");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter Name");
		String name = sc.nextLine();

		System.out.println("Enter age");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter standard");
		String standard = sc.nextLine();

		System.out.println("Enter Marks ");
		double marks = sc.nextDouble();
		sc.nextLine();

		Student s = new Student(id, name, age, standard, marks);
		studentList.add(s);

		System.out.println("Student added successfully!!");

	}

	public static void viewStudent() {

		if (studentList.isEmpty()) {
			System.out.println("Nothing in the list");
			return;
		}

		for (Student y : studentList) {
			System.out.println(y);
		}
	}

	public static void searchStudent(Scanner sc) {
		System.out.println("Enter student id you want to search:");
		int id = sc.nextInt();

		for (Student s : studentList) {
			if (s.getId() == id) {
				System.out.println("Found" + s);
				return;
			}
		}
		System.out.println("Student not found.");
	}

	public static void deleteStudent(Scanner sc) {
		System.out.println("Enter id you want to delete");
		int id = sc.nextInt();

		for (int i = 0; i < studentList.size(); i++) {
			if (studentList.get(i).getId() == id) {
				System.out.println("Selected Id removed:" + studentList.remove(i));
				return;
			}
		}

		System.out.println("Student not found");
	}

}
