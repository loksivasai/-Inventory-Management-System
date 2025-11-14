package Inventory;

class InventoryUtils {
public static java.util.Comparator<Item> byNameAsc() { return java.util.Comparator.comparing(Item::getName).thenComparingInt(Item::getId); }
public static java.util.Comparator<Item> byPriceAsc() { return java.util.Comparator.comparingDouble(Item::getPrice).thenComparingInt(Item::getId); }
public static java.util.Comparator<Item> byPriceDesc() { return byPriceAsc().reversed(); }
public static java.util.Comparator<Item> byQuantityDesc() { return java.util.Comparator.comparingInt(Item::getQuantity).reversed().thenComparingInt(Item::getId); }


@SafeVarargs
public static java.util.Comparator<Item> chain(java.util.Comparator<Item>... comps) {
java.util.Comparator<Item> res = comps[0];
for (int i = 1; i < comps.length; ++i) res = res.thenComparing(comps[i]);
return res;
}


public static int binarySearchByName(java.util.List<Item> sortedByName, String target) {
int lo = 0, hi = sortedByName.size() - 1;
target = target.toLowerCase();
while (lo <= hi) {
int mid = (lo + hi) >>> 1;
String midName = sortedByName.get(mid).getName().toLowerCase();
int cmp = midName.compareTo(target);
if (cmp < 0) lo = mid + 1;
else if (cmp > 0) hi = mid - 1;
else {
while (mid > 0 && sortedByName.get(mid-1).getName().equalsIgnoreCase(target)) mid--;
return mid;
}
}
return -(lo + 1);
}


public static void stableSort(java.util.List<Item> items, java.util.Comparator<Item> cmp) { items.sort(cmp); }


public static long timed(Runnable r) { long s = System.nanoTime(); r.run(); return System.nanoTime() - s; }
}
