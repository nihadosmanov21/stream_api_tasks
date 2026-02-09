import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

//        System.out.println(filterEvenNumbers()); // task 1

//        System.out.println(convertStrToUpperCase()); // task 2

//        System.out.println(countElementsGreaterThanTen()); // task 3

//        System.out.println(removeNulls()); // task 4

//        System.out.println(findFirstElementStartingA()); // task 5

//        System.out.println(squareAndSortNumbers()); // task 6

//        System.out.println(sumOfEvenNumbers()); // task 7

//        System.out.println(convertListToMap()); // task 8

//        System.out.println(findMaxValue()); // task 9

//        System.out.println(groupStrByLength()); // task 10

//        System.out.println(partitionNumsEvenAndOdd()); // task 11

//        System.out.println(findDuplicateElements()); // task 12

//        System.out.println(flattenListOfLists()); // task 13

//        System.out.println(sortEmployeesBySalary()); // task 14

//        System.out.println(findAverageSalaryOfEmployees()); task 15

//        printAllElements(); // task 16

//        System.out.println(filterNumsGreaterThanFive()); // task 17

//        System.out.println(multiplyEachNumByTwo()); // task 18

//        findLengthOfEachString(); // task 19

//        System.out.println(checkIfAnyNumberIsEven()); // task 20

//        System.out.println(checkAllNumbersArePositive()); // task 21

//        System.out.println(checkIfNoNumberIsNegative()); // task 22

//        System.out.println(sortStringAlphabetically()); // task 23

//        System.out.println(sortNumsInDescendingOrder()); // task 24

//        System.out.println(findMinElement()); // task 25

//        System.out.println(findFirstElement()); // task 26

//        System.out.println(skipFirstTwoElements()); // task 27

//        System.out.println(limitToFirstThreeElements()); // task 28

//        System.out.println(removeDuplicateElements()); // task 29

//        System.out.println(convertIntToStringList()); // task 30

//        System.out.println(joinStringsWithComma()); // task 31

//        System.out.println(findSumOfAllNumbers()); // task 32

//        System.out.println(countOfTotalElements()); // task 33

//        System.out.println(isListEmpty()); // task 34

