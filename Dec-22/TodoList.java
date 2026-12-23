import java.util.*;
class TodoItems {
	private String todo;
	private String description;
	public TodoItems(String todo, String description){
		this.todo = todo;
		this.description = description;
	}
	public void setTodo(String s){
		this.todo = s;
	}
	public String getTodo(){
		return this.todo;
	}
	public String getDescription(){
		return this.description;
	}
}
public class TodoList {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int choice, index;
		ArrayList<TodoItems> list = new ArrayList<>();

		System.out.println("-----Todo List Program------");
		System.out.println("1. Add todo");
		System.out.println("2. Update todo");
		System.out.println("3. Delete todo");
		System.out.println("4. Show todo");
		System.out.println("5. Exit");

		do {
			System.out.print("Enter choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {
				case 1:
					list.add(makeTodo());
					break;
				case 2:
					showTodo(list);
					System.out.print("Enter todo number: ");
					index = getValidIndex(list.size());
					list.set(index-1, makeTodo());
					System.out.println("Todo updated.");
					break;
				case 3:
					showTodo(list);
					System.out.print("Enter todo number: ");
					index = getValidIndex(list.size());
					list.remove(index-1);
					System.out.println("Todo deleted.");
					break;
				case 4:
					showTodo(list);
			
				default:
					break;
			}
		} while (choice != 5);

		sc.close();


	}
	public static TodoItems makeTodo(){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter todo: ");
		String todo = sc.nextLine();
		System.out.println("Enter description:");
		String description = sc.nextLine();
		
		return new TodoItems(todo, description);
	}
	public static int getValidIndex(int size){
		Scanner sc = new Scanner(System.in);
		int index = sc.nextInt();
		while (index > size || index <= 0) {
			System.out.print("Enter valid todo number: ");
			index = sc.nextInt();
		}
		sc.nextLine();
		return index;

	}
	public static void showTodo(ArrayList<TodoItems> list){
		System.out.println("\n==Todo List==");
		for (int i = 0; i < list.size(); i++) {
			System.out.println((i+1)+". "+list.get(i).getTodo());
			System.out.println("\t"+list.get(i).getDescription());
			
		}
	}
}
