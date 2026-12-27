//שאמס אלזיאדנה  -214840316
//ספיר שיפרין -325676112
package assig3_2;

public class Gamer extends Thread {

    // מונה את מספר ההטלות המוצלחות של השחקן
    private int goodFlipsCounter = 0;

    // אובייקט המשחק המשותף לשני השחקנים
    private final GamePlay game;

    // בנאי המקבל את אובייקט המשחק
    public Gamer(GamePlay game) {
        this.game = game;
    }

    // פעולה המנהלת את המשחק של השחקן
    public void play() {

        try {

            // כל עוד התהליכון לא הופסק
            // ומספר ההטלות במשחק קטן מ-10
            while (!isInterrupted() && game.getNumOfRounds() < 10) {

                // ביצוע הטלת מטבע
                boolean result = game.flipCoin();

                // אם התקבל עץ מגדילים את הניקוד
                if (result) {
                    goodFlipsCounter++;
                }

                // השחקן ישן למשך שנייה אחת
                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {

            // החזרת מצב ההפסקה של התהליכון
            Thread.currentThread().interrupt();
        }
    }

    // החזרת מספר ההטלות המוצלחות של השחקן
    public int getScore() {
        return goodFlipsCounter;
    }

    // הפעלת פעולת המשחק כאשר התהליכון מתחיל לרוץ
    @Override
    public void run() {
        play();
    }
}