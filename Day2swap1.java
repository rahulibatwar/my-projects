public class Day2swap1 {
  public static void main(String[] args) {
    int A = 10;
    int B = 20;
    System.out.println("Before swapping: A = " + A + ", B = " + B);
    // Swapping logic
    A = A + B;
    B = A - B;
    A = A - B;

    System.out.println("After swapping: A = " + A + ", B = " + B);
  }  
}
