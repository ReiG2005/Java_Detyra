import java.util.ArrayList;

public class plot_pjestim{
    
    public static void main(String args[]){
        int[] numrat = {47, 12, 135, 86, 23, 109, 64, 3, 148, 91,
        56, 117, 8, 72, 140, 35, 99, 16, 124, 51,
        82, 6, 143, 29, 105, 67, 18, 131, 94, 42,
        113, 77, 2, 59, 146, 31, 88, 120, 14, 69,
        38, 102, 55, 127, 21, 84, 150, 45, 96, 11,
        73, 139, 26, 61, 115, 4, 93, 49, 133, 80,
        17, 108, 33, 144, 58, 97, 7, 122, 76, 40,
        129, 24, 65, 112, 89, 1, 137, 53, 101, 36,
        81, 19, 126, 46, 70, 149, 10, 104, 32, 87,
        119, 5, 62, 141, 28, 95, 50, 134, 78, 15};
        ArrayList<Integer> bashk = new ArrayList<>();
        ArrayList<Integer> plot_3 = new ArrayList<>();
        ArrayList<Integer> plot_11 = new ArrayList<>();
        int shuma_bashk = 0;
        int shuma_plot_3 = 0;
        int shuma_plot_11 = 0;
        for(int i = 0; i < numrat.length; i++){
            if(i % 3 == 0 && i % 11 == 0){
                bashk.add(i);
            }
            else if(i % 3 == 0){
                plot_3.add(i);
            }
            else if(i % 11 == 0){
                plot_11.add(i);
            }
        }
        System.out.println("Numrat qe plotpjestohen me te dyja numrat jane: " + bashk);
        System.out.println("Numrat qe plotpjestohet me 3 jane: " + plot_3);
        System.out.println("Numrat qe plotpjestohen me 11 jane: " + plot_11);
        for(int i = 0; i < bashk.size(); i++){
            shuma_bashk += i;
        }
        System.out.println("Shuma e numrave qe plotpjestohen me te dyja numrat eshte: " + shuma_bashk);
        for(int i = 0; i < plot_3.size(); i++){
            shuma_plot_3 += i;
            
        }
        System.out.println("Shuma e numrave qe plotpjestohen me 3 eshte: " + shuma_plot_3);
        for(int i = 0; i < plot_11.size(); i++){
            shuma_plot_11 += i;
        }
        System.out.println("Shuma e numrave qe plotpjestohen me 11 eshte: " + shuma_plot_11);
    }
}