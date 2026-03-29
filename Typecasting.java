public class Typecasting {
    public static void main(String[] args) {
        


        // Learn this once and for all


        // Int is a big box, it can hold more values than byte.
        // So a byte can be assigned to the int;


        int a = 257;
        byte b = 127;

        a= b;// Number will be assigned
        System.out.println(a);


        int p = 257;
        byte q = 17;
        q=(byte)p; // Can't convert from int to byte
        // If i tried to convert it, it will do a modulo operation on the size of the recipient.
        // Here it is byte so 8 bits. 257 % 256 = 1
        // If it had been short - then 65537% 65536
        System.out.println(q);

    }
}
