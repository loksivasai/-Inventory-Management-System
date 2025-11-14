package Inventory;

public class Main {
public static void main(String[] args) {
Inventory inv = new Inventory();
inv.addItem(new Item(1, "Apple iPhone 13", "Electronics", 12, 69999.0, "phone", "apple"));
inv.addItem(new Item(2, "Samsung Galaxy S21", "Electronics", 5, 45999.0, "phone", "samsung"));
inv.addItem(new Item(3, "Logitech Mouse", "Accessories", 50, 1299.0, "mouse", "logitech"));
inv.addItem(new Item(4, "HP Laptop", "Computers", 7, 55999.0, "laptop", "hp"));
inv.addItem(new Item(5, "Apple AirPods", "Accessories", 20, 12999.0, "audio", "apple"));


System.out.println("Search by prefix 'Apple':");
var apples = inv.searchByNamePrefix("Apple");
apples.forEach(System.out::println);


System.out.println("Top 2 expensive items:");
inv.topNExpensive(2).forEach(System.out::println);


System.out.println("Items with tag 'phone':");
inv.searchByTag("phone").forEach(System.out::println);


System.out.println("Price range 1000 to 20000:");
inv.priceRange(1000, 20000).forEach(System.out::println);


System.out.println("Stable sort by category then price:");
java.util.List<Item> snapshot = inv.allItemsSorted(InventoryUtils.chain(java.util.Comparator.comparing(Item::getCategory), InventoryUtils.byPriceAsc()));
snapshot.forEach(System.out::println);


System.out.println("Binary search for 'Logitech Mouse' in name-sorted list:");
java.util.List<Item> nameSorted = inv.allItemsSorted(InventoryUtils.byNameAsc());
int idx = InventoryUtils.binarySearchByName(nameSorted, "Logitech Mouse");
System.out.println("index= " + idx + ", item= " + (idx >=0 ? nameSorted.get(idx) : "not found"));


System.out.println("Low stock (<=7):");
inv.lowStock(7).forEach(System.out::println);


System.out.println("Paginate results (pageSize=2): page 0 ->");
Inventory.paginate(snapshot, 0, 2).forEach(System.out::println);


inv.updateItem(2, item -> { item.setPrice(42999.0); item.setQuantity(3); });
System.out.println("After update (id=2): " + inv.getById(2));


long took = InventoryUtils.timed(() -> inv.allItemsSorted(InventoryUtils.byPriceAsc()));
System.out.println("Sorting snapshot took (ns): " + took);
}
}
