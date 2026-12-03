import java.util.function.Consumer;

public class Test {
	private String title;
	private String positiveString;
	private String negativeString;
	private Runnable testInvocation;

	public Test(String title, String positive, String negative, Runnable testInvocation) {
		this.title = title;
		this.positiveString = positive;
		this.negativeString = negative;
		this.testInvocation = testInvocation;

		Results.instance().addTest(this);
	}

	public String getTitle() {
		return title;
	}

	public String getPositiveString() {
		return positiveString;
	}

	public String getNegativeString() {
		return negativeString;
	}

	public void runTest() {
		testInvocation.run();
	}
}