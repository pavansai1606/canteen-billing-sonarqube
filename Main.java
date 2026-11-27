
public class Main {

    public static void main(String[] args) {

        int dosa = 2;
        int dosaPrice = 30;

        int idly = 3;
        int idlyPrice = 10;

        int juice = 2;
        int juicePrice = 25;

        int dosaTotal = dosa * dosaPrice;
        int idlyTotal = idly * idlyPrice;
        int juiceTotal = juice * juicePrice;

        System.out.println("College Canteen Bill");
        System.out.println("--------------------");

        System.out.println("Dosa: " + dosaTotal);
        System.out.println("Idly: " + idlyTotal);
        System.out.println("Juice: " + juiceTotal);

        int total = dosaTotal + idlyTotal + juiceTotal;

        double gst1 = total * 0.05;
        double gst2 = total * 0.05;

        double finalBill = total + gst1;

        System.out.println("--------------------");
        System.out.println("Total: " + total);
        System.out.println("GST: " + gst1);
        System.out.println("Final Bill: " + finalBill);
    }
}
