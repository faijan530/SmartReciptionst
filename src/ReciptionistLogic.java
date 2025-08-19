public class ReciptionistLogic {
    public static void main(String[] args) {
        String name = "Faijan";
        int age = 21;
        boolean hasPaidFees = true;
        int baseScore = 80;
        int bonus = 5;

        int finalScore = baseScore + bonus;

        boolean isAdult = age >= 18;
        boolean isEligible = finalScore >= 85 && hasPaidFees;

        System.out.println("Welcome, " + name);
        System.out.println("Age: " + age);
        System.out.println("Final Score: " + finalScore);
        System.out.println("Eligible for Registration? " + isEligible);
    }
}

