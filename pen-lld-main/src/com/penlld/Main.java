package com.penlld;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Pen LLD Demonstration ===");

        Pen myPen = new Pen("Cello");
        System.out.println("Testing brand: " + myPen.getBrand());

        // Try writing while closed
        System.out.println("\n--- Writing Attempt 1 (Closed) ---");
        myPen.write("Hello World!");

        // Start and write
        System.out.println("\n--- Writing Attempt 2 (Start) ---");
        myPen.start();
        myPen.write("Hello LLD!");

        // Write until ink finishes
        System.out.println("\n--- Writing Attempt 3 (Long Text) ---");
        String longText = "This is a very long sentence that is supposed to consume a lot of ink so that we can test our ink finished logic properly.";
        myPen.write(longText);
        myPen.write("Can I write more?");

        // Refill and write
        System.out.println("\n--- Refill and Write ---");
        myPen.refill();
        myPen.write("Back to writing!");

        // Close and try writing
        System.out.println("\n--- Close and Write ---");
        myPen.close();
        myPen.write("Trying to write again...");

        System.out.println("\nDemo Finished.");
    }
}
