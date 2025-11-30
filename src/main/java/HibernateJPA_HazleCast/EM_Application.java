package HibernateJPA_HazleCast;

import HibernateJPA_HazleCast.dao.CrudOperation;
import java.util.Scanner;

public class EM_Application {

    public static void main(String[] args) {

        CrudOperation crud = new CrudOperation();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==============================");
            System.out.println(" Hi User, Let's Perform CRUD ");
            System.out.println("==============================");
            System.out.println("1 → Add Employee");
            System.out.println("2 → Fetch Employee By ID");
            System.out.println("3 → Fetch All Employees");
            System.out.println("4 → Update Employee");
            System.out.println("5 → Delete Employee");
            System.out.print("Select an option: ");

            int n = sc.nextInt();

            switch (n) {
                case 1:
                    crud.insert();
                    break;
                case 2:
                    crud.fetchById();
                    break;
                case 3:
                    crud.fetchAll();
                    break;
                case 4:
                    crud.update();
                    break;
                case 5:
                    crud.remove();
                    break;
                default:
                    System.out.println("Invalid Choice — Try Again!");
            }
        }
    }
}
