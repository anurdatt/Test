import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {


    static class Employee {
        int id;
        String name;

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        // Override equals() and hashCode()
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Employee employee = (Employee) obj;
            return id == employee.id && Objects.equals(name, employee.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, name);
        }

        @Override
        public String toString() {
            return "{id=" + id + ", name='" + name + "'}";
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }
    }

    @FunctionalInterface
    public static interface MyFuncInter {
        int add(int x, int y);
    }

    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Apple", "Orange", "Banana", "Apple");
        //Group by frequency
        Map<String, Long> groupedFruits = fruits.stream().collect(Collectors.groupingBy(f -> f, Collectors.counting()));
        System.out.println(groupedFruits);

        //Sort by frequency
        Map<String, Long> sortedFruits = groupedFruits.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue())) //Descending
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));

        System.out.println(sortedFruits);

        //uniq list of Objects
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice"),
                new Employee(2, "Bob"),
                new Employee(1, "Alice"), //Duplicate
                new Employee(3, "Charlie")
        );

        List<Employee> uniqEmployees = employees.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println(uniqEmployees);

        List<Employee> uniqueEmployees = new ArrayList<>(new LinkedHashSet<>(employees));

        System.out.println(uniqueEmployees);

        List<Employee> uniqListMap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e, (existing, replacement) -> existing))
                .values()
                .stream()
                .collect(Collectors.toList());

        System.out.println(uniqListMap);

        //Serial sequential filtered items
        Map<Integer, String> serializedEmployees = IntStream.range(1, employees.size())
                .filter(i -> employees.get(i).getName().length() > 3)
                .boxed()
                .collect(Collectors.toMap(i -> i+1, i-> employees.get(i).getName()));

        System.out.println(serializedEmployees);

//        IntStream.range(1, employees.size())
//                .mapToObj(i -> employees.get(i))
//                .collect(Collectors.toMap(e -> new AtomicInteger(1)::getAndIncrement, Employee::getName));

        AtomicInteger ai = new AtomicInteger(1);
        Map<Integer, String> sequentialEmployees = employees.stream()
                .filter(emp -> emp.getName().length() > 3)
                .collect(Collectors.toMap( e -> ai.getAndIncrement(), Employee::getName, (existing, replacement) -> existing, LinkedHashMap::new));

        System.out.println(sequentialEmployees);

        MyFuncInter mfi = (a, b) -> a + b;
        System.out.println(mfi.add(3, 5));

        BiFunction<Integer, Integer, Integer> sum = (i, j) -> i + j;
        System.out.println(sum.apply(5, 7));

        Predicate<Integer> greaterThanZero = x -> Optional.ofNullable(x).isPresent() && x > 0;
        System.out.println(greaterThanZero.test(null));


        // Finding Unique Pairs (x, y) That Sum to a Target Value in Java 8
        List<Integer> numbers = Arrays.asList(2, 7, 4, 5, 3, 6, 8, 2, 7, 4);

        // Fetch unique pairs
        Set<List<Integer>> result = findPairs(numbers, 10);

        // Print the result
        result.forEach(System.out::println);


    }

    private static Set<List<Integer>> findPairs(List<Integer> numbers, int target) {
        Set<Integer> seen = new HashSet<>();    // Stores numbers seen so far
        Set<List<Integer>> result = new HashSet<>();    // Stores unique pairs

        numbers.stream().forEach( number -> {
            int complement = target - number;
            if (seen.contains(complement)) {
                // Store sorted pair to avoid duplicate pairs (e.g., (3,7) and (7,3))
                List<Integer> uniqPair = Arrays.asList(Math.min(number, complement), Math.max(complement, number));
                result.add(uniqPair);
            }
            seen.add(number); // Mark number as seen
        });
        return result;
    }
}
