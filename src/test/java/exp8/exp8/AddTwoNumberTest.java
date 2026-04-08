package exp8.exp8;

	import static org.junit.jupiter.api.Assertions.*;
	import org.junit.jupiter.api.Test;

	public class AddTwoNumberTest {
	    @Test
	    void testAdd() {
	        AddTwoNumber calc = new AddTwoNumber();
	        int result = calc.add(-2, 3);
	        assertEquals(5, result, "Addition should return 5");
	    }
}
