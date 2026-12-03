import java.util.ArrayList;

public class Results {
	private ArrayList<Test> tests;
	private ArrayList<Test> failedTests;
	private ArrayList<TestRun> failedTestRuns;
	private static Results singletonInstance = null;

	private Results() {
		tests = new ArrayList<Test>();
		failedTests = new ArrayList<Test>();
		failedTestRuns = new ArrayList<TestRun>();
	}

	public static Results instance() {
		if (singletonInstance == null) {
			singletonInstance = new Results();
		}

		return singletonInstance;
	}

	public void addTest(Test t) {
		tests.add(t);
	}

	public void testRunFailed(TestRun run) {
		failedTests.add(run.getTest());
		failedTestRuns.add(run);
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		ArrayList<Test> goodTests = new ArrayList<>();
		ArrayList<Test> badTests = new ArrayList<>();


		for (Test t : this.tests) {
			if (!failedTests.contains(t)) {
				goodTests.add(t);
			} else {
				badTests.add(t);
			}
		}

		sb.append("___________________________________________\n\n");

		sb.append(" Fixed: \n");

		if (goodTests.isEmpty()) {
			sb.append("  <none>");
		} else {
			for (Test t : goodTests) {
				sb.append("  " + t.getTitle() + "\n");
			}
		}

		sb.append("\n\n Still Needs Work: \n");

		if (badTests.isEmpty()) {
			sb.append("  <none>");
		} else {
			for (Test t : badTests) {
				sb.append("  " + t.getTitle() + "\n");
			}
		}

		sb.append("___________________________________________\n\n");


		// Show Details

		for (TestRun testRun : failedTestRuns) {
			if (!testRun.shouldSuppressDetails()) {
				sb.append("\n\nIssue with " + testRun.getTest().getTitle());
				sb.append("\nSituation Description: " + testRun.getDescription());
				sb.append("\n" + testRun.getProjectData().formattedOutput());
				sb.append("\nYou should have printed: " + testRun.getExpectedOutput());
				sb.append("\nBut instead you printed: " + testRun.getOutput());
			}
		}

		return sb.toString();
	}
}