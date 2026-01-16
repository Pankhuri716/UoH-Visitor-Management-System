
/**
 * Write a description of class Security here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Security extends Person {
    private VisitorManager manager;

    public Security(String name, VisitorManager manager) {
        super(name);
        this.manager = manager;
    }

    public void verifyAndTrack(String visitorName) {
        Visitor visitor = manager.findVisitorByName(visitorName);
        if (visitor != null) {
            System.out.println("Security " + name + " verified: " +
                    visitor.getName() + " - Purpose: " + visitor.getPurpose());
        } else {
            System.out.println("Visitor not found for verification.");
        }
    }
}
