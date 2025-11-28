package HibernateJPA_HazleCast.dao;

import HibernateJPA_HazleCast.DB.DBConnection;
import HibernateJPA_HazleCast.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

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

        for(int i=0;i<count;i++){
            System.out.println("Enter Employee Id:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Phone:");
            long phone = sc.nextLong();
            sc.nextLine();

            System.out.println("Enter Dept:");
            String dept = sc.nextLine();

            em.persist(new Employee(id,name,phone,dept));
        }

        t.commit();
        em.close();
        System.out.println(" Employees Inserted Successfully!");
    }



    @Override
    public void fetchById() {

        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();

        System.out.println("Enter Employee Id to fetch:");
        int id = sc.nextInt();

        Employee e = em.find(Employee.class,id);

        if(e != null){
            System.out.println("\n------ Employee Details ------");
            System.out.println("ID    : "+e.getEmployeeId());
            System.out.println("Name  : "+e.getEmployeeName());
            System.out.println("Phone : "+e.getEmployeePhoneNo());
            System.out.println("Dept  : "+e.getEmployeeDept());
            System.out.println("------------------------------");
        }else{
            System.out.println(" Employee Not Found!");
        }

        em.close();
    }



    @Override
    public void fetchAll() {

        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();

        List<Employee> list = em.createQuery("FROM Employee", Employee.class).getResultList();

        if(list.isEmpty()){
            System.out.println(" No Employees Found!");
        }else{
            System.out.println("\n===== Employee List =====");
            list.forEach(e ->
                    System.out.println("ID: "+e.getEmployeeId()+" | Name: "+e.getEmployeeName()+
                            " | Phone: "+e.getEmployeePhoneNo()+" | Dept: "+e.getEmployeeDept()));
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
        int id = sc.nextInt();
        sc.nextLine();

        Employee e = em.find(Employee.class,id);

        if(e != null){
            System.out.println("Enter New Name:");
            e.setEmployeeName(sc.nextLine());

            System.out.println("Enter New Phone:");
            e.setEmployeePhoneNo(sc.nextLong());
            sc.nextLine();

            System.out.println("Enter New Dept:");
            e.setEmployeeDept(sc.nextLine());

            em.merge(e);
            t.commit();
            System.out.println(" Employee Updated Successfully!");

        }else{
            System.out.println(" Employee Not Found!");
            t.rollback();
        }

        em.close();
    }



    @Override
    public void remove() {

        EntityManager em = DBConnection.getEntryManagerFactory().createEntityManager();
        EntityTransaction t = em.getTransaction();
        t.begin();

        System.out.println("Enter Employee Id to Delete:");
        int id = sc.nextInt();

        Employee e = em.find(Employee.class,id);

        if(e != null){
            em.remove(e);
            t.commit();
            System.out.println(" Employee Deleted Successfully!");
        }else{
            System.out.println(" Employee Not Found!");
            t.rollback();
        }

        em.close();
    }
}
