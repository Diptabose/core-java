enum Status {
    Running, Idle, Aborted
}

/**
 * Enums are also classes in java.
 * The declared values are the objects of the enum class.
 * By default enums are integer constants.
 * We can customise the behaviour as well.
 */

enum StatusMod {

    Running("running"),
    Idle("idle"),
    Aborted("aborted");

    private String message;

    StatusMod(String message) {
        this.message = message;
    }

    public String showMessage(){return this.message;}

}

public class Enums {

    public static void main(String[] args) {
        System.out.println(Status.Running.ordinal());


        StatusMod values[] = StatusMod.values();

        for(StatusMod sm : values){
            System.out.println("The value is " + sm.name() + " "+sm.showMessage()+" "+ sm.ordinal()+" "+ sm.toString());
        }



    }

}
