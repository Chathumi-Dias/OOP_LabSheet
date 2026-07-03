
package Lab4;

public abstract class StaffMember {

    // StaffMember is abstract because it provides a common design for all staff members and should not be instantiated directly.

    private String fullName;
    private final String staffId;
    protected String department;
    
    private static int staffCount = 0;

    public StaffMember(String fullName, String staffId, String department) {
        this.fullName = fullName;
        this.staffId = staffId;
        this.department = department;
        
        staffCount++;
    }

    public String getFullName() {
        return fullName;
    }

    public String getStaffId() {
        return staffId;
    }

    public String getDepartment() {
        return department;
    }
    public static void showSystemName() {
    System.out.println("Campus Staff Payment System");
}
    public static int getStaffCount() {
    return staffCount;
}

    public final void displayBasicDetails() {
        System.out.println("Full Name: " + fullName);
        System.out.println("Staff ID: " + staffId);
        System.out.println("Department: " + department);
    }

    public abstract double calculateMonthlyPayment();

}
