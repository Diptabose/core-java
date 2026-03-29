class AnonA {

    public void show() {
        System.out.println("This is class A");
    }

}


// Now the question is , if we just have to change the behaviour of the show method, why do we even need a new class which inherits our parent class. Instead we can create a Anonymous class.
class AnonB extends AnonA {

    @Override
    public void show() {
        System.out.println("This is class B");
    }

}





public class AnonymousClasses {
    
    public static void main(String[] args) {
        AnonA obj = new AnonA();
        obj.show();

        AnonB obj2 = new AnonB();
        obj2.show();

        // Anonymous class
        AnonA obj3 = new AnonA(){
            public void show(){
                System.out.println("Show from the anonymous class");
            }
        };
        obj3.show();
    }
}
