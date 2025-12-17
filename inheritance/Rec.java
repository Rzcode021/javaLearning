class shape{
    int l = 10;
    int b = 20;

}

class Rec extends shape{
    void f1(){
        System.out.println("Area of the Rectangle: " + l*b);
    }

    public static void main(String[] args) {
        Rec obj = new Rec();
        obj.f1();
    }
}


