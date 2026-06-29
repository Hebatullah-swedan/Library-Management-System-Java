package LibrarySystem;

public class Member {

    private String name;
    private String email;
    private String subscriptionStatus;

    public Member(String name, String email, String subscriptionStatus) {
        this.name = name;
        this.email = email;
        this.subscriptionStatus = subscriptionStatus;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSubscriptionStatus() {
        return subscriptionStatus;
    }

}