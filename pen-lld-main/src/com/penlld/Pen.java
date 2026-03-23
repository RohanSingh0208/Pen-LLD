package com.penlld;

public class Pen {
    private String brand;
    private int inkLevel;
    private boolean isOpen;

    public Pen(String brand) {
        this.brand = brand;
        this.inkLevel = 100; 
        this.isOpen = false; 
    }

    public void start() {
        if (!isOpen) {
            isOpen = true;
            System.out.println("Pen opened.");
        } else {
            System.out.println("Pen is already open.");
        }
    }

    public void close() {
        if (isOpen) {
            isOpen = false;
            System.out.println("Pen closed.");
        } else {
            System.out.println("Pen is already closed.");
        }
    }

    public void write(String text) {
        if (!isOpen) {
            System.out.println("Error: Cannot write! The pen is closed.");
            return;
        }

        if (inkLevel <= 0) {
            System.out.println("Error: Cannot write! Ink is finished.");
            return;
        }

        
        int textLength = text.length();
        if (textLength > inkLevel) {
            System.out.println("Writing partially: " + text.substring(0, inkLevel) + "...");
            inkLevel = 0;
            System.out.println("Ink finished.");
        } else {
            System.out.println("Writing: " + text);
            inkLevel -= textLength;
        }
        System.out.println("Remaining ink: " + inkLevel + "%");
    }

    public void refill() {
        inkLevel = 100;
        System.out.println("Refilled successfully. Ink level: 100%");
    }

    public String getBrand() {
        return brand;
    }

    public int getInkLevel() {
        return inkLevel;
    }

    public boolean isOpen() {
        return isOpen;
    }
}
