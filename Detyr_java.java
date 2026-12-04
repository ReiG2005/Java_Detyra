public class Main{
    public static int mbledhja (int nr){
        int shuma = 0;
        while (nr > 0){
            int shifra = nr % 10;
            shuma = shuma + shifra;

            System.out.println("Shifra eshte: " + shifra);
            System.out.println("Shuma aktuale eshte: " + shuma);

            nr = nr / 10;
        }
        return shuma;
    }
    public static void main(String args[]){
        int nr = 532;

        System.out.println("Numri eshte: " + nr);

        int shuma = mbledhja(nr);

        System.out.println("Shuma perfundimtare eshte: " + shuma);
    }
}
