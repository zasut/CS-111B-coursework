public class TestLibrary {
	public static void runTestsFor1() {
		Test test = new Test("Exercise 1: Is it hot outside?",
		                     "Hot",
		                     "Cool",
		                     Main::exercise_1_Is_It_Hot_Outside);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Temperature is just low enough";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("temperature", 89);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "temperature is just high enough";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("temperature", 90);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "temperature is really hot";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("temperature", 105);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor2() {
		Test test = new Test("Exercise 2: Is this Kim?",
		                     "Hi Kim",
		                     "This is not Kim",
		                     Main::exercise_2_Is_This_Kim);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "The name is \"Kim\"";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("name", new String("Kim"));
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "The name is \"Wendy\"";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("name", new String("Wendy"));
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor3() {
		Test test = new Test("Exercise 3: Value is in range",
		                     "In",
		                     "Out",
		                     Main::exercise_3_ValueIsInRange1To10);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Value is too low";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("value", 0);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Value is too high";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("value", 11);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Value is 1";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("value", 1);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Value is 10";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("value", 10);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor4() {
		Test test = new Test("Exercise 4: Three values over 10",
		                     "Yes",
		                     "No",
		                     Main::exercise_4_Three_Values_Over_10);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "One value is too low";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("x1", 5);
		pd.add("x2", 200);
		pd.add("x3", 99);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Two values are too low";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("x1", 5);
		pd.add("x2", -3);
		pd.add("x3", 99);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "All values over ten";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("x1", 50);
		pd.add("x2", 15);
		pd.add("x3", 21);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor5() {
		Test test = new Test("Exercise 5: One value over 10",
		                     "Yes",
		                     "No",
		                     Main::exercise_5_One_Value_Over_10);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "All values are too low";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("x1", 5);
		pd.add("x2", 3);
		pd.add("x3", 1);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "One value is high enough";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("x1", 5);
		pd.add("x2", -3);
		pd.add("x3", 99);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor6() {
		Test test = new Test("Exercise 6: Keep Going",
		                     "Keep Going",
		                     "Stop",
		                     Main::exercise_6_Should_Keep_Going);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Short trip, but told to stop immediately.";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("milesTraveled", 10);
		pd.add("stopImmediately", true);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Short trip, keep going.";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("milesTraveled", 200);
		pd.add("stopImmediately", false);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Long trip, out of range.";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("milesTraveled", 350);
		pd.add("stopImmediately", false);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor7() {
		Test test = new Test("Exercise 7: Weather",
		                     "Go Outside",
		                     "Stay Inside",
		                     Main::exercise_7_Weather);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Warm but too rainy";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("temperature", 75.0);
		pd.add("rain", 0.051);
		pd.add("isWindy", false);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Too cold and windy";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("temperature", 49.9);
		pd.add("rain", 0.0);
		pd.add("isWindy", true);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Cold but not windy";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("temperature", 49.9);
		pd.add("rain", 0.0);
		pd.add("isWindy", false);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Warm and dry";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("temperature", 75.0);
		pd.add("rain", 0.0);
		pd.add("isWindy", false);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor8() {
		Test test = new Test("Exercise 8: Yes",
		                     "yes",
		                     "no",
		                     Main::exercise_Yes_8_);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "response is Yes";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("response", "Yes");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "response is yes";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("response", new String("yes"));
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "response is Y";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("response", new String("Y"));
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "response is y";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("response", new String("y"));
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "response is empty string";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("response", "");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "response is n";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("response", "n");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor9() {
		Test test = new Test("Exercise 9: Comparing Doubles",
		                     "equal",
		                     "different",
		                     Main::exercise_Comparing_Doubles_9_);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Equal, with d2 slightly larger";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("d1", 0.0);
		pd.add("d2", 0.0000001);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Equal, with d1 slightly larger";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("d1", 0.00000001);
		pd.add("d2", 0.0);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Not Equal, with d1 larger";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("d1", 1.0);
		pd.add("d2", 2.0);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Not Equal, with d2 larger";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("d2", 1.0);
		pd.add("d1", 2.0);
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}

	public static void runTestsFor10() {
		Test test = new Test("Exercise 10: Done",
		                     "We are all done",
		                     "There is still work to do",
		                     Main::exercise_10_All_Done);

		ProjectData pd;
		TestRun testRun;
		boolean shouldBePositive;
		String desc;

		desc = "Has \"all\" but not \"done\"";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("response", "we are all here");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Has \"done\" but not \"all\"";
		shouldBePositive = false;
		pd = new ProjectData();
		pd.add("response", "What have we done?");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();

		desc = "Has \"all\" and \"done\"";
		shouldBePositive = true;
		pd = new ProjectData();
		pd.add("response", "all the work is done");
		testRun = new TestRun(test, pd, shouldBePositive, desc);
		testRun.performTestRun();
	}
}