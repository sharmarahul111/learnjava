import java.util.*;
class TodoItems {
	private String todo;
	public TodoItems(String todo){
		this.todo = todo;
	}
	public void setTodo(String s){
		this.todo = s;
	}
	public String getTodo(){
		return this.todo;
	}
}
public class TodoList {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int choice, index;
		String todo;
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
					System.out.print("Enter todo: ");
					todo = sc.nextLine();
					list.add(new TodoItems(todo));
					break;
				case 2:
					System.out.print("Enter todo number: ");
					index = sc.nextInt();
					sc.nextLine();
					while (index > list.size() || index <= 0) {
						System.out.print("Enter valid todo number: ");
						index = sc.nextInt();
					}
					
					System.out.print("Enter todo:");
					todo = sc.nextLine();
					list.set(index-1, new TodoItems(todo));
					break;
				case 3:
					System.out.print("Enter todo number: ");
					index = sc.nextInt();
					sc.nextLine();
					while (index > list.size() || index <= 0) {
						System.out.print("Enter valid todo number: ");
						index = sc.nextInt();
					}
					list.remove(index-1);
				case 4:
					System.out.println("\n==Todo List==");
					for (int i = 0; i < list.size(); i++) {
						System.out.println((i+1)+". "+list.get(i).getTodo());
					}
			
				default:
					break;
			}
		} while (choice != 5);

		sc.close();

	}
}
