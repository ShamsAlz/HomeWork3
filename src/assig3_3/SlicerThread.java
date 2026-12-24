//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

public class SlicerThread extends Thread {

    private final SlicerMachine slicerMachine;
    private final int numOfSalads;

    // בנאי המקבל את המכונה ואת כמות הסלטים להכנה
    public SlicerThread(SlicerMachine slicerMachine, int numOfSalads) {
        this.slicerMachine = slicerMachine;
        this.numOfSalads = numOfSalads;
    }

    @Override
    public void run() {
        try {
            // הכנת סלטים עד להגעה לכמות המבוקשת
            while (!isInterrupted() &&
                   slicerMachine.getNumOfPreparedSalads() < numOfSalads) {

                slicerMachine.sliceVegetables();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}