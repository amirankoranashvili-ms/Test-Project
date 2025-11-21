package org.example.Functional;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExercise {

    public static List<Person> getPeople() {
        return List.of(
                new Person("Alice", 25, "New York"),
                new Person("Bob", 30, "London"),
                new Person("Charlie", 25, "New York"),
                new Person("David", 42, "London"),
                new Person("Eve", 28, "Paris"),
                new Person("Frank", 50, "Tokyo")
        );
    }

    public static List<Product> getProducts() {
        return List.of(
                new Product("Laptop", "Electronics", 1200.00, 10),
                new Product("Smartphone", "Electronics", 800.00, 30),
                new Product("Headphones", "Electronics", 150.00, 50),
                new Product("Coffee Maker", "Appliances", 80.00, 25),
                new Product("Blender", "Appliances", 45.00, 15),
                new Product("Book: Sci-Fi", "Books", 20.00, 100),
                new Product("Book: History", "Books", 30.00, 40)
        );
    }

    public static List<Order> getOrders() {
        List<Product> products = getProducts();
        return List.of(
                new Order(1, "Alice", List.of(products.get(0), products.get(2))), // Laptop, Headphones
                new Order(2, "David", List.of(products.get(1), products.get(3), products.get(5))), // Smartphone, Coffee, Book
                new Order(3, "Eve", List.of(products.get(4), products.get(6))) // Blender, Book
        );
    }

    public static void main(String[] args) {

        List<Person> people = getPeople();
        List<Product> products = getProducts();
        List<Order> orders = getOrders();

//        Filter: Create a List<Person> containing only people younger than 30.
        List<Person> young = people.stream()
                .filter(person -> person.age < 30)
                .toList();

//        Map: Create a List<String> containing just the names of all people.
        List<String> names = people.stream()
                .map(Person::getName)
                .toList();

//        Filter & Map: Create a List<String> containing the names of people who live in "London".
        List<String> londonNames = people.stream()
                .filter(person -> "London".equals(person.city))
                .map(Person::getName)
                .toList();

//        Map (Transformation): Create a new List<Product> where all "Electronics" have received a 10% price increase.
        List<Product> inflation = products.stream()
                .map(product -> "Electronics".equals(product.name) ?
                        new Product(product.name, product.category, product.price * 1.1, product.stock) :
                        product)
                .toList();

//        Get a Set<String> of all unique cities where people live.
        Set<String> cities = people.stream()
                .map(Person::getCity)
                .collect(Collectors.toSet());

//        Create a List<String> of all product names, sorted alphabetically.
        List<String> productNamesSorted = products.stream()
                .map(Product::getName)
                .sorted()
                .toList();

//        Create a List<Person> sorted by age, from oldest to youngest (descending).
        List<Person> peopleOldFirst = people.stream()
                .sorted(Comparator.comparing(Person::getAge).reversed())
                .toList();

//        Create a List<Person> sorted first by city (alphabetically) and then by name (alphabetically)
        List<Person> list = people.stream()
                .sorted(Comparator.comparing(Person::getCity)
                        .thenComparing(Person::getName))
                .toList();

//        Create a Map<String, List<Person>> that groups people by their city.
        Map<String, List<Person>> collect = people.stream()
                .collect(Collectors.groupingBy(Person::getCity));


//        Create a Map<String, Long> that counts how many people live in each city.
        Map<String, Long> collect1 = people.stream()
                .collect(Collectors.groupingBy(Person::getCity, Collectors.counting()));

//        --------------------------------------------------

//        Calculate the total stock of all products using reduce(). (Start with an identity of 0).
        Integer reduce = products.stream()
                .mapToInt(Product::getStock)
                .sum();

//        Find the Product with the highest price.
        Product expensive = products.stream()
                .max(Comparator.comparing(Product::getPrice))
                .orElse(null);

//        Calculate the total value (price * stock) of all products in the "Electronics" category.
        Double reduce1 = products.stream()
                .filter(p -> "Electronics".equals(p.getCategory()))
                .mapToDouble(p -> p.getStock() * p.getPrice())
                .sum()
//                .map(p -> p.getPrice() * p.getStock())
//                .reduce(Double::sum)
//                .orElse(-1.0)
                ;

//        Create a single List<Product> containing all products from all orders.
        List<Product> list1 = orders.stream()
                .flatMap(ord -> ord.getProducts().stream())
                .toList();

//        Create a List<Product> containing all products from all orders that cost more than $100.
        List<Product> list2 = orders.stream()
                .flatMap(ord -> ord.getProducts().stream())
                .filter(p -> p.getPrice() > 100)
                .toList();

        //--------------------------------------------------

//        Calculate the average price of all "Appliances" using a parallel stream.
        double v = products.parallelStream()
                .filter(p -> "Appliances".equals(p.getCategory()))
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);

//        Use a parallel stream to filter all products with stock > 20, then map them to their names.
//        Finally, use sequential() before collecting to a List and print a debug message (using peek)
//        to show which thread is collecting. (This demonstrates switching stream modes).
        List<String> list3 = products.parallelStream()
                .filter(p -> p.getStock() > 20)
                .map(Product::getName)
                .sequential()
                .peek(n -> System.out.println(Thread.currentThread().getName() + ": " + n))
                .toList();

        System.out.println(list3);

        Optional<Integer> intopt = Optional.of(4);


    }

}