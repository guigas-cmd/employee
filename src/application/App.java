package application;
import entities.EmployeeC;
import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        EmployeeC employee = new EmployeeC();
        
        System.out.print("Name: ");
        employee.name = sc.nextLine();

        System.out.print("Gross salary: ");
        employee.grossSalary = sc.nextDouble();

        System.out.print("Tax: ");
        employee.tax = sc.nextDouble();


        // first output
        // employe
        System.out.printf("Employe: %s , %.2f" ,employee.name, employee.netSalary());
        System.out.println();

        // increase salary
        System.out.print("Which percentage to increase salary? ");
        double percentage = sc.nextDouble();
        employee.increaseSalary(percentage);

        //update data
        System.out.println("updated data: " + employee);




        sc.close();
    }
}
