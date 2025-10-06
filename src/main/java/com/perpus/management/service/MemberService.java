package com.perpus.management.service;

import com.perpus.management.dao.MemberDAO;
import com.perpus.management.model.Members;

import java.lang.reflect.Member;
import java.util.List;

public class MemberService {
    private final MemberDAO memberDAO;

    public MemberService(MemberDAO memberDAO) { this.memberDAO = memberDAO; }

    public void addMember(Members member) { memberDAO.save(member); }

    public List<Members> getAllMembers() { return memberDAO.list(); }
}
