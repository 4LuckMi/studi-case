package com.perpus.management.delivery.controller;

import com.perpus.management.config.JPAConfig;
import com.perpus.management.model.Book;
import com.perpus.management.model.Rentals;
import com.perpus.management.service.BookService;
import com.perpus.management.service.RentalService;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Scanner;

public class RentController {
    private final RentalService rentalService;
    private final BookService bookService;
    private final Scanner scanner = new Scanner(System.in);

    public RentController(RentalService rentalService, BookService bookService) {
        this.bookService = bookService;
        this.rentalService = rentalService;
    }

    public void showMenu()  {
        while (true) {
            System.out.println("==== RENTAL BOOK ====");
            System.out.println("1. Rent a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. View Rentals");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            int choise = scanner.nextInt();
            scanner.nextLine();

            switch (choise) {
                case 1: rentBook();
                case 2: returnBook();
                case 3: viewRentals();
                case 0: {
                    return;
                }
            }
        }
    }

    public void rentBook() {
        System.out.println("==== List Book ====");
        var showBook = bookService.findAll();
        showBook.forEach(System.out::println);
        System.out.print("ID Book: ");
        Long bookid = Long.parseLong((scanner.nextLine()));
        System.out.print("ID Member: ");
        Long memberid = Long.parseLong((scanner.nextLine()));
        rentalService.rentBook(bookid, memberid);
        System.out.println("Book Rented successfully!");
    }

    public void returnBook() {
        rentalService.getAllRentals().toString();
        System.out.print("ID Rental: ");
        Long rentId = Long.parseLong(scanner.nextLine());
        rentalService.returnBook(rentId);
        System.out.println("Book Returned successfully!");
    }

    public void viewRentals() {
        System.out.println("==== View Rentals ===");
        List<Rentals> listRentals = rentalService.getAllRentals();
        listRentals.forEach(System.out::println);
    }
}
