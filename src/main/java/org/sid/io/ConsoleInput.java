package org.sid.io;

import java.util.Scanner;

/** Partage le même Scanner entre l'application et l'aspect d'authentification. */
public final class ConsoleInput {
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleInput() {
    }

    public static Scanner scanner() {
        return SCANNER;
    }
}
