package exp8.exp8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AddTwoNumberTest {

    @Test
    public void testAdd() {
        AddTwoNumber calc = new AddTwoNumber();
        assertEquals(5, calc.add(2, 3), "Addition should return 5"); 
    }
}