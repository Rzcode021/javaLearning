
class A{
    void f1(){
        System.out.println("hello!");
    }
}

class B extends A {
    void f2(){
        System.out.println("hello 2");

    }

}

class C{
    public static void main(String[] args) {
        B obj = new B();
        obj.f1();
        obj.f2();
    }
}
