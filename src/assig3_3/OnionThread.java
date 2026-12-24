//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

public class OnionThread extends Thread {

    private final SlicerMachine slicerMachine;

    // בנאי המקבל את המכונה המשותפת
    public OnionThread(SlicerMachine slicerMachine) {
        this.slicerMachine = slicerMachine;
    }

    @Override
    public void run() {
        try {
            // הוספת בצלים כל עוד לא התקבלה בקשת עצירה
            while (!isInterrupted()) {
                slicerMachine.addOneOnion();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}