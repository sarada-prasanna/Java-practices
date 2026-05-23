package builder;

public class Main {
    public static void main(String[] args) {
        User user = new User.UserBuilder("Sarada","gudu")
                .age(20)
                .phone("123423")
                .address("bbsr")
                .build();
        System.out.println(user);
    }
}
