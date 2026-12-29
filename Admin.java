//680610745 Thitichaya Pongsri
import java.time.LocalDate;

public class Admin extends User {
    public Admin(String name, int year, int month, int date) {
        super(name, year, month, date);
    }

    public Admin() {
        super();
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | User type: admin ";
    }

    public String getInfo(boolean full) {
        if (full) {
            return super.getInfo() + " " + LocalDate.now();
        }
        return "Name: " + this.name;
    }

    public int getAge() {
        if (this.dob == null) {
            return 0;
        }
        return LocalDate.now().getYear() - this.dob.getYear();
    }

    @Override
    public String getBirthdayGreeting() {
        String base = super.getBirthdayGreeting();
        if (isBirthday()) {
            return base + " You are " + getAge() + " years old!";
        }
        return base;
    }
}
