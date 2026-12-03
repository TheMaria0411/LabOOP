public class PythonDeveloper implements Developer {
    private String name;
    private int workingHoursWeek;
    private int salary;

    public PythonDeveloper(String name, int workingHoursWeek, int salary) {
        this.name = name;
        this.workingHoursWeek = workingHoursWeek;
        this.salary = salary;
    }

    @Override
    public boolean ifAtWork() {
        if (workingHoursWeek > 0) {
            System.out.println(name + " is working " + workingHoursWeek + " hours/week");
            return true;
        }
        else {
            System.out.println(name + " is on vacation ");
            return false;
        }
    }
    
    @Override
    public void writeCode() {
        if (workingHoursWeek == 0) System.out.println(name + " is absent ");
        else System.out.println(name + " writing python code");
    }

    @Override
    public void fixCode(String errorName) {
        if (workingHoursWeek == 0) System.out.println(name + " is absent and can't fix " + errorName);
        else System.out.println(name + " is fixing " + errorName);
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            System.out.println("Error: name is empty");
            return;
        }
        this.name = name;
    }

    public int getWorkingHoursWeek() {
        return workingHoursWeek;
    }

    public void setWorkingHoursWeek(int workingHoursWeek) {
        if (workingHoursWeek < 0 || workingHoursWeek > 168) System.out.println("Error: 0 < workinHoursWeek < 168");
        this.workingHoursWeek = workingHoursWeek;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        if (salary < 0) System.out.println("Error: salary must be > 0");
        this.salary = salary;
    }
}