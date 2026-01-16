
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        VisitorManager manager = new VisitorManager();
        System.out.println("Enter admin name: ");
        String adminName = scanner.nextLine();
        System.out.println("Enter security name: ");
        String securityName = scanner.nextLine();
        Security security = new Security(securityName, manager);
        Admin admin = new Admin(adminName, manager);
        
        while(true){
            System.out.println("\n--- Welcome to UoH Visitor Management System ---");
            System.out.println("Select Role:");
            System.out.println("1. Visitor");
            System.out.println("2. Security");
            System.out.println("3. Admin");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int role = scanner.nextInt();
            scanner.nextLine();  
        
            switch(role){
                case 1:
                    boolean back = false;
                    while(!back){
                        System.out.println("1. Register visitor");
                        System.out.println("2. Check In Visitor");
                        System.out.println("3. Check Out Visitor");
                        System.out.println("4. Back");
                        System.out.println("Enter choice: ");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        switch(choice){
                            case 1:
                              System.out.print("Enter name: ");
                            String name = scanner.nextLine();
                             System.out.print("Enter purpose: ");
                            String purpose = scanner.nextLine();
                            System.out.println("Enter contact: ");
                            String contact = scanner.nextLine();
                            manager.registerVisitor(name, purpose, contact);
                            break;
                            case 2:
                            System.out.print("Enter visitor name to check in: ");
                            manager.checkInVisitor(scanner.nextLine());
                            break;
                            case 3:
                            System.out.print("Enter visitor name to check out: ");
                            manager.checkOutVisitor(scanner.nextLine());
                            break;
                            case 4:
                            back = true;
                            break;
                        }
                        
                    }
                    break;
                case 2:
                    System.out.print("Enter visitor name for verification: ");
                    security.verifyAndTrack(scanner.nextLine());
                    break;
                case 3:
                    admin.generateReport();
                    break;
                case 4:
                    System.out.println("Exiting system.");
                    scanner.close();
                    return;
            
                default:
                    System.out.println("Invalid choice.");
                    
                
            }
        }
    

    }
}
