//שאמס אלזיאדנה  -214840316
//ספיר שיפרין -325676112
package assig3_2;

public class Judge extends Thread {

    // אובייקט המשחק המשותף לשופט ולשחקנים
    private final GamePlay game;

    // בנאי המקבל את אובייקט המשחק
    public Judge(GamePlay game) {
        this.game = game;
    }

    // הפעולה שמתבצעת כאשר תהליכון השופט מתחיל לרוץ
    @Override
    public void run() {

        try {

            // כל עוד השופט לא קיבל בקשת הפסקה
            while (!isInterrupted()) {

                // הפיכת המטבע ללא זמין
                game.makeCoinAvail(false);

                // המתנה של שנייה אחת
                Thread.sleep(1000);

                // הפיכת המטבע לזמין עבור השחקנים
                game.makeCoinAvail(true);

                // המתנה של חצי שנייה
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {

            // החזרת מצב ההפסקה של התהליכון
            Thread.currentThread().interrupt();
        }
    }
}