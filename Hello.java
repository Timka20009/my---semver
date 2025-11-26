public class Hello {
    public static void main(String[] args) {
       if (name == null) {
        System.out.println("Hello, unknown user!");
    } else {
        System.out.println("Hello, " + name + "!");
           experimentalFeature();
    }
}
public static void experimentalFeature() {
    System.out.println("This is an experimental feature!");
}


