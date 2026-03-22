package com.qsp.student_management_system.controller;

import java.util.List;
import java.util.Scanner;

import com.qsp.student_management_system.dao.StudentDao;
import com.qsp.student_management_system.entity.Student;

public class StudentController {

	public static void main(String[] args) {
		
		//create StudentDao object to call the dao layer9
		
		StudentDao dao=new StudentDao();
		Scanner sc=new Scanner(System.in);
		
		
		while(true) {
		
		System.err.println("WELCOME TO STUDENT-MANAGEMENT-SYSTEM");
		System.out.println("-----------------------------------");
		
		
		System.out.println("1.for insert student record");
		System.out.println("2.for fetch all student record");
		System.out.println("3.for fetch student based on id ");
		System.out.println("4.for update student record");
		System.out.println("5.for delete the student based on id");
		System.out.println("6.for exit from application");
		System.out.println("------------------------------------");
		System.out.println("please enter your choice");
		
		int choice=sc.nextInt();
		
		
		switch(choice) {
		case 1:{
			System.out.println("please enter id");
			
			int id=sc.nextInt();
			
			sc.nextLine();
			
			System.out.println("please enter the name");
			String name=sc.nextLine();
			
			System.out.println("please enter the age");
			int age=sc.nextInt();
			sc.nextLine();
			
			System.out.println("please enter the email");
			String email=sc.nextLine();
			
			System.out.println("please enter the gender");
			String gender=sc.next();
			
			
			//put the data into the student object
			
			Student std=new Student();
			
			std.setId(id);
			std.setName(name);
			std.setAge(age);
			std.setEmail(email);
			std.setGender(gender);
			
			
			
			boolean b=dao.saveStudent(std);
			
			if(b) {
				System.out.println("data is inserted successfully");
			}
			else {
				System.out.println("data is not inserted ");
			}
			
			break;
		
		}
		
		case 2:{
			
			List<Student> std=dao.getAllStudent();
			for (Student s:std) {
				System.out.println("STD:"+s.getId());
				System.out.println("NAME:"+s.getName());
				System.out.println(":AGE"+s.getAge());
				System.out.println("EMAIL:"+s.getEmail());
				System.out.println("GENDER:"+s.getGender());
				System.out.println("-------------------------");
				
			}
			break;
			
		}
		
		case 3:{
			System.out.println("please enter id");
			int sid=sc.nextInt();
			Student s=dao.getStudentByID(sid);
			System.out.println("STD:"+s.getId());
			System.out.println("NAME:"+s.getName());
			System.out.println(":AGE"+s.getAge());
			System.out.println("EMAIL:"+s.getEmail());
			System.out.println("GENDER:"+s.getGender());
			
			System.out.println("-------------------------");
			
			break;
		}
		
		case 5:{
			System.out.println("please enter a valid id");
			int id=sc.nextInt();
			
			boolean b=dao.deleteStudentById(id);
			
			if(b) {
				System.out.println("data is deleted.....");
			}
			else {
				System.out.println("given id is not found");
			}
			break;
		}
		
		case 4:{
			System.out.println("please id to updte records:");
			int id=sc.nextInt();
			
			sc.nextLine();
			System.out.println("enter name:");
			String name=sc.nextLine();
			
			boolean b=dao.updateStudentRecord(id, name);
			
			if(b) {
				System.out.println("record is updated");
			}
			else {
				System.out.println("record not found");
			}
			break;
			
			}
		case 6:{
			
			System.out.println("Thanks");
			System.exit(0);
		}
		}
		
		}

	}

}
