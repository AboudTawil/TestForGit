import java.util.Arrays;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

    String  str = "TKT001:Open,TKT002:Closed,TKT003:Open,TKT004:Pending,TKT005:Open";
            String tks[]=str.split(",");

        String[] openTKT = Arrays.stream(tks)
                .filter(e -> e.contains("Open"))
                .map(e -> e.split(":")[0])
                .toArray(String[]::new);
        /*
        int  num =(int) Arrays.stream(tks).filter(e->e.contains("Open")).count();
        String openTKT[]= new String[num];

        final int[] i = {0};
        Arrays.stream(tks).filter(e->e.contains("Open")).forEach(e->openTKT[i[0]++]=e.substring(0,6));
         */
        for (String s : openTKT) {
            System.out.println(s);
        }

        String[] prices = {"100 USD", "0 USD", "error", "250 USD", "N/A", "500 USD"};

        String[] cleanPrices = Arrays.stream(prices).filter(e->e.contains("USD"))
                .map(
                e->e.split(" ")[0])
                .filter(e-> !e.equals("0"))
                .toArray(String[]::new);

        for (String cleanPrice : cleanPrices) {
            System.out.println(cleanPrice);
        }
        // 1. الفلترة هنا
        // 2. التحويل هنا
        // 3. التخزين في مصفوفة هنا باستخدام النوع::new

        Integer[] numbers = {12, -5, 18, 0, 7, 22, -10, 30, 4, 15};
        Integer[] newNumbers= Arrays.stream(numbers)
                .filter(e->(e>0))
                .filter(a->a%2==0)
                .map(m->m*2)
                .toArray(Integer[]::new);

        //// or we can

        int[] intNumbers = {12, -5, 18, 0, 7, 22, -10, 30, 4, 15};
        int[] newIntNumbers= Arrays.stream(intNumbers)
                .filter(e->(e>0))
                .filter(a->a%2==0)
                .map(m->m*2)
                .toArray();
        // without new coz it is int so it is IntStream ,,,
        System.out.println("*********************************************");
        for (int newIntNumber : newIntNumbers) {
            System.out.println(newIntNumber);
        }
    }
}