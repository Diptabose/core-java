class A {

    public void show(){
        System.out.println("This is class A");
    }
}

class B extends A {
    public void show(){
        System.out.println("This is class B");
    }
}


class C extends A {
    public void show(){
        System.out.println("This is class C");
    }
}



public class DynamicMethodDispatch {
    

    public static void main(String[] args) {
        

        A obj = new A();
        B obj2 = new B();
        C obj3 = new C();

        // These work fine , since the methods are invoked from the respective classes.
        obj.show();
        obj2.show();
        obj3.show();

      

        // This is Dynamic Method Dispatch.
        // Eventhough the reference type of Obj is 'A', during runtime, the methods of class B and C gets invoked.
        obj = new B();
        obj.show();

        obj = new C();
        obj.show();


    }


}
