package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.TreeSet;

public class Main {
    /*
    TODO:
     - реализовать методы класса CoolNumbers
     - посчитать время поиска введимого номера в консоль в каждой из структуры данных
     - проанализоровать полученные данные
     */

    public static final String COOL_NUMBER = "К999РО123";
    public static final String NOT_COOL_NUMBER = "К996РО123";

    public static void main(String[] args) {
        ArrayList<String> coolNumbers = new ArrayList<>(CoolNumbers.generateCoolNumbers());
        Collections.sort(coolNumbers);

        long start1 = System.nanoTime();
        boolean brute = CoolNumbers.bruteForceSearchInList(coolNumbers, COOL_NUMBER);
        if (brute) {
            System.out.println("Поиск перебором: номер найден, поиск занял " + (System.nanoTime() - start1) + " нс");
        } else {
            System.out.println("Поиск перебором: номер не найден, поиск занял " + (System.nanoTime() - start1) + " нс");
        }

        long start2 = System.nanoTime();
        boolean binary = CoolNumbers.binarySearchInList(coolNumbers, COOL_NUMBER);
        if (binary) {
            System.out.println("Бинарный поиск: номер найден, поиск занял " + (System.nanoTime() - start2) + " нс");
        } else {
            System.out.println("Бинарный поиск: номер не найден, поиск занял " + (System.nanoTime() - start2) + " нс");
        }

        long start3 = System.nanoTime();
        boolean hashSet = CoolNumbers.searchInHashSet(new HashSet<>(coolNumbers), COOL_NUMBER);
        if (hashSet) {
            System.out.println("Поиск в HashSet: номер найден, поиск занял " + (System.nanoTime() - start3) + " нс");
        } else {
            System.out.println("Поиск в HashSet: номер не найден, поиск занял " + (System.nanoTime() - start3) + " нс");
        }

        long start4 = System.nanoTime();
        boolean treeSet = CoolNumbers.searchInTreeSet(new TreeSet<>(coolNumbers), COOL_NUMBER);
        if (treeSet) {
            System.out.println("Поиск в TreeSet: номер найден, поиск занял " + (System.nanoTime() - start4) + " нс");
        } else {
            System.out.println("Поиск в TreeSet: номер не найден, поиск занял " + (System.nanoTime() - start4) + " нс");
        }
    }
}
