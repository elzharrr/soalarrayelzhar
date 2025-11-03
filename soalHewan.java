package Bu_Aulia;

public class soalHewan {
    public static void main(String[] args) {
        String hewan[] = {"Ikan", "Kucing", "Babi", "Ayam", "Anjing"};

        for (int i = 0; i < hewan.length; i ++){
            if (hewan[i].length() > 4){
                System.out.println(hewan[i]);
            }
        }
    }
}
