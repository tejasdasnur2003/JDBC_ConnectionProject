package com.App;

import java.sql.SQLException;
import java.util.Scanner;

import com.DaoPackage.EmployeeDao;
import com.Entity.Employee;

public class App {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		/*EmployeeDao ed=new EmployeeDao();
		ed.createTable(); */                    //for table creation
		
		/*EmployeeDao e1=new EmployeeDao();
		
		Employee emp1=new Employee();
		emp1.setEid(202);          //set value using Setter Method  insert query
		emp1.setEname("Sai");
		emp1.setEsalary(86990);
		emp1.setEcontact(13560);
		e1.insert(emp1);  
		*/
		
		
		/*Employee emp2 =new Employee(101,"Ram",8.9,12345678);
		e1.update(emp2,201);
		*/
		
		//e1.getSingleData(201);
		Scanner sc=new Scanner(System.in);
		EmployeeDao ed=new EmployeeDao();
		boolean flag=true;
		while(flag)
		{
			System.out.println("Select Any Option From Below: ");
			System.out.println("1] Add Employee ");
			System.out.println("2] Edit Employee ");
			System.out.println("3] Show Single Data of Employee  ");
			System.out.println("4] Fire Employee ");
			System.out.println("5] Show All Data of  Employee ");
			System.out.println("6] Exit \n");
			System.out.println("Enter the Option:  ");
			int choice=sc.nextInt();
			switch(choice)
			{
				case 1:	
					System.out.println("Enter EID : ");
					int id1=sc.nextInt();
					
			
					System.out.println("Enter ENAME : ");
					String name1=sc.next();
				
					System.out.println("Enter ESALARY : ");
					double sal1=sc.nextDouble();
				
					System.out.println("Enter ECONTACT : ");
					long con1=sc.nextLong();
					System.out.println(" ");
			
					Employee emp1=new Employee(id1,name1,sal1,con1);
					ed.insert(emp1);
					System.out.println("Employee is Added");
					System.out.println("\n");
				break;
				case 2:
					System.out.println("Enter EID : ");
					int newId=sc.nextInt();
					
			
					System.out.println("Enter ENAME : ");
					String newName=sc.next();
				
					System.out.println("Enter ESALARY : ");
					double newSal=sc.nextDouble();
				
					System.out.println("Enter ECONTACT : ");
					long newCont=sc.nextLong();
			
					Employee newEmp=new Employee(newId,newName,newSal,newCont);
					ed.update(newEmp,newId);
					System.out.println("Data is  Updated.... ");
					System.out.println("\n");
					break;
				case 3:
					int SingleId=sc.nextInt();
					//Employee singleEmp=new Employee(id);
					ed.getSingleData(SingleId);
					System.out.println("Single Employee Data... ");
					System.out.println("\n");
					break;
				case 4:
					int fireEmpId=sc.nextInt();
					ed.deleteData(fireEmpId);
					System.out.println("Employee Has been Fired... ");
					System.out.println("\n");
					break;
					
				case 5:
					System.out.println("Employee Data: ");
					ed.showData();
					System.out.println("\n\n"
							+ "");
					break;
				case 6: 
					flag=false;
				break;


			}

		}
		
	}

}
