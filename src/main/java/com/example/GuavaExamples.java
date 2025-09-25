package com.example;

import com.google.common.base.Preconditions;

public class GuavaExamples {
    public static void main(String[] args) {
        // Guava Preconditions 示例
        String name = "Guava";
        Preconditions.checkNotNull(name, "Name cannot be null");
        
        int value = 10;
        Preconditions.checkArgument(value > 0, "Value must be positive: %s", value);
        
        System.out.println("=== All Guard Examples executed successfully! ===");
        System.out.println("Guava version: 32.1.3-jre");
    }
}
