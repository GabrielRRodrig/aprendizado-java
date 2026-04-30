package program;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import system.Employeers;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		List<Employeers> list = new ArrayList<>();
		
		System.out.print("How many employees will be registered? ");
		int num = sc.nextInt();
		
		for(int i=0; i<num; i++) {
			System.out.println();
			System.out.println("Employeer #"+(i+1)+": ");
			
			System.out.print("Id: ");
			int id = sc.nextInt();			
			while(hasId(list, id)) {
				System.out.println("Id already taken. Try again: ");				
				id = sc.nextInt();
			}
			
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			
			System.out.println("Salary: ");
			float salary = sc.nextFloat();
			
			list.add(new Employeers(id, name, salary));
			
		}
		
		System.out.println();
		System.out.println("Enter the employee id tha will have salary increase: ");
		int id = sc.nextInt();
		Employeers emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		if(emp==null) {
			System.out.println("This id doesnt existe. ");
		}else {
			System.out.println("Enter the percente to increase: ");
			double percent = sc.nextDouble();
			emp.increaseSalary(percent);
		}
		
		System.out.println();
		System.out.println("List of employees: ");
		for (Employeers obj : list) {
			System.out.println(obj);
		}
		
		sc.close();

	}

	private static boolean hasId(List<Employeers> list, int id) {
		Employeers emp = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		return emp != null;
	}

}
