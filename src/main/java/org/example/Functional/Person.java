package org.example.Functional;

import java.util.List;


class Person {
    String name;
    int age;
    String city;


    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return "Person{" + "name='" + name + '\'' + ", age=" + age + ", city='" + city + '\'' + '}';
    }
}

// Class for products
class Product {
    String name;
    String category;
    double price;
    int stock;

    // Constructor, Getters, toString...

    public Product(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return "Product{" + "name='" + name + '\'' + ", category='" + category + '\'' + ", price=" + price + ", stock=" + stock + '}';
    }
}

// Class for orders, containing products
class Order {
    int orderId;
    String customerName;
    List<Product> products;

    // Constructor, Getters, toString...

    public Order(int orderId, String customerName, List<Product> products) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.products = products;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Product> getProducts() {
        return products;
    }

    @Override
    public String toString() {
        return "Order{" + "orderId=" + orderId + ", customerName='" + customerName + '\'' + '}';
    }
}
