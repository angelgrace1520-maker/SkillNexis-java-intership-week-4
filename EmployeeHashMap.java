
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EmployeeHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> employees = new HashMap<Integer, String>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter employee name: ");
            String name = sc.nextLine();

            employees.put(id, name);
        }

        System.out.println("\nEmployee Details:");
        for (Map.Entry<Integer, String> e : employees.entrySet()) {
            System.out.println(e.getKey() + " - " + e.getValue());
        }

        sc.close();
    }
}
