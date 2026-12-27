//שאמס אלזיאדנה  -214840316
//ספיר שיפרין -325676112

package assig3_2;

import java.util.Random;

public class GamePlay {

    // שדה המתאר האם המטבע זמין
    private boolean coin_available_ = false;

    // מונה ההטלות שבוצעו במשחק
    private int rounds_counter_ = 0;

    // מספר ההטלות המקסימלי במשחק
    private static final int MAX_ROUNDS = 10;

    // אובייקט להגרלת תוצאת המטבע
    private final Random random = new Random();

    // עדכון זמינות המטבע
    public synchronized void makeCoinAvail(boolean val) {

        coin_available_ = val;

        // אם המטבע זמין מעירים את כל התהליכונים הממתינים
        if (coin_available_) {
            notifyAll();
        }
    }

    // פעולה המבצעת הטלת מטבע
    public synchronized boolean flipCoin()
            throws InterruptedException {

        // המתנה כל עוד המטבע אינו זמין והמשחק לא הסתיים
        while (!coin_available_ && rounds_counter_ < MAX_ROUNDS) {

            System.out.println(
                Thread.currentThread().getName()
                + " is waiting for coin"
            );

            wait();
        }

        // מניעת חריגה ממספר ההטלות המותר
        if (rounds_counter_ >= MAX_ROUNDS) {
            return false;
        }

        // הדפסת שם השחקן שמטיל את המטבע
        System.out.println(
            Thread.currentThread().getName()
            + " is flipping coin"
        );

        // המטבע אינו זמין בזמן ההטלה
        makeCoinAvail(false);

        try {
            // הגדלת מספר ההטלות
            rounds_counter_++;

            // הגרלת מספר אקראי 0 או 1
            int result = random.nextInt(2);

            // עץ מחזיר אמת ופלי מחזיר שקר
            return result == 1;

        } finally {
            // החזרת המטבע למצב זמין והערת הממתינים
            makeCoinAvail(true);
        }
    }

    // החזרת מספר ההטלות שבוצעו במשחק
    public synchronized int getNumOfRounds() {
        return rounds_counter_;
    }
}