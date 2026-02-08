package in.toolforfree;

public class Practice {// this is called class
    String color;// instance variable
    String name;
    float price;
    static  int rahul = 232;
    Practice(){// this is called constructor
        color = "black";
        name = "BMW";
        price = 3000;

    }

    @Override
    public String toString() {// this is toString()
        return "Practice{" +
                "color='" + color + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
    public static int addtion(int a, int b){//This is called method
        int c = a + b;

        return c;
    }
    static void main(String[] args) {
        Practice pc = new Practice();
        System.out.println(pc.color);
        System.out.println(addtion(2323,232323));
    }

}

