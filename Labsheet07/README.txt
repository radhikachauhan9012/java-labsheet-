COER UNIVERSITY
FOUNDATION OF JAVA LAB SHEET – 7
Practice Questions: Multithreading

Student Name: Radhika Chauhan
Course: BCA
Year: 2nd Year
Semester: 3rd Semester
Submitted To: Mr. Shailendra Thakur

ABOUT THIS LAB SHEET
This lab sheet is based on Java Multithreading. It contains five selected
programs that demonstrate how to create and run threads in Java. The
programs cover extending the Thread class, implementing the Runnable
interface, checking and changing main-thread details, running two threads,
and using multiple named threads with random delays.

FILES INCLUDED
1. Q1_Thread_Extending.java – Creates a thread by extending Thread and
   prints the student's name five times with a 200 ms delay.
2. Q2_Runnable_Interface.java – Performs the same task using Runnable.
3. Q3_Main_Thread_Details.java – Displays the main thread name and
   priority, changes the thread name, and displays it again.
4. Q4_Two_Threads_Count.java – Runs two threads that print their names
   and count from 1 to 5.
5. Q5_Reader_Writer_Logger.java – Runs Reader, Writer, and Logger threads
   with random delays before printing messages.
6. output.txt – Sample program outputs.

HOW TO RUN
1. Install the Java JDK.
2. Open a terminal in this folder.
3. Compile a program using: javac FileName.java
4. Run it using: java ClassName

NOTE
The order of output from concurrently running threads may vary between
runs. The output.txt file contains sample outputs; the random delay and
thread scheduling can produce different output orders.
