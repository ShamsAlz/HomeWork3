//שאמס אלזיאדנה  -214840316
//ספיר שיפרין -325676112
package assig3_2;

public class Main {

    public static void main(String[] args) {

        // יצירת משחק חדש
        GamePlay game = new GamePlay();

        // יצירת שני שחקנים המשתמשים באותו משחק
        Gamer player1 = new Gamer(game);
        Gamer player2 = new Gamer(game);

        // יצירת שופט עבור אותו משחק
        Judge judge = new Judge(game);

        // הפעלת השופט והשחקנים
        judge.start();
        player1.start();
        player2.start();

        try {

            // המתנה לסיום שני השחקנים
            player1.join();
            player2.join();

            // עצירת השופט לאחר סיום המשחק
            judge.interrupt();

            // המתנה לסיום תהליכון השופט
            judge.join();

            // השוואת הניקוד והכרזה על המנצח
            if (player1.getScore() > player2.getScore()) {

                System.out.println("player 1 wins");

            } else if (player2.getScore() > player1.getScore()) {

                System.out.println("player 2 wins");

            } else {

                // במקרה של שוויון בניקוד
                System.out.println("tie");
            }

        } catch (InterruptedException e) {

            // עצירת כל התהליכונים במקרה של הפסקה
            player1.interrupt();
            player2.interrupt();
            judge.interrupt();

            // החזרת מצב ההפסקה של התהליכון הראשי
            Thread.currentThread().interrupt();
        }
    }
}