
    String name, sec;
    String phone;

    void display_Info(){
        System.out.println("ID: " + id + "\nAge: " + age);
        System.out.println("Name: " + name +  "\nSec: " + sec);
        System.out.println("Phone: " + phone + "\n");
    }
}

public class Main {
    public static void main(String[] args){
        Student s1 = new Student();
        
        s1.age = 18;
        s1.id  = 171;
        s1.name = "Ibrahim";
        s1.sec = "CSE";
        s1.phone + "9346647419";

        s1.display_Info();

    }
}

