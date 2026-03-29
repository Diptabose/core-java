/**
 *  Interfaces of 3 types
 * 1) Normal
 * 2) Functional
 * 3) Marker
 * 
 * 
 * Interfaces have by default public abstract methods. The variables in them are public static final.
 */



interface Printable {

    void print(); // We need not write theh public abstract

}

interface Clonables {
    Object clone();
}


// Interfaces extends other interfaces.
interface Combiner extends Clonables , Printable {

}


// Classes implements interfaces.
class  A implements Printable, Clonables {

    public void print(){
        System.out.println("Printing");
    }

    public Object clone(){
        System.out.println("Cloning");
        return 10;
    }

}




// Functional interface

interface Showable{
    void show();
}




public class Interfaces {
 
    
    public static void main(String[] args) {
        
        // This is the long form of the creating an anonymous class from the functional interface.
        Showable show = new Showable(){
            public  void show(){
                System.out.println("Giving a new impl");
            }
        };

        show.show();





        Showable showOne = ()-> System.out.println("Hello shorter syntax impl");
        showOne.show();


    }

}
