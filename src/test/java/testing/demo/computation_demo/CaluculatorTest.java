package testing.demo.computation_demo;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;


public class CaluculatorTest {
	private Calculator calculator;
	private static int count = 0;
	
	@BeforeAll
	static void beforeAll() {
		System.out.printf("[Before All] Calculator Test suite starting ... by shuggins\n\n");
	}
	@BeforeEach
	void beforeEachTest(TestInfo testInfo) {
		calculator = new Calculator();
		System.out.printf("[Before Each] Starting Test #%d: %s\n", ++count, testInfo.getDisplayName());
	}

	@ParameterizedTest (name = "{0} + {1} = {2}")
	@DisplayName("Add two  numbers")
	@MethodSource("privateAddData")
	public void add_twoNumbers(int input1, int input2, int expected) {
		
		Calculator calculator = new Calculator();
		
		
		int result = calculator.add(input1,  input2);
		
		assertEquals(expected, result);
	}
	@ParameterizedTest(name = "{0} - {1} = {2}")
	@DisplayName("Subtract two numbers")
	@CsvSource({
	    "10, 2, 8",
	    "5, 7, -2",
	    "-5, -5, 0"
	})
	void subtract_twoNumbers(int input1, int input2, int expected) {
	    int result = calculator.subtract(input1, input2);
	    assertEquals(expected, result);
	}
	@ParameterizedTest(name = "{0} * {1} = {2}")
	@DisplayName("Multiply two numbers")
	@CsvFileSource(resources = "/multiply.csv")
	void multiply_twoNumbers(int input1, int input2, int expected) {
	    int result = calculator.multiply(input1, input2);
	    assertEquals(expected, result);
	}


	
	static Stream<Arguments> privateAddData() {
		return Stream.of(
				Arguments.of(100, 2, 102),
				Arguments.of(100, -2, 98),
				Arguments.of(-100, 2, -98),
				Arguments.of(-100, -2, -102)
				);
	}
	
	@Test
	public void divide_byZero() {
		Calculator calculator = new Calculator();
		
		assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
	}
	
	@AfterEach
	void afterEachTest(TestInfo testInfo) {
		System.out.printf("[After Each] Finished Test #%d: %s\n\n", count, testInfo.getDisplayName());
	}
	
	@AfterAll
	static void afterAll() {
		System.out.printf("[After All] completed %d test invocation by shuggins.\n", count);

	}
	@Test
	void testCsvPath() {
	    System.out.println(getClass().getResource("/multiply.csv"));
	}

}

