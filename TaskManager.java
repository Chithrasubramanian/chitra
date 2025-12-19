package service;

	import java.io.File;
	import java.io.FileWriter;
	import java.io.IOException;
import java.util.ArrayList;

import model.Task;

	public class TaskManager {
		
		static ArrayList<Task>  tasks = new ArrayList<Task>();
		String location="C:\\Users\\Acer\\eclipse-workspace\\Taskapp\\file\\tasks.txt";
		
		public void loadTasks() {
			
			Task t1=new Task();
			t1.setTaskId(1);
			t1.setTaskName("Assignment work");
			t1.setPriority("LOW");
			
			Task t2=new Task();
			t2.setTaskId(2);
			t2.setTaskName("Home work");
			t2.setPriority("HIGH");
			
			
			tasks.add(t1);
			tasks.add(t2);
			
		}

		public boolean addTask(String name,String priority) {
			boolean innerCheck=false;
			for (int i = 0; i < tasks.size(); i++) {
					Task task=new Task();
					task.setTaskName(name);
					task.setPriority(priority);
					task.setTaskId(i+1);
					tasks.add (task);
					innerCheck=true;
					break;
				}
			
			
			return innerCheck;
	}
	
		public void viewAllTasks() {
			for (int i = 0; i < tasks.size(); i++) {				
					System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
							+ " | " + tasks.get(i).getPriority());
				}
			}

		
		
		public boolean serachTasks(String keyword) {
			for (int i = 0; i < tasks.size(); i++) {
				if (tasks.get(i).getTaskName().toLowerCase().contains(keyword.toLowerCase())) {
					System.out.println(tasks.get(i).getTaskId()  + " | " + tasks.get(i).getTaskName()
							+ " | " + tasks.get(i).getPriority());
					return true;
				}
			}
			return false;
		}
		
		public void saveFileOnExit() throws IOException {
			File obj = new File(location);

			if (obj.createNewFile()) {
				System.out.println(obj.getName() + " : file is created!");
			} else {
				System.out.println(obj.getName() + " : file is already existed!");
			}

			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		
			
			
			
		

			FileWriter myFile = new FileWriter(location);

			for (int i = 0; i < tasks.size(); i++) {
				if (tasks != null) {
					myFile.write(
							tasks.get(i).getTaskId() + " | " + tasks.get(i).getTaskName() + " | " + tasks.
						
							get(i).getPriority() + "\n");
				}
			}

			myFile.close();

			System.out.println("File is writes !");
		}

	}

