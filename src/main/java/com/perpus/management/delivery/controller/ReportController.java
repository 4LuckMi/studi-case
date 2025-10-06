package com.perpus.management.delivery.controller;

import com.perpus.management.dao.BookDAO;
import com.perpus.management.dao.MemberDAO;
import com.perpus.management.dao.RentDAO;
import com.perpus.management.model.Book;
import com.perpus.management.service.ReportService;

import java.util.List;
import java.util.Scanner;

public class ReportController {
    private final ReportService reportService;
    private final Scanner scanner = new Scanner(System.in);

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    public void createReport() {
        System.out.println("==== List Report ===");
        System.out.println("1. Stock Book");
        System.out.println("2. Book Borrowed");
        System.out.println("3. Count Member Borrow Book");
        System.out.println("5. Exit");
        int choice = Integer.parseInt(scanner.nextLine());
        switch(choice) {
            case 1 -> reportService.showStockReport();
            case 2 -> reportService.showBookBorrow();
            case 3 -> reportService.countMemberBorrow();
            case 0 -> {
                return;
            }
            default -> System.out.println("Invalid choice");
        }
    }
}
