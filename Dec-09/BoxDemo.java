class Box {
    double length;
    double breadth;
    double height;
    public void displayVolume(){
        double volume = length * breadth * height;
        System.out.println("Volume: "+volume);
    }
}

public class BoxDemo {
    public static void main(String[] args) {
        Box box1 = new Box();
        Box box2 = new Box();
        Box box3 = new Box();
        box1.length = 5.0;
        box1.breadth = 3.0;
        box1.height = 2.0;
        box1.displayVolume();
        box2.length = 10.0;
        box2.breadth = 6.0;
        box2.height = 4.0;
        box2.displayVolume();
        box3.length = 15.0;
        box3.breadth = 9.0;
        box3.height = 6.0;
        box3.displayVolume();
    }
}
