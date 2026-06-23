package in.kce.main;

import java.util.Scanner;

import in.kce.service.EmployeeService;

public class TestEmployee {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);


		System.out.println("Employee Management");
		System.out.println("1. Store Employee");
		System.out.println("2. Update Employee");
		System.out.println("3. Fetch one Employee");
		System.out.println("4. Fetch All Employee");
		System.out.println("5. Delete Employee");


		System.out.println("Enter option:");

		int option = sc.nextInt();



		switch(option) {


		case 1: {


			System.out.println("Enter Employee Id:");
			int empId = sc.nextInt();


			System.out.println("Enter Employee Name:");
			String empName = sc.next();


			System.out.println("Enter Designation:");
			String designation = sc.next();



			EmployeeService employeeService =
					new EmployeeService();



			boolean result =
			employeeService.saveEmployee(
					empId,
					empName,
					designation
					);



			if(result) {

				System.out.println("Employee Stored Successfully");

			}
			else {

				System.out.println("Employee Not Stored");

			}


			break;

		}



		case 2: {


			System.out.println("Update Employee");

			break;

		}



		case 3: {


			System.out.println("Fetch One Employee");

			break;

		}



		case 4: {


			System.out.println("Fetch All Employee");

			break;

		}



		case 5: {


			System.out.println("Delete Employee");

			break;

		}



		default:


			System.out.println("Invalid Option");


		}


		sc.close();

	}

}