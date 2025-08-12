package CreationalDesignPattern.Prtotype;

public class PrototypeDemo {
    public static void main(String[] args) {
        // Original object
    Employee original = new Employee("Tejas","SDE");

    //clone object
    Employee clone = (Employee) original.clone();
    // Modify clone
    clone.setDepartment("Senior SDE");

    original.showDetails();
    clone.showDetails();
    }
}
