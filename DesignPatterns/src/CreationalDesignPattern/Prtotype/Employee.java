package CreationalDesignPattern.Prtotype;


public class Employee  implements Prototype{

    private String name;
    private String department;

    public Employee(String name,
                    String department){
        this.name = name;
        this.department = department;
    }
    // Copy Constructor for deep cloning
    public Employee(Employee employee){
        this.name = employee.name;
        this.department = employee.department;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public Prototype clone() {
        return new Employee(this); // Create a copy using copy constructor
    }

    public void showDetails(){
        System.out.println("Name: " +name+ ", Department: " + department);
    }
}
