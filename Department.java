package lab2;
import java.util.ArrayList;
import java.util.List;

class Department {
    private String departmentName;
    private List<Employee> employeesInDepartment = new ArrayList<>();
    private Employee bossOfDepartment;

    public Employee getBossOfDepartment() {
        return bossOfDepartment;
    }

    public void printOfEmployees(){
        for(int i = 0; i< employeesInDepartment.size(); i++){
            System.out.println(employeesInDepartment.get(i));
        }
    }
    public void setBossOfDepartment(Employee bossOfDepartment) {
        this.bossOfDepartment = bossOfDepartment;
    }

    public void setEmployeesInDepartment(List<Employee> employeesInDepartment) {
        this.employeesInDepartment = employeesInDepartment;
    }

    public List<Employee> getEmployeesInDepartment() {
        return employeesInDepartment;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void addEmployeeToDepartment(Employee employee){
        if (employee!=null){
            employeesInDepartment.add(employee);
        }
    }

    public Department(String departmentName) {
        this.departmentName = departmentName;
    }

    @Override
    public String toString() {
        return "Все сотрудники отдела " + departmentName + " : " + employeesInDepartment;
    }
}
