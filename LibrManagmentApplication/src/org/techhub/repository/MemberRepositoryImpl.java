package org.techhub.repository;

import org.techhub.model.MemberModel;

public class MemberRepositoryImpl implements MemberRepository {

	private static MemberModel members[] = new MemberModel[100];
	private static int index = 0;
    public MemberRepositoryImpl() {
       
    }

    // Add Member
    @Override
    public boolean isAddNewMember(MemberModel model) {

        if (index < members.length) {
            members[index] = model;
            index++;
            return true;
        }

        return false;
    }

    // View All Members
    @Override
    public MemberModel[] getAllMembers() {
        return members;
    }

    // Search Member
    @Override
    public MemberModel searchMember(String email) {

        email = email.trim();

        for (int i = 0; i < index; i++) {

            if (members[i] != null &&
                members[i].getEmail().trim().equalsIgnoreCase(email)) {

                return members[i];
            }
        }

        return null;
    }

    // Delete Member
    @Override
    public boolean deleteMember(String email) {

        email = email.trim();

        for (int i = 0; i < index; i++) {

            if (members[i] != null &&
                members[i].getEmail().trim().equalsIgnoreCase(email)) {

                for (int j = i; j < index - 1; j++) {
                    members[j] = members[j + 1];
                }

                members[index - 1] = null;
                index--;

                return true;
            }
        }

        return false;
    }
}