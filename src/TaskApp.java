
public class TaskApp {

	public static void main(String[] args) {
		Task t1 = new Task("授業資料の作成","2025-10-16",3);
		Task t2 = new Task("大学祭の準備","2025-10-30",3);
		Task t3 = new Task("オープンキャンパスの準備","2025-10-25",2);
		
		t1.showInfo();
		t2.showInfo();
		t3.showInfo();
	}

}
