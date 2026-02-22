package Model;

import Model.Enum.BookStatus;
import Model.Enum.MemberStatus;

public class Member {
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private int counter;
    private MemberStatus status;
    public Member(Integer id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.status = MemberStatus.ACTIVE;
    }
    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void minusCounter() {
        if (counter > 0) {
            this.counter--;
        }
    }
    public int getCounter() {
        return counter;
    }
    public void markAsLoaned (){
        this.status = MemberStatus.HAS_LOAN;
        counter++;
    }
    public void markAsAvailable(){
        this.status = MemberStatus.ACTIVE;
    }
    public boolean isAvailable() {
        return status == MemberStatus.ACTIVE;
    }
    public String toString() {
        return "Member [name  : " + getName() + ", Id : " + getId() + ", email : " + getEmail() + ", phone  :" + getPhone();
    }
}
