public class running {

    static int calculateTotalLaps(int totalDays, int daysMissed, int lapsPerDay) {
        int daysRan = totalDays - daysMissed;
        return daysRan * lapsPerDay;
    }

    public static void main(String[] args) {
        int totalDaysInPeriod = 6;
        int daysMissed = 1;
        int lapsPerDay = 5;
        int totalLapsCompleted = calculateTotalLaps(totalDaysInPeriod, daysMissed, lapsPerDay);
        
        System.out.println("--- Running Track Calculation ---");
        System.out.println("Days Intended to Run: " + totalDaysInPeriod);
        System.out.println("Days Missed: " + daysMissed);
        System.out.println("Laps Per Day: " + lapsPerDay);
        System.out.println("Days Actually Ran: " + (totalDaysInPeriod - daysMissed));
        System.out.println("Total Laps Completed: " + totalLapsCompleted); 
        System.out.println("Result: (" + totalDaysInPeriod + " - " + daysMissed + ") * " + lapsPerDay + " = " + totalLapsCompleted);
    }
}
