package Service;

import Exception.MemberNotFoundException;
import Model.Member;

public class MemberService  extends BaseService<Member, Integer , String> {
    @Override
    public void updateName(Member member , String newName) {
        if (member != null) {
            member.setName(newName);
        }
        throw new MemberNotFoundException("Member not found");
    }
    public void updateEmailMember(Member member , String newEmail) {
        if (member != null) {
            member.setEmail(newEmail);
        }
        throw new MemberNotFoundException("Member not found");
    }
    public void updatePhoneMember(Member member , String newPhone) {
        if (member != null) {
            member.setPhone(newPhone);
        }
        throw new MemberNotFoundException("Member not found");
    }
@Override
    public Member findByName(String name) {
        for (Member member : items) {
            if (member.getName().equals(name)) {
                return member;
            }
        }
        throw new MemberNotFoundException("Member not found");
    }
    @Override
    public Member findByID(Integer id) {
        int left = 0;
        int right = items.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midId = items.get(mid).getId();
            if (midId == id) {
                return items.get(mid);
            } else if (midId > id) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        throw new MemberNotFoundException("Member not found");
    }
}
