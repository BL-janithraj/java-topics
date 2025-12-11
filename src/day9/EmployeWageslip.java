package day9;

public class EmployeWageslip {

    // 1. Check Employee is Present or Absent - Use ((RANDOM)) for Attendance Check
    static void attendanceCheck(int a) {
            int isPresent = 1;

            if (a == isPresent) {
                System.out.println("isPresent");
            } else{
                System.out.println("isnotPresent");
            }
    }



    static void dailyWage(int wage, int hour, String type) {
        switch(type) {
            case "fullTime":         System.out.println(" wage per hour is = " + wage);
                System.out.println(" full day hours = " + hour );
                System.out.println("Daily Employee Wage = " + wage*hour);

                break;

            case "partTime":         System.out.println(" wage per hour is = " + wage);
                System.out.println(" part time hours = " + hour );
                System.out.println("Part time Employee Wage = " + wage*hour);

        }
    }

    static void dailyWage(int wage, int hour, String type, int days) {
        switch(type) {
            case "fullTime":         System.out.println(" wage per hour is = " + wage);
                System.out.println(" full day hours = " + hour );
                System.out.println("working days = " + days);
                System.out.println("Employee Wage = " + wage*hour*days);

                break;

            case "partTime":         System.out.println(" wage per hour is = " + wage);
                System.out.println(" part time hours = " + hour );
                System.out.println("Part time Employee Wage = " + wage*hour*days);

        }
    }

    static void calculatemaxhourswithdays( int FULL_TIME_HOUR, int PART_TIME_HOUR, int WAGE_PER_HOUR, int MAX_WORKING_DAYS, int MAX_WORKING_HOURS) {

        int totalHours = 0;
        int totalDays = 0;
        int totalWage = 0;
        while (totalDays < MAX_WORKING_DAYS && totalHours < MAX_WORKING_HOURS) {
            totalDays++;

            // Random attendance: 0 = Absent, 1 = Full-Time, 2 = Part-Time
            int empCheck = (int)(Math.random() * 3);
            int empHours = 0;

            switch (empCheck) {
                case 1:
                    empHours = FULL_TIME_HOUR;
                    System.out.print("Day " + totalDays + ": Full-Time Employee, ");
                    break;

                case 2:
                    empHours = PART_TIME_HOUR;
                    System.out.print("Day " + totalDays + ": Part-Time Employee, ");
                    break;

                default:
                    empHours = 0;
                    System.out.print("Day " + totalDays + ": Absent, ");
            }

            // Ensure total hours do not exceed MAX_WORKING_HOURS
            if (totalHours + empHours > MAX_WORKING_HOURS) {
                empHours = MAX_WORKING_HOURS - totalHours;
            }

            int dailyWage = empHours * WAGE_PER_HOUR;
            totalWage += dailyWage;
            totalHours += empHours;

            System.out.println("Hours Worked = " + empHours + ", Daily Wage = " + dailyWage);
        }

        System.out.println("\nTotal Working Days = " + totalDays);
        System.out.println("Total Working Hours = " + totalHours);
        System.out.println("Total Employee Wage for the Month = " + totalWage);

    }




    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program on Master Branch");
        int b = (int)(Math.random()*2);
        System.out.println(b);
        attendanceCheck(b);
        // 2. Calculate Daily
        //Employee Wage - Assume Wage per Hour is 20 - Assume Full Day Hour is 8
        dailyWage(20, 8, "fullTime");
        dailyWage(8, 8, "partTime");
        //calculate for 20 days
        dailyWage(30, 5, "fullTime", 20);

        // Calculate Wages till
        //a condition of total
        //working hours or
        //days is reached for
        //a month - Assume 100 hours and 20 days
        calculatemaxhourswithdays(8, 8, 20, 20, 100);

    }
}
