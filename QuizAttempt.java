public class QuizAttempt{
	//attributes
	private String studentId;
	private String studentName;
	private String className;
	private String topic;
	private double score;
	private String date;
	
	//constructor
	public QuizAttempt(String studentId,String studentName,String className,String topic,double score,String date){
		this.studentId=studentId;
		this.studentName=studentName;
		this.className=className;
		this.topic=topic;
		this.score=score;
		this.date=date;
	}
	//setter
	public void setStudentId(String studentId){
		this.studentId=studentId;
	}
	public void setStudentName(String studentName){
		this.studentName=studentName;
	}
	public void setClassName(String className){
		this.className=className;
	}
	public void setTopic(String topic){
		this.topic=topic;
	}
	public void setScore(double score){
		this.score=score;
	}
	public void setDate(String date){
		this.date=date;
	}
	//getter
	public String getStudentId(){
		return studentId;
	}
	public String getStudentName(){
		return studentName;
	}
	public String getClassName(){
		return className;
	}
	public String getTopic(){
		return topic;
	}
	public double getScore(){
		return score;
	}
	public String getDate(){
		return date;
	}
	//isFails
	public boolean isFail() {
    return score < 50;
	}
	//toString
	public String toString(){
		return("Student Id:"+studentId+"\nStudent Name:"+studentName+
		"\nStudent's class name:"+className+"\nTopic:"+topic+"\nScore:"+score+"\nDate:"+date	);
	}
	
}