package org.sid.around;

public final class ShortCircuitApplication {
    private ShortCircuitApplication() {
    }

    public static void main(String[] args) {
        System.out.println("Ce message n'apparaît que si l'aspect appelle proceed().");
    }
}
