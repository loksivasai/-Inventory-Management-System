package Inventory;

class Inventory {
if (it == null) return false;
Item old = new Item(it.getId(), it.getName(), it.getCategory(), it.getQuantity(), it.getPrice(), it.getTags().toArray(new String[0]));
updater.accept(it);
index.update(old, it);
priceSorted.remove(old); priceSorted.add(it);
lowStockPQ.remove(old); lowStockPQ.add(it);
return true;
}


public java.util.List<Item> searchByNameExact(String name) { return mapIdsToItems(index.findByNameExact(name)); }
public java.util.List<Item> searchByNamePrefix(String prefix) { return mapIdsToItems(index.findByNamePrefix(prefix)); }
public java.util.List<Item> searchByCategory(String category) { return mapIdsToItems(index.findByCategory(category)); }
public java.util.List<Item> searchByTag(String tag) { return mapIdsToItems(index.findByTag(tag)); }


private java.util.List<Item> mapIdsToItems(java.util.Collection<Integer> ids) {
java.util.List<Item> list = new java.util.ArrayList<>();
for (Integer id : ids) {
Item it = itemsById.get(id);
if (it != null) list.add(it);
}
return list;
}


public java.util.List<Item> filter(java.util.function.Predicate<Item> pred) {
java.util.List<Item> res = new java.util.ArrayList<>();
for (Item i : itemsById.values()) if (pred.test(i)) res.add(i);
return res;
}


public java.util.List<Item> priceRange(double low, double high) {
Item lowDummy = new Item(Integer.MIN_VALUE, "", "", 0, low);
Item highDummy = new Item(Integer.MAX_VALUE, "", "", 0, high);
java.util.NavigableSet<Item> sub = priceSorted.subSet(lowDummy, true, highDummy, true);
return new java.util.ArrayList<>(sub);
}


public java.util.List<Item> topNExpensive(int n) {
java.util.List<Item> res = new java.util.ArrayList<>();
int i = 0;
for (Item it : priceSorted.descendingSet()) { if (i++ >= n) break; res.add(it); }
return res;
}


public java.util.List<Item> lowStock(int threshold) {
java.util.List<Item> res = new java.util.ArrayList<>();
for (Item i : itemsById.values()) if (i.getQuantity() <= threshold) res.add(i);
res.sort(java.util.Comparator.comparingInt(Item::getQuantity));
return res;
}


public static <T> java.util.List<T> paginate(java.util.List<T> list, int page, int pageSize) {
int from = page * pageSize;
if (from >= list.size()) return java.util.Collections.emptyList();
int to = Math.min(list.size(), from + pageSize);
return list.subList(from, to);
}


public java.util.List<Item> allItemsSorted(java.util.Comparator<Item> cmp) {
java.util.List<Item> list = new java.util.ArrayList<>(itemsById.values());
list.sort(cmp);
return list;
}


public void mergeInventory(Inventory other) {
for (Item it : other.itemsById.values()) {
itemsById.merge(it.getId(), it, (existing, incoming) -> {
existing.setQuantity(existing.getQuantity() + incoming.getQuantity());
index.update(incoming, existing);
priceSorted.remove(incoming); priceSorted.add(existing);
lowStockPQ.remove(incoming); lowStockPQ.add(existing);
return existing;
});
if (!itemsById.containsKey(it.getId())) addItem(it);
}
}
}
