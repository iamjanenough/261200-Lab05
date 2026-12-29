//680610745 Thitichaya Pongsri
import java.time.LocalDate;

public class Lab05 {
    public static void main(String[] args) {
        User john = new User("John", 1954, 2, 18);
        System.out.println(john.getInfo());

        Admin nicolas = new Admin("Nicolas", 1964, 1, 7);
        System.out.println(nicolas.getInfo());
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getInfo(false));

        LocalDate today = LocalDate.now();
        int sampleYear = today.getYear() - 20;

        User birthdayUser = new User("John", sampleYear, today.getMonthValue(), today.getDayOfMonth());
        Admin birthdayAdmin = new Admin("Nicolas", sampleYear, today.getMonthValue(), today.getDayOfMonth());

        System.out.println(birthdayUser.getBirthdayGreeting());
        System.out.println(birthdayAdmin.getBirthdayGreeting());
    }
}
