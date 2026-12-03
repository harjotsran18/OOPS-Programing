import java.util.Scanner;

public class employee {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int employeeId = scan.nextInt();
        scan.nextLine();   // Clear the newline

        System.out.print("Enter Employee Name: ");
        String employeeName = scan.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = scan.nextDouble();

        double pf = salary * 0.10;

        System.out.println("\n----- Employee Details -----");
        System.out.println("Employee ID    : " + employeeId);
        System.out.println("Employee Name  : " + employeeName);
        System.out.println("Salary         : " + salary);
        System.out.println("PF (10%)       : " + pf);

        scan.close();
    }
}