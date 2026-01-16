
/**
 * Write a description of class VisitorManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VisitorManager {
    private List<Visitor> visitors = new ArrayList<>();

    public void registerVisitor(String name, String purpose, String contact) {
        Visitor visitor = new Visitor(name, purpose, contact);
        visitors.add(visitor);
        System.out.println("Visitor registered: " + name);
    }

    public Visitor findVisitorByName(String name) {
        for (Visitor v : visitors) {
            if (v.getName().equalsIgnoreCase(name)) {
                return v;
            }
        }
        return null;
    }

    public List<Visitor> getAllVisitors() {
        return visitors;
    }

    public void checkInVisitor(String name) {
        Visitor v = findVisitorByName(name);
        if (v != null && v.getCheckInTime() == null) {
            v.setCheckInTime(LocalDateTime.now());
            System.out.println(name + " checked in at " + v.getCheckInTime());
        } else {
            System.out.println("Visitor not found or already checked in.");
        }
    }

    public void checkOutVisitor(String name) {
        Visitor v = findVisitorByName(name);
        if (v != null && v.getCheckOutTime() == null) {
            v.setCheckOutTime(LocalDateTime.now());
            System.out.println(name + " checked out at " + v.getCheckOutTime());
        } else {
            System.out.println("Visitor not found or already checked out.");
        }
    }
}
