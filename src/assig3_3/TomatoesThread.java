//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

public class TomatoesThread extends Thread {

    private final SlicerMachine slicerMachine;

    // בנאי המקבל את המכונה המשותפת
    public TomatoesThread(SlicerMachine slicerMachine) {
        this.slicerMachine = slicerMachine;
    }

    @Override
    public void run() {
        try {
            // הוספת עגבניות כל עוד לא התקבלה בקשת עצירה
            while (!isInterrupted()) {
                slicerMachine.addOneTomato();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}