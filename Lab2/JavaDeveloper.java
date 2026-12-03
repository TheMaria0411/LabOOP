public class JavaDeveloper implements Developer {
    private String name;
    private int experience;
    private boolean atWork;

    public JavaDeveloper(String name, int experience, boolean atWork) {
        this.name = name;
        this.experience = experience;
        this.atWork = atWork;
    }

    @Override
    public boolean ifAtWork(){
        if (!atWork) {
            System.out.println(name + " not at work ");
            return false;
        }
        else {
            System.out.println(name + " is working");
            return true;
        }
    }

    @Override
    public void writeCode() {
        if (!atWork) System.out.println(name + " is absent ");
        else System.out.println(name + " writing Java code");
    }

    @Override
    public void fixCode(String errorName) {
        if (!atWork) System.out.println(name + " is absent and can't fix " + errorName);
        else System.out.println(name + " is fixing " + errorName);
    }

    public String getName() { 
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            System.out.println("Error: name is empty");
            return;
        }
        this.name = name;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        if (experience >= 0) this.experience = experience;
        else System.out.println("Error: experience must be >= 0");
    }

    public boolean getAtWork() {
        return atWork;
    }
    
    public void setAtWork(boolean atWork) {
        this.atWork = atWork;
    }
}