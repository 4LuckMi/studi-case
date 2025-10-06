package com.perpus.management.service;

import com.perpus.management.dao.MemberDAO;
import com.perpus.management.model.Members;
import jakarta.persistence.EntityNotFoundException;

import java.lang.reflect.Member;
import java.time.LocalDateTime;
import java.util.List;

public class MemberService {
    private final MemberDAO memberDAO;

    public MemberService(MemberDAO memberDAO) { this.memberDAO = memberDAO; }

    public void addMember(Members member) {
        member.setCreateAt(LocalDateTime.now());
        memberDAO.save(member); }

    public List<Members> getAllMembers() { return memberDAO.list(); }
    public Members findById(Long id){
        return memberDAO.getById(id).orElseThrow(() -> new EntityNotFoundException("Member with id: " + id + " not found"));
    }

    public void deleteMember(Long id) {
        memberDAO.delete(id);
    }

}


