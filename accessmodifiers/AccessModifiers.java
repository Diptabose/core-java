package accessmodifiers;

public class AccessModifiers {

    int defaultModifier = 50;
    public int publicModifier = 30;
    protected int protectedModifier = 20;
    private int privateModifier = 10;

    public void methodOne() {
        System.out.println("This is a public method" + this.privateModifier);
    }
}





/**
 * 
 *                                     Private   Default   Protected   Public
 * Same class                            Yes       Yes       Yes         Yes
 * Same package sub class                No        Yes       Yes         Yes
 * Same package non sub class            No        Yes       Yes         Yes
 * Other package sub class               No        No        Yes         Yes
 * Other package non sub class           No        No        No          Yes
 * 
 * 
 */
