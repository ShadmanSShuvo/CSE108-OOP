interface A {
    default void show() {
        System.out.println("A's show");
    }
}

class B {
    public void show() {
        System.out.println("B's show");
    }
}

public class C extends B implements A {
    public static void main(String[] args) {
        new C().show();
    }
}