import java.util.ArrayList;
public class Main{
    public static void main(String[] args) {
        int[] numrat = {73, 12, 45, 89, 6, 31, 94, 22,
                58, 17, 81, 3, 66, 39, 100, 14, 52, 77,
                28, 91, 9, 63, 35, 48, 2, 86, 19, 70, 41,
                97, 25, 55, 11, 83, 33, 60, 7, 92, 46, 16,
                75, 30, 99, 21, 64, 4, 87, 50, 13, 68};
        int shuma_tek = 0;
        int shuma_cift = 0;
        ArrayList<Integer> numrat_cift = new ArrayList<>();
        ArrayList<Integer> numrat_tek = new ArrayList<>();
        for (int i = 0; i < numrat.length; i++) {
            if (numrat[i] % 2 == 0) {
                numrat_cift.add(numrat[i]);
            }
        }
        for (int i = 0; i < numrat.length; i += 2) {
            numrat_tek.add(numrat[i]);
        }
        for (int i = 0; i < numrat_tek.size(); i++) {
            shuma_tek += numrat_tek.get(i);
        }
        for(int i = 0; i < numrat_cift.size(); i++) {
            shuma_cift += numrat_cift.get(i);
        }
        System.out.println("Shuma e numrave cift: " + shuma_cift);
        System.out.println("Shuma e numrave qe ndodhen ne pozicionin tek: " + shuma_tek);
    }
}
