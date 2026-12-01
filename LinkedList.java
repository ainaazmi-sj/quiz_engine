public class LinkedList 
{
	private Node first;
	private Node last;
	private Node current;
	
	public LinkedList()
	{
		first = null;
		last = null;
		current = null;
	}
	
	public boolean isEmpty()
	{
		return first == null;
	}
	
	public void insertAtFront(Object insertItem)
	{
		Node newNode = new Node(insertItem);
		
		if (isEmpty())
		{
			first = newNode;
			last = newNode;
		}
		else
		{
			newNode.next = first;
			first = newNode;
		}
	}
	
	public void insertAtBack(Object insertItem)
	{
		Node newNode = new Node(insertItem);
		
		if (isEmpty())
		{
			first = newNode;
			last = newNode;
		}
		else
		{
			last.next = newNode;
			last = newNode;
		}
	}
	
	public Object removeFromFront()
	{
		Object removeItem = null;
		
		if (isEmpty())
		{
			return removeItem;
		}
		
		removeItem = first.data;
		
		if (first == last)
		{
			first = null;
			last = null;
		}
		else
		{
			first = first.next;
		}
		
		return removeItem;
	}
	
	public Object removeFromBack()
	{
		Object removeItem = null;
		
		if (isEmpty())
		{
			return removeItem;
		}
		
		removeItem = last.data;
		
		if (first == last)
		{
			first = null;
			last = null;
		}
		else
		{
			current = first;
			
			while (current.next != last)
			{
				current = current.next;
			}
			
			last = current;
			last.next = null;
		}
		
		return removeItem;
	}
	
	public Object getFirst()
	{
		if (isEmpty())
		{
			return null;
		}
		else
		{
			current = first;
			return current.data;
		}
	}
	
	public Object getNext()
	{
		if (current == null || current == last)
		{
			return null;
		}
		else
		{
			current = current.next;
			return current.data;
		}
	}
	
	public Object getSecond()
	{
		if (isEmpty() || first.next == null)
		{
			return null;
		}
		else
		{
			current = first.next;
			return current.data;
		}
	}
	
	public void clear()
	{
		first = null;
		last = null;
		current = null;
	}
	
	// Process 2: Traversal
	public void displayAll()
	{
		if (isEmpty())
		{
			System.out.println("No quiz records found.");
		}
		else
		{
			Object obj = getFirst();
			int count = 1;
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				
				System.out.println("\nRecord " + count);
				System.out.println("------------------------------");
				System.out.println(quiz.toString());
				
				obj = getNext();
				count++;
			}
		}
	}
	
	// Process 3: Searching by Student ID
	public void searchByStudentId(String studentId)
	{
		if (isEmpty())
		{
			System.out.println("No quiz records found.");
		}
		else
		{
			Object obj = getFirst();
			boolean found = false;
			int count = 1;
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				//check if the input same as our file input
				if (quiz.getStudentId().equalsIgnoreCase(studentId))
				{
					System.out.println("\nRecord " + count);
					System.out.println("------------------------------");
					System.out.println(quiz.toString());
					found = true;
				}
				
				obj = getNext();
				count++;
			}
			
			if (found == false)
			{
				System.out.println("No record found for Student ID: " + studentId);
			}
		}
	}
	
	// Process 3: Searching by Topic
	public void searchByTopic(String topic)
	{
		if (isEmpty())
		{
			System.out.println("No quiz records found.");
		}
		else
		{
			Object obj = getFirst();
			boolean found = false;
			int count = 1;
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				//check if the input same as our file input
				if (quiz.getTopic().equalsIgnoreCase(topic))
				{
					System.out.println("\nRecord " + count);
					System.out.println("------------------------------");
					System.out.println(quiz.toString());
					found = true;
				}
				
				obj = getNext();
				count++;
			}
			
			if (found == false)
			{
				System.out.println("No record found for topic: " + topic);
			}
		}
	}
	
	// Process 4: Updating
	public boolean updateScore(String studentId, String topic, String date, double newScore)
	{
		if (isEmpty())
		{
			return false;
		}
		
		Object obj = getFirst();
		
		while (obj != null)
		{
			QuizAttempt quiz = (QuizAttempt) obj;
			
			if (quiz.getStudentId().equalsIgnoreCase(studentId) &&
				quiz.getTopic().equalsIgnoreCase(topic) &&
				quiz.getDate().equalsIgnoreCase(date))
			{
				quiz.setScore(newScore);
				return true;
			}
			
			obj = getNext();
		}
		
		return false;
	}
	
	// Process 5: Removal
	public boolean removeRecord(String studentId, String topic, String date)
	{
		if (isEmpty())
		{
			return false;
		}
		
		QuizAttempt firstQuiz = (QuizAttempt) first.data;
		
		if (firstQuiz.getStudentId().equalsIgnoreCase(studentId) &&
			firstQuiz.getTopic().equalsIgnoreCase(topic) &&
			firstQuiz.getDate().equalsIgnoreCase(date))
		{
			removeFromFront();
			return true;
		}
		
		Node temp = first;
		
		while (temp.next != null)
		{
			QuizAttempt nextQuiz = (QuizAttempt) temp.next.data;
			
			if (nextQuiz.getStudentId().equalsIgnoreCase(studentId) &&
				nextQuiz.getTopic().equalsIgnoreCase(topic) &&
				nextQuiz.getDate().equalsIgnoreCase(date))
			{	//If the node we want to remove is the last node
				//update last to become temp.
				if (temp.next == last)
					last = temp;
				//Skip the next node and connect temp directly to the node after it.
				temp.next = temp.next.next;
				return true;
			}
			//If the current next record does not match
			//the system moves forward to check the next record.
			temp = temp.next;
		}
		
		return false;
	}
	
	// Process 6: Generate Academic support list
	public void generateSuportList(Queue queue)
	{
		queue.clear();
		
		if (!isEmpty())
		{
			Object obj = getFirst();
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				
				if (quiz.isFail())
				{
					queue.enqueue(quiz);
				}
				
				obj = getNext();
			}
		}
	}
	
	// Detect repeated failures
	public void detectRepeatedFailures()
	{
		if (isEmpty())
		{
			System.out.println("No quiz records found.");
		}
		else
		{
			Object obj = getFirst();
			boolean found = false;
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				
				if (quiz.isFail())
				{
					int failCount = countFailure(quiz.getStudentId(), quiz.getTopic());
					
					if (failCount >= 2 && alreadyPrinted(quiz) == false)
					{
						System.out.println("\nRepeated Failure Detected");
						System.out.println("------------------------------");
						System.out.println("Student ID   : " + quiz.getStudentId());
						System.out.println("Student Name : " + quiz.getStudentName());
						System.out.println("Class Name   : " + quiz.getClassName());
						System.out.println("Topic        : " + quiz.getTopic());
						System.out.println("Fail Count   : " + failCount);
						found = true;
					}
				}
				
				obj = getNext();
			}
			
			if (found == false)
			{
				System.out.println("No repeated failures detected.");
			}
		}
	}
	//where we count how many times stud fail
	private int countFailure(String studentId, String topic)
	{
		int count = 0;
		
		if (!isEmpty())
		{
			Node temp = first;
			
			while (temp != null)
			{
				QuizAttempt quiz = (QuizAttempt) temp.data;
				
				if (quiz.getStudentId().equalsIgnoreCase(studentId) &&
					quiz.getTopic().equalsIgnoreCase(topic) &&
					quiz.isFail())
				{
					count++;
				}
				
				temp = temp.next;
			}
		}
		
		return count;
	}
	// to prevent duplicate output cuz there's stud fail more than once
	private boolean alreadyPrinted(QuizAttempt currentQuiz)
	{
		Node temp = first;
		
		while (temp != null)
		{
			QuizAttempt quiz = (QuizAttempt) temp.data;
			
			if (quiz == currentQuiz)
			{
				return false;
			}
			
			if (quiz.getStudentId().equalsIgnoreCase(currentQuiz.getStudentId()) &&
				quiz.getTopic().equalsIgnoreCase(currentQuiz.getTopic()) &&
				quiz.isFail())
			{
				return true;
			}
			
			temp = temp.next;
		}
		
		return false;
	}
	//count tot num of quiz stored in Linked List
	public int countRecords()
	{
		int count = 0;
		
		if (!isEmpty())
		{
			Object obj = getFirst();
			
			while (obj != null)
			{
				count++;
				obj = getNext();
			}
		}
		
		return count;
	}
}