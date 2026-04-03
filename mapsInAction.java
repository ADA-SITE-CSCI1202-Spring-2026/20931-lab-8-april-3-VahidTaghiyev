import java.util.*;

public class mapsInAction {
    public static void main(String[] args) {
        HashMap<String,Integer> ages = new HashMap<>();
        
        ages.put("Riyo", 17);
        ages.put("Typhon", 24);
        ages.put("Solo", 28);
        ages.put("Roko", 88);


        System.out.println("=== Enhanced for ===");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("=== Iterator ===");
        Iterator<Map.Entry<String, Integer>> it = ages.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("=== toString ===");
        System.out.println(ages.toString());


        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree   = new TreeMap<>();
        linked.put("Alice", 22); linked.put("Bob", 19);
        linked.put("Charlie", 25); linked.put("Diana", 21);
        tree.put("Alice", 22);   tree.put("Bob", 19);
        tree.put("Charlie", 25); tree.put("Diana", 21);

        System.out.println("HashMap (no order):        " + ages);
        System.out.println("LinkedHashMap (insert order): " + linked);
        System.out.println("TreeMap (alphabetical):    " + tree);

        Map<String, Integer> reversed = new TreeMap<>(Comparator.reverseOrder());
        reversed.put("Alice", 22); reversed.put("Bob", 19);
        reversed.put("Charlie", 25); reversed.put("Diana", 21);
        System.out.println("TreeMap reversed:          " + reversed);

        // HashMap itself can't be sorted, but we can sort its entries into a list
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(ages.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue()); // descending by age

        System.out.println("=== HashMap entries sorted by age descending ===");
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }
}
