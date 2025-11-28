package HibernateJPA_HazleCast.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Cacheable
// Enables 2nd level cache
@Cache(
        usage = CacheConcurrencyStrategy.READ_WRITE,
        region = "hibernate") // Must match <map name="hibernate"> in hazelcast.xml
@Table(name = "Employee")
public class Employee {

    @Id
    @Column(name = "employee_id")
    private Integer employeeId;

    @Column(name = "employee_name")
    private String employeeName;

    @Column(name = "employee_phone_no")
    private Long employeePhoneNo;

    @Column(name = "employee_dept")
    private String employeeDept;

    // Default constructor required by JPA/Hibernate
    public Employee() {}

    public Employee(Integer employeeId, String employeeName, Long employeePhoneNo, String employeeDept) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeePhoneNo = employeePhoneNo;
        this.employeeDept = employeeDept;
    }

    // Getters & Setters
    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Long getEmployeePhoneNo() {
        return employeePhoneNo;
    }

    public void setEmployeePhoneNo(Long employeePhoneNo) {
        this.employeePhoneNo = employeePhoneNo;
    }

    public String getEmployeeDept() {
        return employeeDept;
    }

    public void setEmployeeDept(String employeeDept) {
        this.employeeDept = employeeDept;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", employeePhoneNo=" + employeePhoneNo +
                ", employeeDept='" + employeeDept + '\'' +
                '}';
    }
}
