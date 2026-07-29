package org.techhub.repository;

import org.techhub.model.MemberModel;

public interface MemberRepository {

	// Add New Member
	public boolean isAddNewMember(MemberModel model);

	// View All Members
	public MemberModel[] getAllMembers();

	// Search Member
	public MemberModel searchMember(String email);

	// Delete Member
	public boolean deleteMember(String email);

}