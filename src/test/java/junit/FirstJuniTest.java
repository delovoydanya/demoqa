package junit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FirstJuniTest {

    @BeforeEach
    void beforeEach (){
        System.out.println("Это beforeEach");
    }

    @AfterEach
    void afterEach (){
        System.out.println("Это afterEach");
    }

    @Test
    public void firsTest() {
        System.out.println("Это тест йо");
        Assertions.assertTrue(3 > 2);
    };

    @Test
    public void secondTest() {
        System.out.println("Это тест 2 йо");
        Assertions.assertTrue(3 < 2);
    };
}