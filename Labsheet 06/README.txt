JAVA LAB SHEET – 6
Exception Handling

Submitted by: Radhika Chauhan
College: COER University
Course: BCA
Year: 2nd Year
Semester: 3rd Semester
Submitted to: Mr. Shailendra Thakur

ABOUT THIS LAB SHEET
This lab sheet covers the basic concepts of exception handling in Java. Exception
handling is used to manage runtime errors so that a program can respond properly
instead of terminating unexpectedly. The selected five questions demonstrate
try-catch blocks, common built-in exceptions, multiple catch blocks, and the
finally block.

FILES INCLUDED
1. Q01_ArithmeticException.java
   Accepts two integers, divides the first by the second, and handles division by zero
   using ArithmeticException.

2. Q02_ArrayIndexOutOfBoundsException.java
   Uses an integer array of five elements, accepts an index, and handles an invalid
   index using ArrayIndexOutOfBoundsException.

3. Q03_NumberFormatException.java
   Converts a String into an integer using Integer.parseInt() and handles invalid
   numeric text using NumberFormatException.

4. Q04_MultipleCatchBlocks.java
   Performs division and array access. Separate catch blocks handle
   ArithmeticException, ArrayIndexOutOfBoundsException, and NumberFormatException.

5. Q05_UsingFinally.java
   Performs division and uses a finally block to display
   "Program execution completed." whether an exception occurs or not.

Each Java source file has a matching _output.txt file containing a sample run.

HOW TO COMPILE AND RUN
1. Install a Java Development Kit (JDK).
2. Open a terminal or command prompt in this folder.
3. Compile a program, for example:
      javac Q01_ArithmeticException.java
4. Run it using:
      java Q01_ArithmeticException
5. Repeat the same steps for Q02 through Q05.

Note: The output text files show sample runs. Your output may differ depending on
which values you enter.
