import org.example.FoodFastUtils;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestFoodFastUtils {

    @Test
    void deliveryPlanner () {
        FoodFastUtils instance = new FoodFastUtils();
        String test_1 = FoodFastUtils.deliveryPlanner(3);
        String test_2 = FoodFastUtils.deliveryPlanner(5);
        String test_3 = FoodFastUtils.deliveryPlanner(15);
        String test_4 = FoodFastUtils.deliveryPlanner(2);
        assertEquals("Fizz", test_1);
        assertEquals("Buzz", test_2);
        assertEquals("FizzBuzz", test_3);
        assertNotEquals("Fizz", test_4);
    }

    @Test
    void leapYear () {
        FoodFastUtils instance = new FoodFastUtils();
        boolean test_1 = FoodFastUtils.isLeapYear(2019);
        boolean test_2 = FoodFastUtils.isLeapYear(2020);
        assertFalse(test_1);
        assertTrue(test_2);
    }

    @Test
    void sumUpTo (){
        FoodFastUtils instance = new FoodFastUtils();
        int sum_1 = FoodFastUtils.sumUpTo(2);
        int sum_2 = FoodFastUtils.sumUpTo(1);
        assertEquals(3, sum_1);
        assertNotEquals(4, sum_2);
    }

    @Test
    void reverseText (){
        FoodFastUtils instance = new FoodFastUtils();
        assertEquals("oguh", FoodFastUtils.anonimyze("hugo"));
    }

    @Test
    void calculateTotalPrice () {
    }
}
