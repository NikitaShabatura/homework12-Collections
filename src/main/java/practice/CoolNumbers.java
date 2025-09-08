package practice;

import java.util.*;

public class CoolNumbers {

    public static List<String> generateCoolNumbers() {
        ArrayList<String> coolNumbers = new ArrayList<>();
        String[] letters = {"А", "В", "Е", "К", "М", "Н", "О", "Р", "С", "Т", "У", "Х"};
        for (int x = 0; x < letters.length; x++) {
            for (int y = 0; y < letters.length; y++) {
                for (int z = 0; z < letters.length; z++) {
                    for (int n = 111; n < 1000; n += 111) {
                        for (int r = 1; r < 200; r++) {
                            if (r < 10) {
                                coolNumbers.add(letters[x] + n + letters[y] + letters[z] + "0" + r);
                                continue;
                            }
                            coolNumbers.add(letters[x] + n + letters[y] + letters[z] + r);
                        }
                    }
                }
            }
        }
        return coolNumbers;
    }

    public static boolean bruteForceSearchInList(List<String> list, String number) {
        if (list.contains(number)) {
            return true;
        }
        return false;
    }

    public static boolean binarySearchInList(List<String> sortedList, String number) {
        int index = Collections.binarySearch(sortedList, number);
        if (index >= 0) {
            return true;
        }
        return false;
    }

    public static boolean searchInHashSet(HashSet<String> hashSet, String number) {
        if (hashSet.contains(number)) {
            return true;
        }
        return false;
    }

    public static boolean searchInTreeSet(TreeSet<String> treeSet, String number) {
        if (treeSet.contains(number)) {
            return true;
        }
        return false;
    }

}
