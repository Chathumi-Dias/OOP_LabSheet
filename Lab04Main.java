
package Lab4;

public class Lab04Main {

    public static void main(String[] args) {

        StaffMember.showSystemName();
        System.out.println();

        UniversityPolicy.showPolicyHeader();
        System.out.println("University: " + UniversityPolicy.UNIVERSITY_NAME);
        System.out.println();

        Lecturer lecturer1 = new Lecturer(
                "John Silva",
                "L001",
                "ICT",
                3,
                50000
        );

        Lecturer lecturer2 = new Lecturer(
                "Kamal Perera",
                "L002",
                "Computer Science",
                4,
                45000
        );

        LabAssistant assistant = new LabAssistant(
                "Nimal Perera",
                "LA001",
                "ICT",
                80,
                1500
        );

        System.out.println("----- Lecturer 1 -----");
        lecturer1.displayLecturerDetails();
        System.out.println("Monthly Payment: " + lecturer1.calculateMonthlyPayment());
        System.out.println("Bonus: " +
                UniversityPolicy.calculateBonus(lecturer1.calculateMonthlyPayment()));

        System.out.println();

        System.out.println("----- Lecturer 2 -----");
        lecturer2.displayLecturerDetails();
        System.out.println("Monthly Payment: " + lecturer2.calculateMonthlyPayment());
        System.out.println("Bonus: " +
                UniversityPolicy.calculateBonus(lecturer2.calculateMonthlyPayment()));

        System.out.println();

        System.out.println("----- Lab Assistant -----");
        assistant.displayLabAssistantDetails();
        System.out.println("Monthly Payment: " + assistant.calculateMonthlyPayment());
        System.out.println("Bonus: " +
                UniversityPolicy.calculateBonus(assistant.calculateMonthlyPayment()));

        System.out.println();

        System.out.println("Total Staff Members: " + StaffMember.getStaffCount());

        // staffCount is static because all staff objects share one common counter.
        // UniversityPolicy is final, so it cannot be inherited by other classes.
    }

}