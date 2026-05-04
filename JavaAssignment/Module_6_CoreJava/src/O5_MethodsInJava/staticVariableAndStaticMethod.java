package O5_MethodsInJava;

class College {

    static String collegeName = "Bardoli College"; // static variable

    static void showCollege() {               // static method
        System.out.println(collegeName);
    }
}

public class staticVariableAndStaticMethod {
    public static void main(String[] args) {

        College.showCollege();   
        System.out.println(College.collegeName);
    }
}
