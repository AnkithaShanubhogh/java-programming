import java.util.Scanner;
class Student{
	private String usn;
	private String name;
	private String branch;
	private String phone;

	public Student(String usn,String name,String branch,String phone){
		this.usn=usn;
		this.name=name;
		this.branch=branch;
		this.phone=phone;
	}

	public String getUsn(){ return usn;}
	public String getName(){ return name;}
	public String getBranch(){ return branch;}
	public String getPhone(){return phone;}
}

public class StudentDemo{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of students:");
		int n=sc.nextInt();
		sc.nextLine();
		Student[] students=new Student[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter details of student"+(i+1)+":");
			System.out.println("USN:");
			String usn=sc.nextLine();
			System.out.println("Branch:");
			String branch=sc.nextLine();
			System.out.println("Name:");
			String name=sc.nextLine();
			System.out.println("Phone:");
			String phone=sc.nextLine();
			students[i]=new Student(usn,name,branch,phone);
		}
		System.out.println("\n"+String.format("%-12s%-15s%-10s%-15s","USN","Name","Branch","Phone"));
		System.out.println("-------------------------------------------------------------------");
		for(Student s: students){
			System.out.println(String.format("%-12s%-15s%-10s%-15s",s.getUsn(),s.getName(),s.getBranch(),s.getPhone()));
		}
		sc.close();
	}
}