public class Node
{// allows all quiz records to be connected one after another
	Object data;
	Node next;
	
	Node(Object obj)
	{
		data = obj;
		next = null;
	}
}