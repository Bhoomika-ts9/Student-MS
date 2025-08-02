package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {
	static private HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	static Scanner sc=new Scanner(System.in);
	
	void addStudent()
	{
		
		System.out.println("Enter Student Details");
		System.out.println("Enter Student Id");
		int id=sc.nextInt();
		System.out.println("Enter Student Name");
		String name=sc.next();
		System.out.println("Enter Student USN");
		String usn=sc.next();
		System.out.println("Enter Student Sem");
		int sem=sc.nextInt();
		System.out.println("Enter Student Email");
		String email=sc.next();
		System.out.println("Enter Student Contact");
		Long contact=sc.nextLong();
		System.out.println("Enter Department Details");
		System.out.println("Enter the department id");
		int deId=sc.nextInt();
		System.out.println("Enter Department Name");
		String deptName=sc.next();
		Dept dpt=new Dept(id, deptName);
		Student std=new Student(id, name, usn, sem, email, deId, dpt);
		if(!sms.containsKey(id))
			sms.put(id, std);
		else
			System.out.println("Student already registered");
	}
	void removestudent(int stdid)
	{
		if(sms.containsKey(stdid))
		{
			sms.remove(stdid);
		}
		else
			System.out.println("No student by that Id");
	}
	Student searchStd(int stdid)
	{
		return sms.get(stdid);	
	}
	void printStd()
	{
		System.out.println(sms);
	}
	List<Student>searchBydept(String dept){
		List<Student> l=new ArrayList<Student>();
		for(Student st:sms.values())
		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(dept))
				l.add(st);
		}
		return l;
	}
	
	
		
	public static void main(String[] args) {
		Studentregistration s=new Studentregistration();
		Scanner in=new Scanner(System.in);
		while(true) {
			System.out.println("\n1 Add Student ");
			System.out.println("2 Remove Student by Id");
			System.out.println("3 Search Student by Id ");
			System.out.println("4 Print Students ");
			System.out.println("5 Search by dept");
			System.out.println("6 Exit ");
			System.out.println("enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
			{
				s.addStudent();
				break;
			}
			case 2:
			{
				System.out.println("Enter the student Id");
				int Id=sc.nextInt();
				s.removestudent(Id);
				break;
			}
			case 3:
			{
				System.out.println("Enter the student Id to be searched");
				int id=sc.nextInt();
				Student std=s.searchStd(id);
				if(std!=null)
				{
					System.out.println(std);
				}
				else
					System.out.println("No Student Found");
				break;
			}
			case 4:
			{
				s.printStd();
				break;
			}
			case 5:
			{
				System.out.println("Enter the Department");
				String dname=in.nextLine();
				List<Student> stdl=s.searchBydept(dname);
				for(Student st:stdl)
				{
					System.out.println(st);
				}
				break;
			}
			case 6:
			{
				System.out.println("exited");
				System.exit(0);
				break;
			}
			}
			
		}

	}

}