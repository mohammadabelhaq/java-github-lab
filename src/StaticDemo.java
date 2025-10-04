class Counter {
    static int count = 0;

    Counter() {
        count++;
    }

    static void printCount() {
        System.out.println("Count = " + count);
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        Counter.printCount(); // Expected Count = 3
        System.out.println("Access via object: " + c1.count);
    }
}

//every time a new  cnt obj is created , the constructor increases cnt by one , after 3 object cnt = 3 
//yes can access 
//no difference in value