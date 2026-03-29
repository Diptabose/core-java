public class Strings {
    public static void main(String[] args) {
        


        // Since String is a class, the object is created in the heap memory.
        // Here the JVM uses a special String constant pool. If the string is already present in the pool, it returns the reference of that string.
        String name= "Bose";
        String nameOne = "Bose";


        System.out.println(name==nameOne);
        System.out.println(name.equals(nameOne));

        // Strings are immutable by default.
        // Now a new entry is made to the string constant pool with "Bose Kiko".
        // The earlier memory reference i.e Bose can now be GC'd
        name += " Kiko";
        System.out.println(name);


        // To deal with mutable string we have StringBuffer and StringBuilder.
        // Both are same, just that StringBuffer is thread safe.
        // StringBuilder is faster than StringBuffer.


        StringBuffer sb = new StringBuffer("Hello World");

        sb.append("bose");
        System.out.println("The string is "+ sb.toString());

       System.out.println(sb.capacity());
       System.out.println(sb.charAt(0));
       System.out.println(sb.indexOf("bo"));

       sb.deleteCharAt(2);
       System.out.println(sb.toString());

       sb.insert(2, "lol");
       System.out.println(sb.toString());

       System.out.println(sb.lastIndexOf("lol"));


       sb.repeat("lol", 4);
       System.out.println(sb.toString());

       sb.reverse();
       System.out.println(sb.toString());

       sb.setCharAt(0, 'a');
       System.out.println(sb.toString());


       System.out.println(sb.substring(0, 4)); // End exclusive
       System.out.println(sb.subSequence(0, 4)); // End exclusive

  
    }
}
