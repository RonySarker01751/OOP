import java.util.Scanner;

public class Member {
    private String name;
    private int membershipYears;

    public void setDetails(String name, int membershipYears) {
        this.name = name;
        this.membershipYears = membershipYears;
    }


    public void displayDetails() {
        System.out.println("Member Name: " + name);
        System.out.println("Membership Duration: " + membershipYears + " years");
    }


    public void calculateBorrowLimit() {
        if (membershipYears < 2) {
            System.out.println("Borrow Limit: 2 books");
        } else {
            System.out.println("Borrow Limit: 5 books");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Member member1 = new Member();
        System.out.print("Enter member name: ");
        String name1 = sc.nextLine();
        System.out.print("Enter membership years: ");
        int years1 = sc.nextInt();
        sc.nextLine();
        member1.setDetails(name1, years1);

        System.out.println("\n--- Member Information ---");
        member1.displayDetails();
        member1.calculateBorrowLimit();
        sc.close();
    }
}
