package part_1;
public class Soal1 {
    public static void main(String[] args) {
        byte angka1 = 125;
        byte angka2 = 6;
        // Butuh casting karena hasil nya akan menjadi integer
        byte hasil = (byte)(angka1 + angka2);

/*
        hasilnya adalah -125 karena maksimal penyimpanan byte adalah
        -128 - 127 (8 bit dengan 1 bit paling besar untuk sign flag)

        karena 125 + 6 = 133. Hasilnya overflow.

        representasi byte nya 
        125 = 0 1111101
        6   = 0 0000110

        setelah ditambahkan akan menjadi
        133 = 1 0000101

        dalam representasi two complements, karena bit paling besar adalah flag untuk penanda negatif. 
        akan terbaca 101 sebagai angka 6 dan negatif karena bit paling besarnya 1.

        https://www.geeksforgeeks.org/digital-logic/twos-complement/
*/ 
        System.out.println("Hasil 1 : " + hasil);
    }
}
