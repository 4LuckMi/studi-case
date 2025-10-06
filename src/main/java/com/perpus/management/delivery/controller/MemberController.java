package com.perpus.management.delivery.controller;

import com.perpus.management.model.Members;
import com.perpus.management.service.BookService;
import com.perpus.management.service.MemberService;

import java.lang.reflect.Member;
import java.util.List;
import java.util.Scanner;

public class MemberController {
    private final MemberService memberService;
    private final Scanner scanner = new Scanner(System.in);

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    public void showMenu() {
        while (true) {
            System.out.println("===== MEMBER MANAGEMENT =====");
            System.out.println("1. Add Member");
            System.out.println("2. Get All Member");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("0. Back");
            System.out.print("Choice Menu: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createMember();
                case 2 -> listMembers();
                case 0 -> { return; }
                default -> System.out.println("invalid choice");
            }
        }
    }

    private void createMember() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Members member = new Members();
        member.setName(name);
        member.setEmail(email);

        Members.builder().name(name).email(email).build();
        memberService.addMember(member);
        System.out.println("Member successfully created");
    }

    private void listMembers() {
        List<Members> members = memberService.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("no member in list.");
            return;
        }
        members.toString();

    }
}
