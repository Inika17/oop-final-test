import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class Question4 {

    public static void main(String[] args) {
        List<BigInteger> listFibonacci = generateFibonacci(50);
        printFibonacci(listFibonacci);
    }

    public static List<BigInteger> generateFibonacci(int _n) {
        //TODO Task4.1 - 15 marks
        List<BigInteger> fibonacci = new ArrayList<>();
        BigInteger first = BigInteger.ONE;
        BigInteger second = BigInteger.ONE;
        if (_n < 1) {
            return null; //Modify this line.
        } else{
            fibonacci.add(first);
            if (_n > 1) {
                fibonacci.add(second);
                for (int i=2; i<_n; i++){
                    BigInteger numToAdd = first.add(second);
                    fibonacci.add(numToAdd);
                    first = second;
                    second = numToAdd;

                }
            }
            return fibonacci;
        }
    }



    public static void printFibonacci(List<BigInteger> _list) {
        //TODO Task4.2 - 10 marks.
        for (BigInteger num : _list){
            if (num.compareTo(BigInteger.TWO) == 0){
                System.out.println("***");
            }else if ((BigInteger.ZERO.compareTo(num.mod(BigInteger.TWO))!=0)) {
                System.out.println("***");
            }else{
                System.out.println(num);
            }
        }
    }

}

