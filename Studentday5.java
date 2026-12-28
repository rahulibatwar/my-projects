public class Studentday5 {
int rollno;
String name;
void disply() {
    System.out.println(rollno + " " + name);
}
 public static void main(String args[]) {
    Studentday5 s1 = new Studentday5();
    Studentday5 s2 = new Studentday5();
    s1.rollno = 001;
    s1.name = "Rahul";
    s2.rollno = 002;
    s2.name = "Rohit";
    s1.disply();
    s2.disply();
}
}