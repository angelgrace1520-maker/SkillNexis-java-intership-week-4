
import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> employees = new ArrayList<String>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee name: ");
            employees.add(sc.nextLine());
        }

        System.out.println("\nEmployee Names:");
        for (String name : employees) {
            System.out.println(name);
        }

        sc.close();
    }
}
