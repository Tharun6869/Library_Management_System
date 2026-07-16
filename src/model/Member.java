package model;

public class Member {

    private int memberId;
    private String memberName;
    private String email;
    private String phoneNumber;
    private int booksIssued;

    // Constructor
    public Member(int memberId, String memberName, String email, String phoneNumber) {

        this.memberId = memberId;
        this.memberName = memberName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.booksIssued = 0;
    }

    // Getters

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getBooksIssued() {
        return booksIssued;
    }

    // Setters

    public void setMemberId(int memberId) {

        if(memberId <= 0){
            throw new IllegalArgumentException("Member ID must be greater than 0.");
        }

        this.memberId = memberId;
    }

    public void setMemberName(String memberName) {

        if(memberName == null || memberName.trim().isEmpty()){
            throw new IllegalArgumentException("Member name cannot be empty.");
        }

        this.memberName = memberName;
    }

    public void setEmail(String email) {

        if(email == null || !email.contains("@")){
            throw new IllegalArgumentException("Invalid Email.");
        }

        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {

        if(phoneNumber.length() != 10){
            throw new IllegalArgumentException("Phone number must contain 10 digits.");
        }

        this.phoneNumber = phoneNumber;
    }

    public void setBooksIssued(int booksIssued) {
        this.booksIssued = booksIssued;
    }

    // Methods

    public void issueBook() {
        booksIssued++;
    }

    public void returnBook() {

        if(booksIssued > 0){
            booksIssued--;
        }

    }

    @Override
    public String toString() {

        return "\nMember ID      : " + memberId +
                "\nMember Name    : " + memberName +
                "\nEmail          : " + email +
                "\nPhone Number   : " + phoneNumber +
                "\nBooks Issued   : " + booksIssued;
    }

}