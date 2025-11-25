package uob.oop;

public class Question1 {

    /* Question 1a */
    /* Return true for even, false for odd */
    public boolean oddEven(int myNum){
        //TODO
        if (myNum % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    /* Question 1b */
    /* Sum up a list of integers */
    public long sumNumbers(int[] myArray){
        //TODO
        long sum = 0;
        for (int num: myArray) {
            sum = sum + num;
        }
        return sum;
    }

    /* Question 1c */
    /* Determine whether a number is a multiple of 5 or 3, or both */
    /* Return 0 for neither, 1 for multiple of 3, 2 for multiple of 5, and 3 for both */
    public int factors(int myNum){
        //TODO
        if (myNum % 5 == 0) {//if multiple of 5
            if (myNum % 3 == 0) { //both 5 and 3
                return 3;
            }
            else {
                return 2;
            }
        } else if (myNum % 3 == 0) { //if only multiple of 3
            return 1;
        } else {
            return 0;
        }
    }

    /* Question 1d */
    /* Draw a triangle of asterisks using nested loops */
    public void triangleDraw(int size){
        //TODO
        for (int i = 1; i <= size; i++){
            System.out.println();
            for (int k = 0; k < i; k++) {
                System.out.print("*");
            }
        }
    }

    /* Question 1e */
    /* Use switch cases to convert programming language into integer values */
    public int switchLang(String key){
        //TODO
        switch (key){
            case "Java" : return 0;
            case "Python" : return 1;
            case "C" : return 2;
            case "C++" : return 3;
            default: return -1;
        }
    }

    public static void main(String[] args) {
        //TODO

    }
}