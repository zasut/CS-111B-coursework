import java.io.*;
import java.lang.reflect.*;

public class Setup {
	public static void main(String[] args) {
		TestLibrary.runTestsFor1();
		TestLibrary.runTestsFor2();
		TestLibrary.runTestsFor3();
		TestLibrary.runTestsFor4();
		TestLibrary.runTestsFor5();
		TestLibrary.runTestsFor6();
		TestLibrary.runTestsFor7();
		TestLibrary.runTestsFor8();
		TestLibrary.runTestsFor9();
		TestLibrary.runTestsFor10();

		System.out.println("\033[H\033[2J");
		System.out.flush();
		System.out.println(Results.instance());
	}
}