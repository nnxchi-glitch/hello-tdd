package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingTest {
    @Test
    void testHelloBasic() {
        // This will fail because Greeting class does not exist yet
        Greeting greeting = new Greeting();
        String result = greeting.sayHello("World");
        assertEquals("Hello, World", result);
    }
}