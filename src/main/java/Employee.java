public class Employee {
    private int id;
    private String name;
    private double hoursWorked;
    private double payRate;

    public Employee(int id, String name, double hoursWorked, double payRate){
        this.id =id;
        this.name = name;
        this.hoursWorked=hoursWorked;
        this.payRate=payRate;
    }
    public double getGrossPay();
        return hourWorked * payRate;
}
public int getId(){return id; }
public String getName(){return name;}


