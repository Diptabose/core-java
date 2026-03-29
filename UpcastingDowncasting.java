class DownA {

    public void show() {
        System.out.println("Show of A");
    }

}

class DownB extends DownA {

    public void show() {
        System.out.println("Show of B");
    }
}

public class UpcastingDowncasting {

    public static void main(String[] args) {

        DownA obj = new DownB(); // This is automatically been upcasted. I.e the child class is assigned to the
                                 // parent class.
        obj.show();
        // Another inference we can make is, since B knows about A , we can assign it to
        // A.
        // In this case, the obj being a 'A' type referecne variable, has no idea of B.
        // Hence the error.
        DownB obj1 = (DownB) obj; // To solve this Downcast it
        obj1.show();
    }

}
