import java.sql.SQLOutput;

public class StudenClass {
    String name;
    String StudentClassName;
    int age;
     StudenClass(String name, String StudentClassName, int age){
        this.name = name;
        this.StudentClassName = StudentClassName;
        this.age = age;

    }

    @Override
    public String toString() {
        return "StudenClass{" +
                "name='" + name + '\'' +
                ", StudentClassName='" + StudentClassName + '\'' +
                ", age=" + age +
                '}';
    }

    static void main(String[] args) {
        StudenClass s1 = new StudenClass("Rahul","2ndyear",21);
        StudenClass s2 = new StudenClass("Rahul","2ndyear",21);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s2);

    }

}
