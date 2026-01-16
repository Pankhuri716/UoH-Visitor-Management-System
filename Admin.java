
/**
 * Write a description of class Admin here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.List;

public class Admin extends Person {
    private VisitorManager manager;

    public Admin(String name, VisitorManager manager) {
        super(name);
        this.manager = manager;
    }

    public void generateReport() {
        List<Visitor> visitors = manager.getAllVisitors();
        System.out.println("Visitor Log Report by Admin " + name + ":");
        for (Visitor v : visitors) {
            System.out.println(v);
        }
    }
}
