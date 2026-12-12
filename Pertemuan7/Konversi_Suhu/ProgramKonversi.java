package Pertemuan7.Konversi_Suhu;

import java.util.Scanner;

public class ProgramKonversi {
    public static void main(String[] args) {
        KonversiSatuan ks[] = new KonversiSatuan[4];
        int n = 0;

        //buat masing masing
        ks[n++] = new CelciusFarenheit();
        ks[n++] = new FarenheitCelcius();
        ks[n++] = new CelciusRheamur();
        ks[n++] = new RheamurCelcius();

        //buat scanner
        Scanner sc = new Scanner(System.in);

        //tampilkan konversi suhu
        System.out.println("Assalamu'alaikum, Aku adalah Konverter Besaran Suhu ...");

        while (true) {
            //tampilkan pilihan
            System.out.println("Silakan pilih nomor konverter:");
            for (int i = 0; i < ks.length; i++) {
                System.out.println((i + 1) + ". " + ks[i].satuanInput() + " ke " + ks[i].satuanOutput());
            }
            System.out.print("Konverter pilihan anda (0 untuk QUIT) : ");
            int pilih = sc.nextInt();

            //cek pilihan sesuai
            if (pilih == 0) {
                break;
            } else if (pilih < 0 || pilih > ks.length) {
                System.out.println("Pilihan tidak valid, coba lagi ya");
                continue;
            }

            //konventer yang di pilih
            KonversiSatuan k = ks[pilih - 1];
            System.out.println(">> anda pilih " + k.satuanInput() + " ke " + k.satuanOutput());

            //input awal
            System.out.print("Masukkan besaran suhu (" + k.satuanInput() + ") : ");
            float input = sc.nextFloat();

            //cetak hasil
            System.out.println(">> " + input + " " + k.satuanInput() + " setara dengan " + k.konversi(input) + " " + k.satuanOutput());
        }
        System.out.println("terimakasih...");
    }
}