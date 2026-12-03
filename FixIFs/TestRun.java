import java.io.*;

public class TestRun {
	ProjectData data;
	private Test test;
	private String description;
	private boolean shouldBePositive;
	private String output = null;
	private boolean shouldSuppressDetails = false;

	final static String SUPPRESS_DETAILS = "output for this";

	public TestRun(Test test, ProjectData data, boolean shouldBePositive, String description) {
		this.test = test;
		this.data = data;
		this.shouldBePositive = shouldBePositive;
		this.description = description;
	}

	public void performTestRun() {
		// Comandeer the output stream
		ByteArrayOutputStream newOutputStream = new ByteArrayOutputStream();
		PrintStream original = System.out;
		System.setOut(new PrintStream(new BufferedOutputStream(newOutputStream)));

		// Set the project Data
		Main.projectData = new ProjectData(this.data);

		// Run the test
		test.runTest();
		System.out.close();

		// Check output for positive and negative strings
		output = newOutputStream.toString();
		boolean isPositive = output.contains(test.getPositiveString());
		boolean isNegative = output.contains(test.getNegativeString());

		// Check to see if the deatails output should be suppressed
		this.shouldSuppressDetails = output.contains(SUPPRESS_DETAILS);

		if (!isPositive && !isNegative) {
			Results.instance().testRunFailed(this);
		}

		else if (shouldBePositive && isNegative) {
			Results.instance().testRunFailed(this);
		}

		else if (!shouldBePositive && isPositive) {
			Results.instance().testRunFailed(this);
		}

		// Reset the output stream
		System.setOut(original);
		// debug // System.out.println("~~~output: " + output);
	}

	public Test getTest() {
		return test;
	}

	public ProjectData getProjectData() {
		return data;
	}

	public String getDescription() {
		return description;
	}

	public String getOutput() {
		return output;
	}

	public boolean shouldSuppressDetails() {
		return this.shouldSuppressDetails;
	}

	public String getExpectedOutput() {
		return shouldBePositive ? test.getPositiveString() : test.getNegativeString();
	}
}