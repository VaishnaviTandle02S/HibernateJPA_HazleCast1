package HibernateJPA_HazleCast.dao;

import HibernateJPA_HazleCast.DB.DBConnection;
import HibernateJPA_HazleCast.entity.Employee;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;
import java.util.Scanner;

public class CrudOperation implements Crud {

    Scanner sc = new Scanner(System.in);

    @Override
    public void insert() {
        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();
        System.out.println("Enter number of employees to insert: ");
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println("Enter Employee Id:");
            Integer id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Phone:");
            long phone = sc.nextLong();
            sc.nextLine();

            System.out.println("Enter Dept:");
            String dept = sc.nextLine();

            em.persist(new Employee(id, name, phone, dept));
        }

        t.commit();
        em.close();
        System.out.println("Employees Inserted Successfully!");
    }

    @Override
    public void fetchById() {

        System.out.print("Enter Employee Id to fetch: ");
        int id = sc.nextInt();

        // ----------- 1st EntityManager -----------
        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();

        // First call → Loads from DB → stored in first-level cache (+ 2nd level if enabled)
        Employee emp1 = em.find(Employee.class, id);

        if (emp1 == null) {
            em.close();
            System.out.println("Employee Not Found!");
            return;
        }
        // Print Output Only Once
        System.out.println("\n------ Employee Details (From DB) ------");
        System.out.println("ID   : " + emp1.getEmployeeId());
        System.out.println("Name : " + emp1.getEmployeeName());
        System.out.println("Phone: " + emp1.getEmployeePhoneNo());
        System.out.println("Dept : " + emp1.getEmployeeDept());
        System.out.println("------------------------------------------------");

//---------------------***************----------------------------------------------------
        // Second call within same EM → Should fetch from 1st level cache (NO DB hit)
        Employee emp3=em.find(Employee.class, id);

        if (emp3 == null) {
            em.close();
            System.out.println("Employee Not Found!");
            return;
        }
        // Print Output Only Once
        System.out.println("\n------ Employee Details (from 1st level cache) ------");
        System.out.println("ID   : " + emp3.getEmployeeId());
        System.out.println("Name : " + emp3.getEmployeeName());
        System.out.println("Phone: " + emp3.getEmployeePhoneNo());
        System.out.println("Dept : " + emp3.getEmployeeDept());
        System.out.println("------------------------------------------------");

//     ---------------------------------******************-------------------------------------------


        // Closing EM → first level cache is cleared, But second level cache remains (Hazelcast)


        System.out.print("Enter Employee Id to fetch: ");
        int kid = sc.nextInt();

        // ----------- 2nd EntityManager -----------
        EntityManager em2 = DBConnection.getEntryManagerFactory().createEntityManager();

        // Here hit should come from 2nd level Hazelcast cache, not DB (if configured correctly)
        Employee emp2 = em2.find(Employee.class, kid);

        if (emp2 == null) {
            em.close();
            System.out.println("Employee Not Found!");
            return;
        }

//        // Here hit should come from 2nd level Hazelcast cache, not DB (if configured correctly)

        // Print Output Only Once
        System.out.println("\n------ Employee Details (From 2nd level Cache) ------");
        System.out.println("ID   : " + emp2.getEmployeeId());
        System.out.println("Name : " + emp2.getEmployeeName());
        System.out.println("Phone: " + emp2.getEmployeePhoneNo());
        System.out.println("Dept : " + emp2.getEmployeeDept());
        System.out.println("------------------------------------------------");
    }


    @Override
    public void fetchAll() {
        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();

        List<Employee> list = em.createQuery("FROM Employee", Employee.class).getResultList();

        if (list.isEmpty()) {
            System.out.println("No Employees Found!");
        } else {
            System.out.println("\n===== Employee List =====");
            list.forEach(e -> System.out.println("ID: " + e.getEmployeeId()
                    + " | Name: " + e.getEmployeeName()
                    + " | Phone: " + e.getEmployeePhoneNo()
                    + " | Dept: " + e.getEmployeeDept()));
            System.out.println("=========================");
        }

        em.close();
    }

    @Override
    public void update() {
        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();
        System.out.println("Enter Employee Id to Update:");
        Integer uid = sc.nextInt();
        sc.nextLine();

        Employee e = em.find(Employee.class, uid);

        if (e != null) {
            System.out.println("Enter New Name:");
            e.setEmployeeName(sc.nextLine());

            System.out.println("Enter New Phone:");
            e.setEmployeePhoneNo(sc.nextLong());
            sc.nextLine();

            System.out.println("Enter New Dept:");
            e.setEmployeeDept(sc.nextLine());

            em.merge(e);
            t.commit();
            System.out.println("Employee Updated Successfully!");
        } else {
            System.out.println("Employee Not Found!");
            // t.rollback();
        }

        em.close();
    }

    @Override
    public void remove() {
        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();
        EntityTransaction t = em.getTransaction();

        t.begin();
        System.out.println("Enter Employee Id to Delete:");
        Integer rid = sc.nextInt();

        Employee e = em.find(Employee.class, rid);

        if (e != null) {
            em.remove(e);
            t.commit();
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
            // t.rollback();
        }

        em.close();
    }
}

