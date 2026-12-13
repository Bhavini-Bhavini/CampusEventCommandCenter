package practice;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class JavaConceptsPractice {

    public static void showMenu(Scanner sc) {
        while (true) {
            System.out.println("\n===== JAVA CONCEPTS PRACTICE =====");
            System.out.println("1. OOP: Inheritance, Abstraction, Interface and Polymorphism");
            System.out.println("2. Arrays, Strings and Wrapper Classes");
            System.out.println("3. Collections, Iterators and Sorting");
            System.out.println("4. Generics, Lambda Expressions and Stream API");
            System.out.println("5. Exception Handling");
            System.out.println("6. File Handling: Byte and Character Streams");
            System.out.println("7. Back to Main Menu");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    oopDemo();
                    break;
                case "2":
                    arrayStringDemo();
                    break;
                case "3":
                    collectionsDemo();
                    break;
                case "4":
                    genericsLambdaStreamDemo();
                    break;
                case "5":
                    exceptionDemo();
                    break;
                case "6":
                    fileStreamsDemo();
                    break;
                case "7":
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void oopDemo() {
        System.out.println("\n--- OOP CONCEPTS ---");
        CampusActivity activity1 = new Workshop(
                "Java Basics", "Aarav", "Programming");
        CampusActivity activity2 = new Seminar(
                "AI Trends", "Meera", "Guest Speaker");

        activity1.displayDetails();
        System.out.println();
        activity2.displayDetails();

        System.out.println("\nThis demonstrates:");
        System.out.println("Class and object, constructor, this/super, inheritance,");
        System.out.println("method overriding, abstraction, interface and polymorphism.");
    }

    private static void arrayStringDemo() {
        System.out.println("\n--- ARRAYS ---");
        int[][] attendance = {
            {1, 1, 0},
            {1, 0, 1}
        };

        for (int i = 0; i < attendance.length; i++) {
            for (int j = 0; j < attendance[i].length; j++) {
                System.out.print(attendance[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n--- STRINGS ---");
        String first = "Campus";
        String second = "Campus";
        String third = new String("Campus");

        System.out.println("String comparison using equals(): " + first.equals(third));
        System.out.println("String pool reference comparison: " + (first == second));
        System.out.println("New object reference comparison: " + (first == third));
        System.out.println("Uppercase: " + first.toUpperCase());
        System.out.println("Contains pus: " + first.contains("pus"));
        System.out.println("Formatted: " + String.format("Event: %s, Seats: %d", "Java Day", 50));

        StringBuilder builder = new StringBuilder("Campus");
        builder.append(" Event");
        System.out.println("StringBuilder: " + builder);

        StringBuffer buffer = new StringBuffer("Student");
        buffer.append(" Registration");
        System.out.println("StringBuffer: " + buffer);

        System.out.println("\n--- WRAPPER CLASSES ---");
        String numberText = "25";
        Integer number = Integer.valueOf(numberText);
        int seats = number.intValue();
        System.out.println("String to Integer: " + number);
        System.out.println("Integer to int: " + seats);
        System.out.println("Autoboxing example: " + Integer.valueOf(10));
    }

    private static void collectionsDemo() {
        System.out.println("\n--- LISTS ---");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Workshop");
        arrayList.add("Seminar");
        arrayList.add("Hackathon");
        System.out.println("ArrayList: " + arrayList);

        LinkedList<String> linkedList = new LinkedList<>(arrayList);
        linkedList.addFirst("Orientation");
        System.out.println("LinkedList: " + linkedList);

        System.out.println("\n--- SETS ---");
        HashSet<String> hashSet = new HashSet<>(arrayList);
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>(arrayList);
        TreeSet<String> treeSet = new TreeSet<>(arrayList);
        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);

        System.out.println("\n--- MAPS ---");
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(3, "Hackathon");
        hashMap.put(1, "Workshop");
        hashMap.put(2, "Seminar");
        System.out.println("HashMap: " + hashMap);

        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>(hashMap);
        TreeMap<Integer, String> treeMap = new TreeMap<>(hashMap);
        System.out.println("LinkedHashMap: " + linkedHashMap);
        System.out.println("TreeMap: " + treeMap);

        System.out.println("\n--- QUEUE AND DEQUE ---");
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        System.out.println("Queue: " + queue);
        System.out.println("Removed: " + queue.poll());

        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        System.out.println("Deque: " + deque);

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(10);
        priorityQueue.offer(20);
        System.out.println("PriorityQueue removes smallest first: " + priorityQueue.poll());

        System.out.println("\n--- ITERATOR AND LISTITERATOR ---");
        Iterator<String> iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        ListIterator<String> listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.next();
        }
        while (listIterator.hasPrevious()) {
            System.out.println("Reverse: " + listIterator.previous());
        }

        System.out.println("\n--- SORTING ---");
        List<Integer> numbers = new ArrayList<>(Arrays.asList(40, 10, 30, 20));
        Collections.sort(numbers);
        System.out.println("Natural order: " + numbers);
        Collections.sort(numbers, Comparator.reverseOrder());
        System.out.println("Comparator reverse order: " + numbers);

        List<ActivityScore> scores = new ArrayList<>();
        scores.add(new ActivityScore("Workshop", 80));
        scores.add(new ActivityScore("Seminar", 95));
        scores.add(new ActivityScore("Hackathon", 70));

        Collections.sort(scores);
        System.out.println("Comparable (score ascending): " + scores);

        scores.sort((a, b) -> b.score - a.score);
        System.out.println("Comparator (score descending): " + scores);
    }

    private static class ActivityScore implements Comparable<ActivityScore> {
        private String name;
        private int score;

        public ActivityScore(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public int compareTo(ActivityScore other) {
            return this.score - other.score;
        }

        @Override
        public String toString() {
            return name + " - " + score;
        }
    }

    private static void genericsLambdaStreamDemo() {
        System.out.println("\n--- GENERICS ---");
        List<String> activities = Arrays.asList("Workshop", "Seminar", "Hackathon");
        GenericSearch<String> search = new GenericSearch<>();
        String found = search.searchById(
                activities,
                item -> item.equals("Seminar") ? 2 : 0,
                2);
        System.out.println("Generic search result: " + found);

        System.out.println("\n--- LAMBDA ---");
        activities.forEach(item -> System.out.println("Activity: " + item));

        System.out.println("\n--- STREAM API ---");
        List<String> filtered = activities.stream()
                .filter(item -> item.length() > 7)
                .map(item -> item.toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Filtered and sorted activities: " + filtered);

        List<Integer> values = Arrays.asList(1, 2, 2, 3, 4, 5);
        List<Integer> result = values.stream()
                .distinct()
                .skip(1)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("distinct(), skip(), limit(): " + result);
    }

    private static void exceptionDemo() {
        System.out.println("\n--- EXCEPTION HANDLING ---");

        try {
            int value = Integer.parseInt("not-a-number");
            System.out.println(value);
        } catch (NumberFormatException e) {
            System.out.println("Unchecked exception handled: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes.");
        }

        try {
            validateCapacity(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Custom validation message: " + e.getMessage());
        }

        try {
            FileReader reader = new FileReader("missing-practice-file.txt");
            reader.close();
        } catch (IOException | SecurityException e) {
            System.out.println("Checked/related file error handled: " + e.getMessage());
        }
    }

    private static void validateCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
    }

    private static void fileStreamsDemo() {
        System.out.println("\n--- FILE HANDLING ---");
        String fileName = "Java_Practice.txt";

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            String message = "Campus Event Command Centre";
            output.write(message.getBytes());
            System.out.println("Byte stream: data written.");
        } catch (IOException e) {
            System.out.println("Byte stream error: " + e.getMessage());
        }

        try (FileInputStream input = new FileInputStream(fileName)) {
            int data;
            System.out.print("Byte stream read: ");
            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Byte stream read error: " + e.getMessage());
        }

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Student event report");
            System.out.println("Character stream: data written.");
        } catch (IOException e) {
            System.out.println("Character stream write error: " + e.getMessage());
        }

        try (FileReader reader = new FileReader(fileName)) {
            int data;
            System.out.print("Character stream read: ");
            while ((data = reader.read()) != -1) {
                System.out.print((char) data);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Character stream read error: " + e.getMessage());
        }

        try (FileReader fileReader = new FileReader(fileName)) {
            StreamTokenizer tokenizer = new StreamTokenizer(fileReader);
            System.out.println("StreamTokenizer output:");
            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (tokenizer.ttype == StreamTokenizer.TT_WORD) {
                    System.out.println("Word: " + tokenizer.sval);
                }
            }
        } catch (IOException e) {
            System.out.println("Tokenizer error: " + e.getMessage());
        }
    }
}
