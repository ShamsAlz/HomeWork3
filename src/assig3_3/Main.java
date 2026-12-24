//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Please Type How Many Salads To Prepare:");
        Scanner scan = new Scanner(System.in);
        final int numOfSaladsToPrepare = scan.nextInt();
        System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

        // יצירת מכונה משותפת לכל התהליכונים
        SlicerMachine machine = new SlicerMachine();

        // יצירת התהליכונים
        CucumbersThread cucumbers = new CucumbersThread(machine);
        OnionThread onions = new OnionThread(machine);
        TomatoesThread tomatoes = new TomatoesThread(machine);
        SlicerThread slicer = new SlicerThread(machine, numOfSaladsToPrepare);

        // הפעלת כל התהליכונים במקביל
        cucumbers.start();
        onions.start();
        tomatoes.start();
        slicer.start();

        // המתנה עד שהקוצץ יסיים להכין את כל הסלטים
        slicer.join();

        // שליחת בקשת עצירה לתהליכונים שמזינים את הירקות
        cucumbers.interrupt();
        onions.interrupt();
        tomatoes.interrupt();

        // המתנה עד שכל התהליכונים יסיימו לעבוד
        cucumbers.join();
        onions.join();
        tomatoes.join();

        System.out.println("Done");

        scan.close();
    }
}