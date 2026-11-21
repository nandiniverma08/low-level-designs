package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MemberService {

    // Stores members using memberId as the key
    private Map<String, Member> members = new HashMap<>();

    // Register a new member
    public void registerMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        if (members.containsKey(member.getMemberId())) {
            throw new RuntimeException("Member already exists");
        }

        members.put(member.getMemberId(), member);
    }

    // Find member using memberId
    public Member getMemberById(String memberId) {

        Member member = members.get(memberId);

        if (member == null) {
            throw new RuntimeException("Member not found");
        }

        return member;
    }

    // Deactivate an existing member
    public void deactivateMember(String memberId) {

        Member member = getMemberById(memberId);

        member.deactivate();
    }

    // Get all registered members
    public List<Member> getAllMembers() {

        return new ArrayList<>(members.values());
    }

}
