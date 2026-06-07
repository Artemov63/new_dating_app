import model.User;

public class DatingApp {
    public static void main(String[] args) {
        User leonid = new User();
        User buharik = new User();

        leonid.setFirstName("Ljonja");
        leonid.setLastName("Pensionerov");
        leonid.setPhoneNumber("2 707 333 0");

        buharik.setFirstName("Buharidze");
        buharik.setLastName("Butilochkin");

        System.out.println(leonid.getFirstName() + " " + leonid.getLastName() + " " + leonid.getPhoneNumber());
        buharik.printWelcomeMessage();
    }
}
