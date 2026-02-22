package Dto;

public class MemberDto {
    private String name;
    private String email;
    private  String Phone;
    public MemberDto(String name, String email, String Phone) {
        this.name = name;
        this.email = email;
        this.Phone = Phone;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return Phone;
    }
    public String toString() {
        return "Name : " +  getName() + " | " + "Email : " + getEmail() + " | " + " Phone : " + getPhone();
    }
}
