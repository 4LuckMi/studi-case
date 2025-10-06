package com.perpus.management.delivery.controller;

import com.perpus.management.model.Book;
import com.perpus.management.model.Members;
import com.perpus.management.service.BookService;
import com.perpus.management.service.MemberService;

import java.lang.reflect.Member;
import java.time.LocalDateTime;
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
                case 3 -> updateMember();
                case 4 -> deleteMember();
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

        Members.builder().name(name).email(email).createAt(LocalDateTime.now()).build();
        memberService.addMember(member);
        System.out.println("Member successfully created");
    }

    private void listMembers() {
        memberService.getAllMembers().forEach(System.out::println);
    }

    private void updateMember() {
        System.out.println("==== MEMBER UPDATE ====");
        System.out.print("ID member: ");
        Long memberID = Long.parseLong((scanner.nextLine()));

        Members member = memberService.findById(memberID);
        if (member == null) {
            System.out.println("Member not found");
            return;
        }

        System.out.print("Name member: ");
        String nameMember = scanner.nextLine();
        if (!nameMember.isEmpty()) member.setName(nameMember);

        System.out.print("Email Member: ");
        String emailMember = scanner.nextLine();
        if (!emailMember.isEmpty()) member.setEmail(emailMember);

        member.setUpdateAt(LocalDateTime.now());
        memberService.addMember(member);
        System.out.println("Book Updated");
    }

    private void deleteMember() {
        System.out.print("MEMBER ID: ");
        Long id = Long.parseLong(scanner.nextLine());
        memberService.deleteMember(id);
        System.out.print("==== BOOK DELETED ====");
    }
}
