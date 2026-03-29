package ext;

// In other package. So have to export it.
import accessmodifiers.AccessModifiers;



// In other package if extended, then public and protected are available.
class AccessingModifiersExtends extends AccessModifiers {
    AccessingModifiersExtends(){
      System.out.println(this.protectedModifier);
      System.out.println(this.publicModifier);
      this.methodOne();
    }
}



public class AccessingModifiers {
    public static void main(String[] args) {
        AccessModifiers am = new AccessModifiers();
        // In the other package only public modifier is available
        System.out.println(am.publicModifier);
    }
}
