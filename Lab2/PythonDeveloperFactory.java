public class PythonDeveloperFactory implements DeveloperFactory {
    public Developer createDeveloper(String name, int workingHoursWeek, int salary) {
        return new PythonDeveloper(name, workingHoursWeek, salary);
    }

    @Override
    public Developer createDeveloper() {
        return new PythonDeveloper("Default", 1, 1);
    }
}