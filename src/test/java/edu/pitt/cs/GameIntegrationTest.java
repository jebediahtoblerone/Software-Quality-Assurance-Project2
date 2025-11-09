package edu.pitt.cs;

import static org.junit.Assert.*;

import org.junit.*;
import org.junit.runners.MethodSorters;
import org.mockito.*;
import static org.mockito.Mockito.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Scanner;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class GameIntegrationTest {

	static final String newline = System.lineSeparator(); // Platform independent newline ("\n" or "\r\n")

	ByteArrayOutputStream out = new ByteArrayOutputStream(); // Output stream for testing system output
	PrintStream stdout; // Print stream to hold the original stdout stream
	InputStream stdin = System.in; // Input stream to hold the original stdin stream

	static final String loseNoItemsOutput = "Coffee Maker Quest 1.0" + newline + //
			newline + //
			"You see a Small room." + newline + //
			"It has a Quaint sofa." + newline + //
			"A Magenta door leads North." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"YOU HAVE NO COFFEE!" + newline + //
			"YOU HAVE NO CREAM!" + newline + //
			"YOU HAVE NO SUGAR!" + newline + //
			newline + //
			"You drink thin air and can only dream of coffee. You cannot study." + newline + //
			"You lose!" + newline + //
			newline;

	static final String loseWithCream = "Coffee Maker Quest 1.0" + newline + //
			newline + //
			"You see a Small room." + newline + //
			"It has a Quaint sofa." + newline + //
			"A Magenta door leads North." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"There might be something here..." + newline + //
			"You found some creamy cream!" + newline + //
			newline + //
			"You see a Small room." + newline + //
			"It has a Quaint sofa." + newline + //
			"A Magenta door leads North." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"YOU HAVE NO COFFEE!" + newline + //
			"You have some fresh cream." + newline + //
			"YOU HAVE NO SUGAR!" + newline + //
			newline + //
			"You refuse to drink this half-made sludge. You cannot study." + newline + //
			"You lose!" + newline + //
			newline;

	static final String win = "Coffee Maker Quest 1.0" + newline + //
			newline + //
			"You see a Small room." + newline + //
			"It has a Quaint sofa." + newline + //
			"A Magenta door leads North." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"There might be something here..." + newline + //
			"You found some creamy cream!" + newline + //
			newline + //
			"You see a Small room." + newline + //
			"It has a Quaint sofa." + newline + //
			"A Magenta door leads North." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			newline + //
			"You see a Funny room." + newline + //
			"It has a Sad record player." + newline + //
			"A Beige door leads North." + newline + //
			"A Massive door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			newline + //
			"You see a Refinanced room." + newline + //
			"It has a Tight pizza." + newline + //
			"A Dead door leads North." + newline + //
			"A Smart door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"There might be something here..." + newline + //
			"You found some caffeinated coffee!" + newline + //
			newline + //
			"You see a Refinanced room." + newline + //
			"It has a Tight pizza." + newline + //
			"A Dead door leads North." + newline + //
			"A Smart door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			newline + //
			"You see a Dumb room." + newline + //
			"It has a Flat energy drink." + newline + //
			"A Vivacious door leads North." + newline + //
			"A Slim door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			newline + //
			"You see a Bloodthirsty room." + newline + //
			"It has a Beautiful bag of money." + newline + //
			"A Purple door leads North." + newline + //
			"A Sandy door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			newline + //
			"You see a Rough room." + newline + //
			"It has a Perfect air hockey table." + newline + //
			"A Minimalist door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"There might be something here..." + newline + //
			"You found some sweet sugar!" + newline + //
			newline + //
			"You see a Rough room." + newline + //
			"It has a Perfect air hockey table." + newline + //
			"A Minimalist door leads South." + newline + //
			newline + //
			" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + //
			"You have a cup of delicious coffee." + newline + //
			"You have some fresh cream." + newline + //
			"You have some tasty sugar." + newline + //
			newline + //
			"You drink the beverage and are ready to study!" + newline + //
			"You win!" + newline + //
			newline;

	@Before
	public void setup() {
		// 1. Make a back up of the original stdout
		stdout = System.out;

		// 2. Make a back up of stdin
		stdin = System.in;

		// 3. Redirect system output from stdout to the "out" stream
		System.setOut(new PrintStream(out));

		String someInputString = "String you want to provide to System.in";
		System.setIn(new ByteArrayInputStream(someInputString.getBytes()));
	}

	@After
	public void tearDown() {
		// 1. Redirect system output to the original stdout
		System.setOut(stdout);

		// 2. Redirect system input to the original stdin
		System.setIn(stdin);
	}

	/**
	 * Test case for immediately drinking the coffee and losing.
	 * 
	 * <pre>
	 * Preconditions: System.in is fed with input string: "D" + newline.
	 * Execution steps: Call Game.main(new String[0]).
	 * Postconditions: System output is equal to the loseNoItemsOutput string.
	 * </pre>
	 */
	@Test
	public void testLoseNoItems() {
		// TODO: Fill in
		String input = "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Game.main(new String[0]); // might need to change this back to game

		String output = out.toString();

		assertEquals(loseNoItemsOutput, output);
	}

	/**
	 * Test case for picking up cream and then losing.
	 * 
	 * <pre>
	 * Preconditions: System.in is fed with input string: "L" + newline + "D" + newline.
	 * Execution steps: Call Game.main(new String[0]).
	 * Postconditions: System output is equal to the loseWithCream string.
	 * </pre>
	 */
	@Test
	public void testLoseWithCream() {
		// TODO: Fill in
		String input = "L" + newline + "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Game.main(new String[0]);

		String output = out.toString();

		assertEquals(loseWithCream, output);

		// working with call
	}

	/**
	 * Test case for picking up all items and winning.
	 * 
	 * <pre>
	 * Preconditions: System.in is fed with input string:
	 *                "L" + newline + "N" + newline + "N" + newline + "L" + newline + "N" + newline + "N" + newline + "N" + newline + "L" + newline + "D" + newline.
	 * Execution steps: Call Game.main(new String[0]).
	 * Postconditions: System output is equal to the win string.
	 * </pre>
	 */
	@Test
	public void testWin() {
		// TODO: Fill in
		String input = "L" + newline + "N" + newline + "N" + newline + "L" + newline + "N" + newline + "N" + newline
				+ "N" + newline + "L" + newline + "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Game.main(new String[0]);

		String output = out.toString();

		assertEquals(win, output);

	}

	@Test
	public void testHelp() {
		String input = "H" + newline + "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Game.main(new String[0]);

		String output = out.toString();

		assertEquals("Coffee Maker Quest 1.0" + newline +
				"" + newline +
				"You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +
				"N - Go north" + newline +
				"S - Go south" + newline +
				"L - Look and collect any items in the room" + newline +
				"I - Show inventory of items collected" + newline +
				"D - Drink coffee made from items in inventory" + newline +
				"" + newline +
				"You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +
				"YOU HAVE NO COFFEE!" + newline +
				"YOU HAVE NO CREAM!" + newline +
				"YOU HAVE NO SUGAR!" + newline +
				"" + newline +
				"You drink thin air and can only dream of coffee. You cannot study." + newline +
				"You lose!" + newline + newline, output);
	}

	@Test
	public void testSouthCannot() {
		String input = "S" + newline + "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes()));

		Game.main(new String[0]);

		String output = out.toString();

		assertEquals("Coffee Maker Quest 1.0" + newline +
				"" + newline +
				"You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline + "A door in that direction does not exist." + newline
				+ newline + "You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +
				"YOU HAVE NO COFFEE!" + newline +
				"YOU HAVE NO CREAM!" + newline +
				"YOU HAVE NO SUGAR!" + newline +
				"" + newline +
				"You drink thin air and can only dream of coffee. You cannot study." + newline +
				"You lose!" + newline + newline

				, output);

	}

	@Test
	public void testNorthThenSouth() {
		// Input: Move north, then move south, and drink coffee
		String input = "N" + newline + "S" + newline + "D" + newline;

		System.setIn(new ByteArrayInputStream(input.getBytes())); // Redirect the input stream

		Game.main(new String[0]); // Call the main method to run the game

		String output = out.toString(); // Capture the output of the game

		// Expected output after moving north and then south, followed by drinking
		// coffee
		String expectedOutput = "Coffee Maker Quest 1.0" + newline +
				"" + newline +
				"You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +newline+
				"You see a Funny room." + newline +
				"It has a Sad record player." + newline +
				"A Beige door leads North." + newline +
				"A Massive door leads South." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +
				"You moved south into Small room.\r\n" + //
										  newline +
				"You see a Small room." + newline +
				"It has a Quaint sofa." + newline +
				"A Magenta door leads North." + newline +
				"" + newline +
				" INSTRUCTIONS (N,S,L,I,D,H) > " + newline +
				"YOU HAVE NO COFFEE!" + newline +
				"YOU HAVE NO CREAM!" + newline +
				"YOU HAVE NO SUGAR!" + newline +
				"" + newline +
				"You drink thin air and can only dream of coffee. You cannot study." + newline +
				"You lose!" + newline +
				newline;

		// Assert that the actual output matches the expected output
		assertEquals(expectedOutput, output);
	}

}