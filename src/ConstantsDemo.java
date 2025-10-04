public class ConstantsDemo {
    static final double PI = 3.14159;

    public static void main(String[] args) {
        System.out.println("Value of PI: " + PI);
        // PI = 3.14;  // Uncomment to see what happens
    }
}
//if i uncomment the line 6 there's a compile time error 
//cannot assign a value to final variable of PI 
//if i remove the word final its seems no error 
//cuz PI is a const that belong to the class , not to object 