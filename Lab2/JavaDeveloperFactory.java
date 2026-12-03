public class JavaDeveloperFactory implements DeveloperFactory {
    public Developer createDeveloper(String name, int experience, boolean atWork) {
        return new JavaDeveloper(name, experience, atWork);
    }

    @Override
    public Developer createDeveloper() {
        return new JavaDeveloper("Default", 0, true);
    }
}