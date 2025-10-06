package com.perpus.management.delivery;

import com.perpus.management.config.JPAConfig;
import com.perpus.management.dao.BookDAO;
import com.perpus.management.dao.MemberDAO;
import com.perpus.management.dao.RentDAO;
import com.perpus.management.delivery.controller.BookController;
import com.perpus.management.delivery.controller.MemberController;
import com.perpus.management.delivery.controller.RentController;
import com.perpus.management.delivery.controller.ReportController;
import com.perpus.management.service.BookService;
import com.perpus.management.service.MemberService;
import com.perpus.management.service.RentalService;
import com.perpus.management.service.ReportService;
import jakarta.persistence.EntityManager;

import java.util.Scanner;

public class server {
    private final BookService bookService;
    private final MemberService memberService;
    private final RentalService rentalService;
    private final ReportService reportService;
    private final Scanner input = new Scanner(System.in);

    public server(BookService bookService, MemberService memberService, RentalService rentalService, ReportService reportService) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.rentalService = rentalService;
        this.reportService = reportService;
    }
    
    public void start() {
        while(true){
            System.out.println("==== Library Management System ====");
            System.out.println("1. Book Management System");
            System.out.println("2. Member Management System");
            System.out.println("3. Rentals Management System");
            System.out.println("4. Report Transcation");
            System.out.println("5. Exit");
            System.out.println("Enter your choice : ");
            int choice = input.nextInt();
            switch(choice){
                case 1 -> new BookController(bookService).showMenu();
                case 2 -> new MemberController(memberService).showMenu();
                case 3 -> new RentController(rentalService, bookService).showMenu();
                case 4 -> new ReportController(reportService).createReport();
                case 5 -> {
                    System.out.println("Exit");
                    JPAConfig.disconnect();
                    return;
                }
            }
        }
    }

    public static server serve() {
        EntityManager em = JPAConfig.connect();

        //Book
        BookDAO bd = new BookDAO(em);
        BookService bs = new BookService(bd);

        //Member
        MemberDAO mb = new  MemberDAO(em);
        MemberService ms = new MemberService(mb);

        //Rentals
        RentDAO rd = new RentDAO(em);
        RentalService rs = new RentalService(rd, bd, mb);

        //Report
        ReportService ps = new ReportService(bd, mb, rd);
        return new server(bs, ms, rs, ps);
    }

}
