package zad15;

public class Developer extends Employee{
    private double baseSalary;

    public Developer(
            String name,
            double baseSalary
    ) {
        super(name, baseSalary);
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary();
    }
}
