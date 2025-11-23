public class garden {
    
    static int calculateWateringDays(int totalDaysInWeek, int rainyDays) {
        // Calculation: Days Watered = Total Days - Rainy Days
        return totalDaysInWeek - rainyDays;
    }

    public static void main(String[] args) {
        // Given problem values
        int totalDays = 7;
        int rainyDays = 2;
        
        // Call the method to get the result
        int daysWatered = calculateWateringDays(totalDays, rainyDays);
        
        System.out.println("--- Garden Watering Calculation ---");
        System.out.println("Total Days in Week: " + totalDays);
        System.out.println("Days Rain Prevented Watering: " + rainyDays);
        System.out.println("Number of Days Plants Were Watered: " + daysWatered); 
        System.out.println("Result: " + totalDays + " - " + rainyDays + " = " + daysWatered);
    }
}
