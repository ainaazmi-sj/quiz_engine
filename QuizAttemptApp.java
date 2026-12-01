import java.io.*;
import java.util.*;

public class QuizAttemptApp
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		
		LinkedList quizList = new LinkedList();
		Queue academicSupportList = new Queue();
		
		readDataFromFile(quizList);
		
		int choice = 0;
		
		while (choice != 9)
		{
			displayMenu();
			System.out.print("Enter your choice: ");
			choice = scan.nextInt();
			scan.nextLine();
			
			if (choice == 1)
			{
				System.out.println("\n===== DISPLAY ALL QUIZ RECORDS =====");
				quizList.displayAll();
			}
			else if (choice == 2)
			{
				System.out.println("\n===== INSERT NEW QUIZ ATTEMPT =====");
				
				System.out.print("Enter Student ID: ");
				String studentId = scan.nextLine();
				
				System.out.print("Enter Student Name: ");
				String studentName = scan.nextLine();
				
				System.out.print("Enter Class Name: ");
				String className = scan.nextLine();
				
				System.out.print("Enter Topic: ");
				String topic = scan.nextLine();
				
				System.out.print("Enter Score: ");
				double score = scan.nextDouble();
				scan.nextLine();
				
				System.out.print("Enter Date: ");
				String date = scan.nextLine();
				
				QuizAttempt q2 = new QuizAttempt(studentId, studentName, className, topic, score, date);
				quizList.insertAtBack(q2);
				
				System.out.println("New quiz attempt inserted successfully.");
			}
			else if (choice == 3)
			{
				System.out.println("\n===== SEARCH QUIZ ATTEMPT =====");
				System.out.println("1. Search by Student ID");
				System.out.println("2. Search by Topic");
				System.out.print("Enter search option: ");
				int searchOption = scan.nextInt();
				scan.nextLine();
				
				if (searchOption == 1)
				{
					System.out.print("Enter Student ID: ");
					String studentId = scan.nextLine();
					
					quizList.searchByStudentId(studentId);
				}
				else if (searchOption == 2)
				{
					System.out.print("Enter Topic: ");
					String topic = scan.nextLine();
					
					quizList.searchByTopic(topic);
				}
				else
				{
					System.out.println("Invalid search option.");
				}
			}
			else if (choice == 4)
			{
				System.out.println("\n===== UPDATE QUIZ SCORE =====");
				
				System.out.print("Enter Student ID: ");
				String studentId = scan.nextLine();
				
				System.out.print("Enter Topic: ");
				String topic = scan.nextLine();
				
				System.out.print("Enter Date: ");
				String date = scan.nextLine();
				
				System.out.print("Enter New Score: ");
				double newScore = scan.nextDouble();
				scan.nextLine();
				
				boolean status = quizList.updateScore(studentId, topic, date, newScore);
				
				if (status)
				{
					System.out.println("Quiz score updated successfully.");
				}
				else
				{
					System.out.println("Record not found. Update failed.");
				}
			}
			else if (choice == 5)
			{
				System.out.println("\n===== REMOVE INVALID OR DUPLICATE RECORD =====");
				
				System.out.print("Enter Student ID: ");
				String studentId = scan.nextLine();
				
				System.out.print("Enter Topic: ");
				String topic = scan.nextLine();
				
				System.out.print("Enter Date: ");
				String date = scan.nextLine();
				
				boolean status = quizList.removeRecord(studentId, topic, date);
				
				if (status == true)
				{
					System.out.println("Record removed successfully.");
				}
				else
				{
					System.out.println("Record not found. Removal failed.");
				}
			}
			else if (choice == 6)
			{
				System.out.println("\n===== GENERATE ACADEMIC SUPPORT LIST =====");
				
				quizList.generateSuportList(academicSupportList);
				
				System.out.println("Students who scored below 50 have been added into the academic support list.");
				academicSupportList.displayQueue();
			}
			else if (choice == 7)
			{
				System.out.println("\n===== PROCESS NEXT STUDENT IN SUPPORT LIST =====");
				
				Object obj = academicSupportList.dequeue();
				
				if (obj == null)
				{
					System.out.println("No students in the academic support list.");
				}
				else
				{
					QuizAttempt quiz = (QuizAttempt) obj;
					
					System.out.println("Next student for academic support session:");
					System.out.println("------------------------------");
					System.out.println(quiz.toString());
				}
			}
			else if (choice == 8)
			{
				System.out.println("\n===== DETECT REPEATED FAILURES =====");
				quizList.detectRepeatedFailures();
			}
			else if (choice == 9)
			{
				System.out.println("Thank you for using the Interactive Quiz Engine.");
			}
			else
			{
				System.out.println("Invalid choice. Please try again.");
			}
		}
		
		scan.close();
	}
	
	public static void displayMenu()
	{	
		System.out.println("====================================");
		System.out.println("     INTERACTIVE QUIZ ENGINE(?'?'?)");
		System.out.println("====================================");
		System.out.println("1. Display all quiz records");
		System.out.println("2. Insert new quiz attempt");
		System.out.println("3. Search quiz attempt");
		System.out.println("4. Update quiz score");
		System.out.println("5. Remove invalid or duplicate record");
		System.out.println("6. Generate academic support list");
		System.out.println("7. Process next student in support list");
		System.out.println("8. Detect repeated failures");
		System.out.println("9. Exit");
		System.out.println("====================================");
	}
		public static void readDataFromFile(LinkedList quizList)
	{
		try
		{
			//open input file
			BufferedReader quizFile = new BufferedReader (new FileReader("quizData.txt"));
			
			// read data from input file
			String inData= null;
			
			while ((inData = quizFile.readLine())!=null)
			{
				
				if (inData.trim().isEmpty())
					continue;
				
				StringTokenizer st= new StringTokenizer(inData,",");
				String studentId= st.nextToken();
				String studentName= st.nextToken();
				String className=st.nextToken();
				String topic= st.nextToken();
				double score = Double.parseDouble(st.nextToken());
				String date= st.nextToken();
				
				//create object
				QuizAttempt q = new QuizAttempt(studentId,studentName,className,topic,score,date);
				//store onto linked list
				quizList.insertAtBack(q);
			}


			
			quizFile.close();
			
			System.out.println("Data successfully read from quizData.txt.");
			System.out.println("Total records loaded: " + quizList.countRecords());
		}
		catch (FileNotFoundException e)
		{
			System.out.println("quizData.txt file not found.");
			System.out.println("Please make sure quizData.txt is in the same folder as the Java files.");
		}
		catch (Exception e)
		{
			System.out.println("Error while reading quizData.txt.");
			System.out.println("Please check the file format.");
		}
	}
}