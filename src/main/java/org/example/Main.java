package org.example;


import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("a", 5),
                new Person("b", 10),
                new Person("s", 23)
        );

        people.stream()
                .reduce(0, (currAge, person) -> currAge + person.age, Integer::sum);

        people.stream()
                .mapToInt(Person::getAge)
                .sum();
    }

    static class Person {
        String name;
        int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }


        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }

}