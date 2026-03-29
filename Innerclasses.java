class Outer {

    int a = 30;

    class Inner {

        public void show() {
            System.out.println("This is class B");
        }
    }


}





public class Innerclasses {
    public static void main(String[] args) {
        Outer a = new Outer();
        System.out.println(a.a);
        // How to create the inner class.
        Outer.Inner b = a.new Inner();
        b.show();
    }
}
