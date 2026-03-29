public class WrapperClasses {
   
    

    public static void main(String[] args) {
        
        int a = 20;
        Integer wrappedA = a;   // Auto boxing. We are assigning the primitive value to the Object equivalent.
        int b = wrappedA.intValue();    // Unboxing;
        int c = wrappedA;   // Auto unboxing

        System.out.println(a);
        System.out.println(wrappedA);
        System.out.println(b);
        System.out.println(c);
    }
}
