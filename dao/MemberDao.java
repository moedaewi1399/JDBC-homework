package org.example.library.dao;

import org.example.library.model.Member;

import java.util.List;

public interface MemberDao {
    int addMember(Member member);
    int updateMember(Integer id, Member member);
    List<Member> getMemberList();
}
