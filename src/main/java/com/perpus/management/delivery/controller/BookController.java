package com.perpus.management.delivery.controller;

import com.perpus.management.dao.BookDAO;
import com.perpus.management.model.Book;
import com.perpus.management.service.BookService;

import java.util.Scanner;

public class BookController {
    private final BookService bookService;
    private final Scanner scanner = new Scanner(System.in);

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public void showMenu() {
        System.out.println("1. Add Book");
        System.out.println("2. Get Book");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Exit");
        int choice = Integer.parseInt(scanner.nextLine());
        switch(choice) {
            case 1 -> createHandler();
            case 2 -> listBook();
            case 3 -> updateHandler();
            case 4 -> deleteBook();
            case 5 -> {
                return;
            }
            default -> System.out.println("Invalid choice");
        }
    }

    private void createHandler() {
        System.out.println("==== BOOK CREATE ====");
        System.out.print("Name Book: ");
        String bookName = scanner.nextLine();
        System.out.print("Author Book: ");
        String bookAuthor = scanner.nextLine();
        System.out.print("Stock Book: ");
        int stock = Integer.parseInt(scanner.nextLine());

        Book book = Book.builder().title(bookName).author(bookAuthor).stock(stock).build();
        bookService.addAndUpdateBook(book);
        System.out.println("==== BOOK CREATED ====");
    }

    private void updateHandler() {
        System.out.println("==== BOOK UPDATE ====");
        System.out.print("ID Book: ");
        Long bookID = Long.parseLong((scanner.nextLine()));

        Book book = bookService.findById(bookID);
        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        System.out.print("Name Book: ");
        String bookName = scanner.nextLine();
        if (!bookName.isEmpty()) book.setTitle(bookName);

        System.out.print("Author Book: ");
        String bookAuthor = scanner.nextLine();
        if (!bookAuthor.isEmpty()) book.setAuthor(bookAuthor);

        bookService.addAndUpdateBook(book);
        System.out.println("Book Updated");
    }

    private void listBook() {
        bookService.findAll().forEach(System.out::println);
    }

    private void deleteBook() {
        System.out.print("Book ID");
        Long id = Long.parseLong(scanner.nextLine());
        bookService.deleteById(id);
        System.out.print("==== BOOK DELETED ====");
    }
}
