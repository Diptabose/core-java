package accessmodifiers;

// Within the same package, the default, public and protected variables are available.
class AccessingModifiersWithoutImport {

    AccessingModifiersWithoutImport(){
        AccessModifiers accessModifiers = new AccessModifiers();
        accessModifiers.methodOne();
        System.out.println(accessModifiers.defaultModifier);
        System.out.println(accessModifiers.publicModifier);
        System.out.println(accessModifiers.protectedModifier);
    }
}


// Within the same package, the default, public and protected variables are available.
class AccessingModifiersExtends extends AccessModifiers {

    AccessingModifiersExtends(){
        System.out.println(this.defaultModifier);
        System.out.println(this.publicModifier);
        System.out.println(this.protectedModifier);
        this.methodOne();
    }

}

public class AccessingModifiers {

    public static void main(String[] args) {
        
        AccessingModifiersWithoutImport amwi = new AccessingModifiersWithoutImport();

    }

}
