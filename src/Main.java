public class Main {
    public static void main(String[] args) {
        //1-ին խնդիր
        int number = 2088; // քառանիշ թիվ


        int thousands = number / 1000;
        int hundreds = (number / 100) % 10;
        int tens = (number / 10) % 10;
        int ones = number % 10;


        System.out.println(thousands);
        System.out.println(hundreds);
        System.out.println(tens);
        System.out.println(ones);

        //2-րդ խնդիր

        int a = 5;
        int b = 10;

        int c = a++;
        int d = b++;

        int e = c--;
        int f = d--;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("d = " + d);
        System.out.println("e = " + e);
        System.out.println("f = " + f);

        //3-րդ խնդիր
        int x = 334344847;
        int y = 15;

        long result = (long) x * y;

        System.out.println(result);


    }
}
