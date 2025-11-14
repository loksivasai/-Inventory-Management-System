package Inventory;
class SearchIndex {
private final java.util.NavigableMap<String, java.util.Set<Integer>> nameTree = new java.util.TreeMap<>();
private final java.util.Map<String, java.util.Set<Integer>> categoryMap = new java.util.HashMap<>();
private final java.util.Map<String, java.util.Set<Integer>> tagMap = new java.util.HashMap<>();


void add(Item it) {
addToMap(nameMap, it.getName().toLowerCase(), it.getId());
addToTree(it.getName().toLowerCase(), it.getId());
addToMap(categoryMap, it.getCategory().toLowerCase(), it.getId());
for (String t : it.getTags()) addToMap(tagMap, t.toLowerCase(), it.getId());
}


void remove(Item it) {
removeFromMap(nameMap, it.getName().toLowerCase(), it.getId());
removeFromTree(it.getName().toLowerCase(), it.getId());
removeFromMap(categoryMap, it.getCategory().toLowerCase(), it.getId());
for (String t : it.getTags()) removeFromMap(tagMap, t.toLowerCase(), it.getId());
}


void update(Item oldItem, Item newItem) {
remove(oldItem);
add(newItem);
}


private void addToMap(java.util.Map<String, java.util.Set<Integer>> m, String key, int id) {
m.computeIfAbsent(key, k -> new java.util.HashSet<>()).add(id);
}
private void removeFromMap(java.util.Map<String, java.util.Set<Integer>> m, String key, int id) {
java.util.Set<Integer> s = m.get(key);
if (s != null) { s.remove(id); if (s.isEmpty()) m.remove(key); }
}


private void addToTree(String key, int id) { addToMap(nameTree, key, id); }
private void removeFromTree(String key, int id) { removeFromMap(nameTree, key, id); }


java.util.Set<Integer> findByNameExact(String name) {
return nameMap.getOrDefault(name.toLowerCase(), java.util.Collections.emptySet());
}


java.util.Set<Integer> findByNamePrefix(String prefix) {
String low = prefix.toLowerCase();
String high = low + Character.MAX_VALUE;
java.util.SortedMap<String, java.util.Set<Integer>> sub = nameTree.subMap(low, true, high, true);
java.util.Set<Integer> result = new java.util.HashSet<>();
for (java.util.Set<Integer> s : sub.values()) result.addAll(s);
return result;
}


java.util.Set<Integer> findByCategory(String category) {
return categoryMap.getOrDefault(category.toLowerCase(), java.util.Collections.emptySet());
}


java.util.Set<Integer> findByTag(String tag) {
return tagMap.getOrDefault(tag.toLowerCase(), java.util.Collections.emptySet());
}
}