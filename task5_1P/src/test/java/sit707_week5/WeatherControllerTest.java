package sit707_week5;

import org.junit.Assert;
import org.junit.Test;
import org.junit.BeforeClass;
import org.junit.AfterClass;

public class WeatherControllerTest {

	// Shared controller object (so we don’t create it again and again)
	static WeatherController wController;

	// Array to store temperatures so we don’t call slow function repeatedly
	static double[] temps;

	@BeforeClass
	public static void setup() {
		// Arrange: initialise controller only once (improves speed of tests)
		wController = WeatherController.getInstance();

		// Retrieve all the hours temperatures recorded for today (done once)
		int nHours = wController.getTotalHours();
		temps = new double[nHours];

		for (int i = 0; i < nHours; i++) {
			// Hour range: 1 to nHours
			temps[i] = wController.getTemperatureForHour(i + 1);
		}
	}

	@AfterClass
	public static void teardown() {
		// Cleanup: close controller once after all tests
		wController.close();
	}

	@Test
	public void testStudentIdentity() {
		// Providing student ID (fixing the failing test case)
		String studentId = "225138498";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		// Providing student name (fixing the failing test case)
		String studentName = "Deepanshu Garg";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");

		// Arrange: assume a very high initial value
		double minTemperature = 1000;

		// Act: find minimum temperature from stored values
		for (int i = 0; i < temps.length; i++) {
			if (minTemperature > temps[i]) {
				minTemperature = temps[i];
			}
		}

		// Assert: compare with cached minimum value from controller
		Assert.assertTrue(wController.getTemperatureMinFromCache() == minTemperature);
	}

	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");

		// Arrange: assume a very low initial value
		double maxTemperature = -1;

		// Act: find maximum temperature from stored values
		for (int i = 0; i < temps.length; i++) {
			if (maxTemperature < temps[i]) {
				maxTemperature = temps[i];
			}
		}

		// Assert: compare with cached maximum value from controller
		Assert.assertTrue(wController.getTemperatureMaxFromCache() == maxTemperature);
	}

	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");

		// Arrange: initialise sum
		double sumTemp = 0;

		// Act: calculate total temperature
		for (int i = 0; i < temps.length; i++) {
			sumTemp += temps[i];
		}

		// Calculate average
		double averageTemp = sumTemp / temps.length;

		// Assert: compare with cached average value
		Assert.assertTrue(wController.getTemperatureAverageFromCache() == averageTemp);
	}

	@Test
	public void testTemperaturePersist() {
		/*
		 * Remove below comments ONLY for 5.3C task.
		 * (As per instructions, we are not modifying this test for 5.1P)
		 */
	}
}