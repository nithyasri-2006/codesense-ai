package org.example;

import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        RagService service = new RagService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("🚀 CodeSense AI Ready!");

        while (true) {
            System.out.print("\nAsk your question: ");
            String question = scanner.nextLine();
            System.out.println(service.generateAnswer(question));  // ← add println
        }
    }
}