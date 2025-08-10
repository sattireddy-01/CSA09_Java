package Training;

import java.util.*;

public class Hashset {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("satti", "harsha", "raja", "harsha", "tarun");

        Set<String> uniqueNames = new HashSet<>();
        Set<String> duplicateNames = new HashSet<>();

        for (String name : names) {
            // If name already in set, it's a duplicate
            if (!uniqueNames.add(name)) {
                duplicateNames.add(name);
            }
        }

        if (duplicateNames.isEmpty()) {
            System.out.println("No duplicates found.");
        } else {
            System.out.println("Duplicate names: " + duplicateNames);
        }
    }
}
