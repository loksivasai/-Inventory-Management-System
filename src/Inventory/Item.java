package Inventory;

public class Item {
private final int id;
private String name;
private String category;
private int quantity;
private double price;
private final java.util.Set<String> tags = new java.util.HashSet<>();
private final java.time.Instant createdAt;


public Item(int id, String name, String category, int quantity, double price, String... tags) {
this.id = id;
this.name = name;
this.category = category;
this.quantity = quantity;
this.price = price;
this.tags.addAll(java.util.Arrays.asList(tags));
this.createdAt = java.time.Instant.now();
}


public int getId() { return id; }
public String getName() { return name; }
public String getCategory() { return category; }
public int getQuantity() { return quantity; }
public double getPrice() { return price; }
public java.util.Set<String> getTags() { return java.util.Collections.unmodifiableSet(tags); }
public java.time.Instant getCreatedAt() { return createdAt; }


public void setName(String name) { this.name = name; }
public void setCategory(String category) { this.category = category; }
public void setQuantity(int quantity) { this.quantity = quantity; }
public void setPrice(double price) { this.price = price; }
public void addTag(String tag) { this.tags.add(tag); }
public void removeTag(String tag) { this.tags.remove(tag); }


@Override
public String toString() {
return String.format("Item{id=%d, name='%s', cat='%s', qty=%d, price=%.2f, tags=%s}", id, name, category, quantity, price, tags);
}
}
