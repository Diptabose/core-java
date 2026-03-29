abstract class AbstractA {

    /**
     * Abstract classes can't be instantiated.
     * All the missing methods must be implemented in the child class.
     * If the child class doesn't implement all the missing methods, then the child class must also be declared as abstract.
    */
    public abstract void show();

}




// If this class needs to have abstrac methods, then it has to be declared as abstract.
class AbstractB extends AbstractA {


    @Override
    public void show() {

        System.out.println("Show is overrided from the abstract class");
    }

    
}






public class AbstractKeyword {
    
    public static void main(String[] args) {
        B b = new B();
        b.show();
    }


}
