public class Main {
    public static void main(String[] args) {

        JavaDeveloperFactory javaFactory = new JavaDeveloperFactory();
        Developer javaDev = javaFactory.createDeveloper("Vladimir", 10, true);
        
        javaDev.writeCode();
        javaDev.fixCode("TypeError");


        PythonDeveloperFactory pythonFactory = new PythonDeveloperFactory();
        Developer pythonDev = pythonFactory.createDeveloper("Alexandr", 40, 1500000);

        pythonDev.writeCode();
        pythonDev.fixCode("SyntaxError");
    }
}