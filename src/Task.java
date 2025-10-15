
public class Task {
	String title;
	String dueDate;
	int priority;
	
	Task(){}
	
	Task(String title,String dueDate,int priority){
		this.title = title;
		this.dueDate = dueDate;
		this.priority = priority;
	}
	
	void showInfo() {
		System.out.println("「 "+ title + "」は"+ "期間:" + dueDate + ",優先度:" + priority);
	}
}
