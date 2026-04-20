package edu.monmouth.hw5;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.LinkedList;
import java.util.Properties;

public class HW5 {

	public static void main(String[] args) {
        int initResult = initialization(args);
        if (initResult != 0) {
            System.exit(initResult);
        }

        String propertiesFileName = args[0];
        Properties properties = new Properties();
	
        loadProperties(properties, propertiesFileName);
        
        //Print property list to STDOUT first 
        properties.list(System.out);
        
        //redirect STDERR and STDOUT to log file
        redirectOutput(properties);
        
        //palindrome
        processWordPalindromes(properties);
        processIntegerPalindromes(properties);
        
	}
	
	//Verify one command line argument 
	public static int initialization(String[] args) {
        if (args == null || args.length != 1) {
            System.err.println(HW5Constants.ARGUMENT_ERROR_MESSAGE);
            System.err.println(HW5Constants.USAGE_MESSAGE);
            return 1;
        }
        return 0;
    }
	
	//put properties file into properties object 
	
	public static void loadProperties(Properties properties, String propertiesFileName) {
        try {
            FileInputStream inputStream = new FileInputStream(propertiesFileName);
            properties.load(inputStream);
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error: Properties file not found: " + propertiesFileName);
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error: Unable to read properties file: " + e.getMessage());
            System.exit(1);
        }
        
	}
	
	//Redirect standard output and standard error to file 
	
	 public static void redirectOutput(Properties properties) {
	        if (properties == null) {
	            System.err.println("Error: Properties object is null.");
	            System.exit(1);
	        }
	        
	        String logFileName = properties.getProperty(HW5Constants.LOG_FILE_NAME_KEY);
	        
	        if (logFileName == null) {
	        	System.err.println("Error: Missing property: " + HW5Constants.LOG_FILE_NAME_KEY);
	        	System.exit(1);
	        }
	        
	        try {
	        	PrintStream outputStream = new PrintStream(new FileOutputStream(logFileName));
	        	System.setOut(outputStream);
	        	System.setErr(outputStream);
	        } catch (Exception e) {
	        	System.err.println("Error: Unable to redirect output: " + e.getMessage());
	        	System.exit(1);
	        }
	 }
	 //read words property, split, and prints whether word is palindrome
	 
	 public static void processWordPalindromes(Properties properties) {
		 if (properties == null) {
			 System.err.println("Error: Properties object is null");
			 return;
		 }
		 
		 String wordsValue = properties.getProperty(HW5Constants.WORDS_KEY);
		 
		 if (wordsValue == null) {
			 System.err.println("Error: Missing property: " + HW5Constants.WORDS_KEY) ;
			 return;
		 }
		 
		 String[] words = wordsValue.split(HW5Constants.COMMA_DELIMITER);
		 
		 System.out.println("Word Palidrome Results:");
		  for  (String word : words) {
			 String trimmedWord = word.trim();
			 
			 if (isWordPalindrome(trimmedWord)) {
				 System.out.println(trimmedWord + " is a palidrome.");
			 } else {
				 System.out.println(trimmedWord + " is not a palidrome.");
			 }
		 }
		 System.out.println();
	 }
	 
	 //use stack to see if word is a palindrome
	 
	 public static boolean isWordPalindrome(String word) {
		 if (word == null) {
			 return false;
		 }
				 	
		 LinkedList<Character> stack = new LinkedList<Character>();
		 
		 for (int i = 0; i < word.length(); i++) {
			 stack.push(word.charAt(i));
			 
			 }
		 
		 StringBuilder reversedWord = new StringBuilder();
		 
		 while(!stack.isEmpty()) {
			 reversedWord.append(stack.pop());
			 
		 }
		 return word.equals(reversedWord.toString());
		 
	 }
	 
	 //read number range property parses the beginning and ending values and prints palidrome integers in range 
	 
	 public static void processIntegerPalindromes (Properties properties) {
		
		 if (properties == null) {
			 System.err.println("Error: Properties object is null");
			 return;
		 }
		 
		 String numberRangeValue = properties.getProperty(HW5Constants.NUMBER_RANGE_KEY) ;
		 
		 if (numberRangeValue == null) {
			 System.err.println("Error: Missing property: " + HW5Constants.NUMBER_RANGE_KEY);
			 return;
		 }	 
			String[] rangeParts = numberRangeValue.split(HW5Constants.COMMA_DELIMITER);
			
			if (rangeParts.length != 2) {
				System.err.println("Error: number_range must contain exactly two integers seperated by a comma.");
				return;
			}
			
			int beginningRange;
			int endingRange;
			
			try {
				beginningRange = Integer.parseInt(rangeParts[0].trim());
				endingRange = Integer.parseInt(rangeParts[1].trim());
			
			}catch (NumberFormatException e) {
				System.err.println("Error: number_range contains invalid integers.");
				return;
			}
			
			System.out.println("Palindrome Integers: ");
			
			for (int currentNumber = beginningRange; currentNumber <= endingRange; currentNumber++) {
				if (isIntegerPalindrome(currentNumber)) {
					System.out.print(currentNumber + " ");
				}
			}
			System.out.println();
		 }
		 //using stack to determine if integer is palindrome
		 
		 public static boolean isIntegerPalindrome(int number) {
			 
			 String numberAsString = Integer.toString(number);
			 
			 LinkedList<Character> stack = new LinkedList<Character>();
			 
			 for (int i = 0; i < numberAsString.length(); i ++) {
				 stack.push(numberAsString.charAt(i));
			 }
			 
			 StringBuilder reversedNumber = new StringBuilder();
			 
			 while (!stack.isEmpty()) {
				 reversedNumber.append(stack.pop());
			 }
			 
			 return numberAsString.equals(reversedNumber.toString());
	 }
	        
}

