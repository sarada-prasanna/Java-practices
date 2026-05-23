package src;

public class Main {
	public static void main(String[] args) {
		System.out.println("hello");
		SwiggyStore swiggyStore = new SwiggyStore();
		swiggyStore.addItems(new FoodItem());
		swiggyStore.addItems(new FoodItem());
		
		swiggyStore.addItems(new GroceryItemAdapter(new GroceryProduct()));
	}
}
