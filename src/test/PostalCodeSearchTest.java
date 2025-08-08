/**
 * declare the hasmap and map a for loop p much,
 * Computer Engineering Technology-Computer Science: Level 3
 *
 * Student Name: Wesley Deir
 * Student ID: 041162206
 * Program: CET-CS
 * Course: CST8130
 * Lab Section: 302
 * Professor: James Mwangi PhD.
 */

package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

import data.PostalCodeEntry;

/**
 * Starter file for Assigment3 for CST8130
 * @auther James, Georger
 */

public class PostalCodeSearchTest {

	/**
	 * Main execution method that:
	 * 1. Reads postal code data from CSV file
	 * 2. Stores entries in a HashMap
	 * 3. Tests retrieval with 10 randomly generated prefixes
	 *
	 * @param args Command line arguments (not used)
	 */
	public static void main(String[] args) {
	//make and declare HashMap with our other file and String as Types
		Map<String, PostalCodeEntry> postalMap = new HashMap<>();

		String filename = "postal_codes_ottawa.csv";
		Path file = Paths.get(filename);
		try (BufferedReader input = Files.newBufferedReader(file)) {
			String line = null;
			while ((line = input.readLine()) != null) {
				// Modified to STORE in Map instead of just printing
				String[] fields = line.split(",");
				if (fields.length == 5) {
					PostalCodeEntry entry = new PostalCodeEntry(fields);
					postalMap.put(entry.getPrefix(), entry);
				}
			}
		} catch (IOException ioException) {
			System.err.println("Error opening file");

			return; // Exit if file can't be read
		}

		/**
		 * Tests postal code retrieval by performing 10 random lookups.
		 * For each iteration:
		 * 1. Generates a random postal prefix using PostalCodeEntry.getRandomPrefix()
		 * 2. Attempts to retrieve the matching entry from the Map
		 * 3. Prints either the full entry details or "NOT found"
		 *
		 * Output format matches assignment requirements exactly:
		 * Retrieving: K1A
		 *     K1A, Ottawa, Ontario, 45.123, -75.456
		 * or
		 * Retrieving: K9Z
		 *     NOT found
		 */
		for (int i = 0; i < 10; i++) {  // Execute exactly 10 times
			// Generate a random Canadian postal prefix
			// using the starter code's static method
			String randomPrefix = PostalCodeEntry.getRandomPrefix();

			// Print the prefix being searched
			System.out.printf("Retrieving: %s%n", randomPrefix);

			// Attempt to retrieve the PostalCodeEntry from the Map
			// - Returns null if prefix doesn't exist
			PostalCodeEntry result = postalMap.get(randomPrefix);

			// Check if retrieval was successful
			if (result == null) {
				// Case: Prefix not found in the Ottawa dataset
				System.out.println("    NOT found");  // Indent to match the sample output better
			} else {
				// Case: Prefix found - print full details using toString()
				// No %n needed because toString() already ends with \n
				System.out.printf("    %s", result);
			} // else
		}// for
	}// main()

}// class