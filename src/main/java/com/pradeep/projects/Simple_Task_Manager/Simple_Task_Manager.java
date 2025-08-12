package com.pradeep.projects.Simple_Task_Manager;

import java.util.LinkedList;
import java.util.Scanner;

public class Simple_Task_Manager {
	
	public static void main(String[] args) {
		LinkedList<String>tasks = new LinkedList<>();
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("\n=== Task Management System ===");
			System.out.println("1. Add Task");
			System.out.println("2. View All Tasks");
			System.out.println("3. Mark Task As Done");
			System.out.println("4. Remove All Completed Tasks");
			System.out.println("0. Exit");
			System.out.println("Please Enter Your Choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				System.out.println("Enter Task Name: ");
				String task = sc.nextLine();
				tasks.addLast(task);
				System.out.println("✅"
						+ " Task added successfully.");
                break;
                
			case 2:
				if(tasks.isEmpty()) {
					System.out.println("No Tasks to display.");
				}else {
					System.out.println("Your Tasks: ");
					for(int i=0; i<tasks.size(); i++) {
						System.out.println((i + 1) + ". " + tasks.get(i));
					}
				}
				break;
				
			case 3:
				if(tasks.isEmpty()) {
					System.out.println("No tasks to mark as done");
				}else {
					System.out.println("Enter task number to mark as done: ");
					int taskNum = sc.nextInt();
					if(taskNum>=1 && taskNum<=tasks.size()) {
						String completedTask = tasks.get(taskNum-1) + " (Done)";
						tasks.set(taskNum-1, completedTask);
						System.out.println("Task marked as done.");
					}else {
						System.out.println(" Invalid task number.");
					}
				}
				break;
				
			case 4:
				tasks.removeIf(t-> t.endsWith("(Done)"));
				System.out.println("Completed tasks removed");
				break;
				
			case 0:
				System.out.println("Existing task Manager . . . .");
				
			default:
                System.out.println("❌ Invalid choice. Try again.");
			}
			
		}while(choice !=0);
		sc.close();
	}
	
	

}
