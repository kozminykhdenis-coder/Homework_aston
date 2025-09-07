package StreamTest;

import java.util.*;

class Book {
        private String title;
        private String author;
        private int year;
        private int pages;

        public Book(String title, String author, int year, int pages) {
            this.title = title;
            this.author = author;
            this.year = year;
            this.pages = pages;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public int getYear() { return year; }
        public int getPages() { return pages; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Book book = (Book) o;
            return year == book.year && pages == book.pages &&
                    Objects.equals(title, book.title) &&
                    Objects.equals(author, book.author);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, author, year, pages);
        }

        @Override
        public String toString() {
            return title + " by " + author + " (" + year + "), " + pages + " pages";
        }
    }

    class Student {
        private String name;
        private List<Book> books;

        public Student(String name, List<Book> books) {
            this.name = name;
            this.books = books;
        }

        public String getName() { return name; }
        public List<Book> getBooks() { return books; }

        @Override
        public String toString() {
            return "Student: " + name + ", Books: " + books.size();
        }
    }

    public class Main {
        public static void main(String[] args) {
            List<Book> books1 = Arrays.asList(
                    new Book("Java Basics", "John Smith", 2010, 300),
                    new Book("Algorithms", "Alice Brown", 2005, 450),
                    new Book("Data Structures", "Bob Wilson", 2015, 280),
                    new Book("Web Development", "Carol Davis", 2020, 520),
                    new Book("Database Systems", "David Miller", 1998, 400)
            );

            List<Book> books2 = Arrays.asList(
                    new Book("Machine Learning", "Emma Taylor", 2018, 600),
                    new Book("Python Programming", "Frank Moore", 2012, 350),
                    new Book("Network Security", "Grace Lee", 2008, 480),
                    new Book("Mobile Apps", "Henry Clark", 2019, 320),
                    new Book("Cloud Computing", "Ivy White", 2021, 550)
            );

            List<Book> books3 = Arrays.asList(
                    new Book("AI Fundamentals", "Jack Harris", 2017, 420),
                    new Book("Blockchain", "Karen Martin", 2016, 380),
                    new Book("IoT Systems", "Leo Anderson", 2022, 290),
                    new Book("Cyber Security", "Mia Thompson", 2003, 510),
                    new Book("Big Data", "Nick Garcia", 2014, 470)
            );

            List<Book> books4 = Arrays.asList(
                    new Book("Java Advanced", "Olivia Martinez", 2011, 330),
                    new Book("C++ Programming", "Paul Robinson", 2007, 410),
                    new Book("Software Engineering", "Quinn Lewis", 2013, 490),
                    new Book("Game Development", "Rachel Walker", 2009, 360),
                    new Book("Operating Systems", "Sam Young", 2001, 440)
            );

            List<Book> books5 = Arrays.asList(
                    new Book("DevOps Handbook", "Tom Hall", 2018, 370),
                    new Book("Microservices", "Uma King", 2020, 430),
                    new Book("React Native", "Victor Scott", 2019, 310),
                    new Book("Angular Framework", "Wendy Green", 2015, 340),
                    new Book("Vue.js Guide", "Xander Adams", 2021, 290)
            );

            // Создаем студентов
            List<Student> students = Arrays.asList(
                    new Student("Student1", books1),
                    new Student("Student2", books2),
                    new Student("Student3", books3),
                    new Student("Student4", books4),
                    new Student("Student5", books5)
            );

            // Единый стрим для выполнения всех операций
            students.stream()
                    // Вывести в консоль каждого студента
                    .peek(System.out::println)
                    // Получить для каждого студента список книг
                    .map(Student::getBooks)
                    // Получить книги (преобразовать List<List<Book>> в Stream<Book>)
                    .flatMap(List::stream)
                    // Отсортировать книги по количеству страниц
                    .sorted(Comparator.comparingInt(Book::getPages))
                    // Оставить только уникальные книги
                    .distinct()
                    // Отфильтровать книги, выпущенные после 2000 года
                    .filter(book -> book.getYear() > 2000)
                    // Ограничить стрим на 3 элементах
                    .limit(3)
                    // Получить из книг годы выпуска
                    .map(Book::getYear)
                    // При помощи методов короткого замыкания вернуть Optional
                    .findFirst()
                    // Вывести результат
                    .ifPresentOrElse(
                            year -> System.out.println("Год выпуска найденной книги: " + year),
                            () -> System.out.println("Книга отсутствует")
                    );
        }
    }

