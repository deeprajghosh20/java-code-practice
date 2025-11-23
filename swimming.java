public class swimming {

    static int calculateClassAttendance(int totalClasses, int missedClasses) {
       
        return totalClasses - missedClasses;
    }

    public static void main(String[] args) {
        // Given problem values
        int totalClasses = 12;
        int missedClasses = 3;
        
        // Call the method to get the result
        int classesAttended = calculateClassAttendance(totalClasses, missedClasses);
        
        System.out.println("--- Swimming Pool Attendance Calculation ---");
        System.out.println("Total Classes Offered: " + totalClasses);
        System.out.println("Classes Missed: " + missedClasses);
        System.out.println("Number of Classes Attended: " + classesAttended); 
        System.out.println("Result: " + totalClasses + " - " + missedClasses + " = " + classesAttended);
    }
}
