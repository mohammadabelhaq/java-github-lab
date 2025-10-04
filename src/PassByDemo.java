class Box {
    int value;
    Box(int v) { value = v; }
}

public class PassByDemo {

    static void changePrimitive(int x) {
        x = 100;
    }

    static void changeObject(Box b) {
        b.value = 100;
    }

    public static void main(String[] args) {
        int num = 50;
        Box box = new Box(50);

        changePrimitive(num);
        changeObject(box);

        System.out.println("num = " + num);       // 50 
        System.out.println("box.value = " + box.value); // 100
    }
}

//num =50 
//box.value = 100 
//java passes primitive value by copy , so the changes dont affect the orginal vari 
//for objects java passes a copy of the refrence 
