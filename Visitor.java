
/**
 * Write a description of class Visitor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.time.LocalDateTime;

public class Visitor extends Person {
    private String purpose;
    private String contact;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    public Visitor(String name, String purpose, String contact) {
        super(name);
        this.purpose = purpose;
        this.contact = contact;
    }

    public String getPurpose() {
        return purpose;
    }
    public String getContact(){
        return contact;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(LocalDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    @Override
    public String toString() {
        return "Visitor{" +
                "name='" + name + '\'' +
                ", purpose='" + purpose + '\'' +
                ", contact='" + contact + '\'' +
                ", checkInTime=" + checkInTime +
                ", checkOutTime=" + checkOutTime +
                '}';
    }
}