//        System.out.println(convertListToSet()); // task 35
    }

    static Set<String> convertListToSet() {
        List<String> names = List.of("A", "B", "A");

        return names.stream().map(String::toUpperCase).collect(Collectors.toSet());
    }

    static boolean isListEmpty() {
        List<String> list = List.of();

        return list.stream().count() == 0;
    }

    static long countOfTotalElements() {
        List<String> items = List.of("pen", "pencil", "eraser");

        return items.stream().count();
    }

    static Integer findSumOfAllNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4);

        return numbers.stream().mapToInt(Integer::intValue).sum();
    }

    static String joinStringsWithComma() {
        List<String> words = List.of("A", "B", "C");

        return words.stream().collect(Collectors.joining(", "));
    }

    static List<String> convertIntToStringList() {
        List<Integer> numbers = List.of(1, 2, 3);

        return numbers.stream().map(Object::toString).toList();
    }

    static List<Integer> removeDuplicateElements() {
        List<Integer> numbers = List.of(1, 2, 2, 3, 3, 4);

        return numbers.stream().distinct().toList();
    }

    static List<Integer> limitToFirstThreeElements() {
        List<Integer> numbers = List.of(10, 20, 30, 40, 50);

        return numbers.stream().limit(3).toList();
    }

    static List<Integer> skipFirstTwoElements() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        return numbers.stream().skip(2).toList();
    }

    static String findFirstElement() {
        List<String> names = List.of("Java", "Python", "C++");

        return names.stream().findFirst().get();
    }

    static Integer findMinElement() {
        List<Integer> numbers = List.of(9, 3, 6);

        return numbers.stream().min(Integer::compareTo).get();
    }

    static List<Integer> sortNumsInDescendingOrder() {
        List<Integer> numbers = List.of(4, 1, 7, 2);

        return numbers.stream().sorted(Comparator.reverseOrder()).toList();
    }

    static List<String> sortStringAlphabetically() {
        List<String> names = List.of("Banana", "Apple", "Mango");

        return names.stream().sorted().toList();
    }

    static boolean checkIfNoNumberIsNegative() {
        List<Integer> numbers = List.of(1, 2, 3);

        return numbers.stream().noneMatch(n -> n < 0);
    }

    static boolean checkAllNumbersArePositive() {
        List<Integer> numbers = List.of(1, 2, 3, -1);

        return numbers.stream().allMatch(n -> n > 0);
    }

    static boolean checkIfAnyNumberIsEven() {
        List<Integer> numbers = List.of(1, 3, 5, 6);

        return numbers.stream().anyMatch(number -> number % 2 == 0);
    }

    static void findLengthOfEachString() {
        List<String> words = List.of("java", "stream");

        words.stream().forEach(word -> System.out.println(word + ": " + word.length()));
    }

    static List<Integer> multiplyEachNumByTwo() {
        List<Integer> numbers = List.of(1, 2, 3);

        return numbers.stream().map(x -> x * 2).toList();
    }

    static List<Integer> filterNumsGreaterThanFive() {
        List<Integer> numbers = List.of(1, 4, 6, 8, 2);

        return numbers.stream().filter(number -> number > 5).toList();
    }

    static void printAllElements() {
        List<String> names = List.of("A", "B", "C");

        names.stream().forEach(System.out::println);
    }

    static List<String> flattenListOfLists() {
        List<List<String>> list = List.of(
                List.of("A", "B"),
                List.of("C", "D")
        );

        return list.stream().flatMap(List::stream).toList();
    }

    static List<Integer> findDuplicateElements() {
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 3, 5);


        return numbers.stream().filter(num -> {
            System.out.println(Collections.frequency(numbers, num));
            return Collections.frequency(numbers, num) > 1;
        }).distinct().toList();
    }

    static Map<Boolean, List<Integer>> partitionNumsEvenAndOdd() {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        HashMap<Boolean, List<Integer>> booleanListHashMap = new HashMap<>();
        booleanListHashMap.put(true, new ArrayList<>());
        booleanListHashMap.put(false, new ArrayList<>());

        numbers.stream().forEach(number -> {
//            booleanListHashMap.computeIfAbsent(number % 2 == 0, k ->  new ArrayList<>()).add(number);
            booleanListHashMap.computeIfPresent(number % 2 == 0, (k, v) -> {
                v.add(number);
                return v;
            });
        });

        return booleanListHashMap;
    }

    static Map<Integer, List<String>> groupStrByLength() {
        List<String> words = List.of("a", "bb", "ccc", "dd");

        Map<Integer, List<String>> integerListMap = new HashMap<>();

        words.stream().forEach(word -> {
            List<String> wordList = List.of();
            integerListMap.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        });

        return integerListMap;

    }

    static Double findAverageSalaryOfEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Employee 1", 2000));
        employees.add(new Employee("Employee 2", 3000));
        employees.add(new Employee("Employee 3", 500));
        employees.add(new Employee("Employee 4", 1500));

        System.out.println(employees.stream().max((a, b) -> a.compareTo(b)).get());

        return employees.stream().collect(Collectors.averagingDouble((employee) -> employee.salary));
    }

    static List<Employee> sortEmployeesBySalary() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Employee 1", 1500));
        employees.add(new Employee("Employee 2", 1000));
        employees.add(new Employee("Employee 3", 3000));
        employees.add(new Employee("Employee 4", 2300));

        return employees.stream().sorted().toList();
    }

    static Integer findMaxValue() {
        List<Integer> numbers = List.of(10, 50, 30);

        Comparator<Integer> comparator = Integer::compareTo;
        return numbers.stream().max(Integer::compare).get();
    }


    static List<Integer> filterEvenNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        return numbers.stream().filter(number -> number % 2 == 0).toList();
    }

    static List<String> convertStrToUpperCase() {
        List<String> names = List.of("java", "stream", "api");

        return names.stream().map(String::toUpperCase).toList();
    }

    static long countElementsGreaterThanTen() {
        List<Integer> nums = List.of(5, 10, 15, 20);

        return nums.stream().filter(number -> number > 10).count();
    }

    static List<String> removeNulls() {
        List<String> data = Arrays.asList("A", null, "B", null, "C");

        return data.stream().filter(Objects::nonNull).toList();
    }

    static String findFirstElementStartingA() {

        List<String> names = List.of("Bob", "Alice", "Andrew", "Charlie");

        return names.stream().filter(name -> name.charAt(0) == 'A').findFirst().get();
    }

    static List<Integer> squareAndSortNumbers() {
        List<Integer> numbers = List.of(3, 1, 4, 2);

        return numbers.stream().map(number -> number * number).sorted().toList();
    }

    static Integer sumOfEvenNumbers() {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        return numbers.stream().filter(number -> number % 2 == 0).mapToInt(number -> number).sum();
    }

    static HashMap<String, Integer> convertListToMap() {
        List<String> words = List.of("apple", "banana", "kiwi");

        HashMap<String, Integer> map = new HashMap<>();
        words.stream().forEach(word -> map.put(word, word.length()));

        return map;
    }


}
