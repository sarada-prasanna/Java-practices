package src;

//class no - 4
public class GroceryItemAdapter implements Item
{
	private GroceryItem groceryItem;
	
	public GroceryItemAdapter(GroceryItem groceryItem) {
		this.groceryItem = groceryItem;
	}

	@Override
	public String getItemName() {
		return groceryItem.getName();
	}

	@Override
	public String getPrice() {
		return groceryItem.getprice();
	}

	@Override
	public String getrestaurantName() {
		return groceryItem.getStorename();
	}

}
