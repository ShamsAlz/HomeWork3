//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package assig3_3;

public class SlicerMachine {
	
	int numOfCucumbers = 0;
	int numOfTomatoes = 0;
	int numOfOnions = 0;
	int numOfPreparedSalads = 0;
	
	final int cucumbersNeededForOneSalad = 5;
	final int tomatoesNeededForOneSalad = 3;
	final int onionsNeededForOneSalad = 1;
	
	// הוספת מלפפון אחד לתא הקוצץ
	synchronized void addOneCucumber() throws InterruptedException {
	    // כל עוד אין מקום למלפפון נוסף, התהליכון ממתין
	    while (numOfCucumbers >= cucumbersNeededForOneSalad) {
	        wait();
	    }
	    System.out.println("adding one cucumber to the machine");
	    numOfCucumbers++;
	    // הודעה לתהליכונים הממתינים על שינוי במצב המכונה
	    notifyAll();
	}

	// הוספת בצל אחד לתא הקוצץ
	synchronized void addOneOnion() throws InterruptedException {
	    // כל עוד אין מקום לבצל נוסף, התהליכון ממתין
	    while (numOfOnions >= onionsNeededForOneSalad) {
	        wait();
	    }
	    System.out.println("adding one onion to the machine");
	    numOfOnions++;
	    notifyAll();
	}

	// הוספת עגבנייה אחת לתא הקוצץ
	synchronized void addOneTomato() throws InterruptedException {
	    // כל עוד אין מקום לעגבנייה נוספת, התהליכון ממתין
	    while (numOfTomatoes >= tomatoesNeededForOneSalad) {
	        wait();
	    }
	    System.out.println("adding one tomato to the machine");
	    numOfTomatoes++;
	    notifyAll();
	}
	
	// קיצוץ הירקות כאשר יש מספיק ירקות להכנת סלט
	synchronized void sliceVegetables() throws InterruptedException {
	    // כל עוד חסר לפחות אחד מסוגי הירקות, הקוצץ ממתין
	    while ((numOfOnions < onionsNeededForOneSalad) ||
	           (numOfCucumbers < cucumbersNeededForOneSalad) ||
	           (numOfTomatoes < tomatoesNeededForOneSalad)) {
	        wait();
	    }
	    makeNewSalad();
	    // הודעה לתהליכונים שהתפנה מקום בתא
	    notifyAll();
	}
	private void makeNewSalad() {
		System.out.println("== preparing one more salad ==");
		numOfPreparedSalads++; 
		// update stock
		numOfTomatoes = numOfTomatoes - tomatoesNeededForOneSalad;
		numOfCucumbers = numOfCucumbers - cucumbersNeededForOneSalad;
		numOfOnions = numOfOnions - onionsNeededForOneSalad;
	}	
	
	// החזרת מספר הסלטים שהוכנו
	synchronized int getNumOfPreparedSalads() {
	    return numOfPreparedSalads;
	}
}
