package JDBC.MiniProject.DTO;

public class EmployeeDTO {
    private String userName;
    private String password;
    private String fullName;
    private String address;
    private int salary;

    public EmployeeDTO () {

    }

    public EmployeeDTO(String userName, String password, String fullName, String address, int salary) {
        this.userName = userName;
        this.password = password;
        this.fullName = fullName;
        this.address = address;
        this.salary = salary;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
