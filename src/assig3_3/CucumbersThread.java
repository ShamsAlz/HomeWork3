//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

public class CucumbersThread extends Thread {

    private final SlicerMachine slicerMachine;

    // בנאי המקבל את המכונה המשותפת
    public CucumbersThread(SlicerMachine slicerMachine) {
        this.slicerMachine = slicerMachine;
    }

    @Override
    public void run() {
        try {
            // כל עוד לא ביקשו מהתהליכון להפסיק לעבוד
            while (!isInterrupted()) {
                slicerMachine.addOneCucumber();
            }
        } catch (InterruptedException e) {
            // סימון התהליכון ככזה שקיבל בקשת עצירה
            Thread.currentThread().interrupt();
        }
    }
}