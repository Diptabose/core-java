public class Loops {

    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            System.out.println(i);
        }

        System.out.println("------------While Loop--------------");
        int j = 5;
        while (j >= 0) {
            System.out.println(j);
            j--;
        }

        System.out.println("------------Do While Loop--------------");
        int k = -1;
        do {
            // Execute atleast once and then check the condition.
            System.out.println(k);
            k--;
        } while (k >= 0);
    }





    

}
