package org.techhub.service;

import org.techhub.model.MemberModel;
import org.techhub.repository.MemberRepository;
import org.techhub.repository.MemberRepositoryImpl;

public class MemberServiceImpl implements MemberService {

    MemberRepository memberRepo = new MemberRepositoryImpl();

    @Override
    public boolean isAddNewMember(MemberModel model) {

        if (model.getEmail().trim().length() == 0
                || model.getContact().trim().length() == 0) {

            return false;
        }

        return memberRepo.isAddNewMember(model);
    }

    @Override
    public MemberModel[] getAllMembers() {
        return memberRepo.getAllMembers();
    }

    @Override
    public MemberModel searchMember(String email) {
        return memberRepo.searchMember(email);
    }

    @Override
    public boolean deleteMember(String email) {
        return memberRepo.deleteMember(email);
    }

}