package selectionSort;

public class SelectionSort {
	public static void main(String[] args) {
		ArrayStack S = new ArrayStack();
		ArrayStack T = new ArrayStack();
		
		S.push(8);
		S.push(14);
		S.push(19);
		S.push(25);
		S.push(4);
		S.push(50);
		S.push(2);
		
		// Sort S
		while(!S.isEmpty()) {
			int x = (int)S.pop();
			while(!T.isEmpty() && ((int)T.top() < x)) {
				S.push(T.pop());
			}
			T.push(x);
		}
		
		while(!T.isEmpty()) {
			System.out.print(T.pop() + " ");
		}
		System.out.println();
	}
}
