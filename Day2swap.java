public class Day2swap {
  public static void main(String[] args) {
    int A = 10;
    int B = 20;
    int temp;   
    System.out.println("Before swapping: A = " + A + ", B = " + B);
    
    // Swapping logic
    temp = A;
    A = B;
    B = temp;
    
    System.out.println("After swapping: A = " + A + ", B = " + B);
  }  
}
