// Every object in java extends the Object class
// The object class provides the default implemenation of toString, equals, hashCode.



// Since it is inheritance we can override the methods.


class ObjA {
    public int a = 10;

    public String toString(){
        return this.getClass().getName() + "@" + "Variable Value: "+ this.a  ;
    }
}






public class ObjectClass {


    
    public static void main(String[] args) {
       Object obj = new Object();
       ObjA a = new ObjA();
       System.out.println(a);
    
    }
        

    
}
