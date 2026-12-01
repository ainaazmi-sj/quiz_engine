public class Queue extends LinkedList
{
	public Queue(){   }
	
	public void enqueue(Object elem)
	{
		insertAtBack(elem);
	}
	
	public Object dequeue()
	{
		return removeFromFront(); 
	}
	
	public Object getFront()
	{
		return getFirst();
	}
	
	public Object getEnd()
	{
		if (isEmpty())
		{
			return null;
		}
		else
		{
			Object obj = removeFromBack();
			insertAtBack(obj);
			return obj;
		}
	}
	
	public void displayQueue()
	{
		if (isEmpty())
		{
			System.out.println("No students in academic support list .");
		}
		else
		{
			Object obj = getFirst();
			int count = 1;
			
			while (obj != null)
			{
				QuizAttempt quiz = (QuizAttempt) obj;
				
				System.out.println("\nNo:" + count);
				System.out.println("------------------------------");
				System.out.println(quiz.toString());
				
				obj = getNext();
				count++;
			}
		}
	}
}