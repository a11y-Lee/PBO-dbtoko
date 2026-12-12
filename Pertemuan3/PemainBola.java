package Pertemuan3;

public class PemainBola {
    static void main(String[] args) {
        String[][] player = {
                {"Ronaldo", "Arab"},
                {"Messi", "Argentina"},
                {"Neymar", "Brazil"},
                {"R9", "Brazil"},
        };
        for (int i = 0; i < player.length; i++) {
            System.out.println("Pemain: " + player[i][0] + " Negara: " + player[i][1]);
        }

    }
}
