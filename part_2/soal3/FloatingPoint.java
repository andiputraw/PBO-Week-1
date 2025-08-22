package part_2.soal3;

class FloatingPoint {
    public static void main(String[] args) {
        double x = 92.98;
        // Harus di casting karena Math.round() mengembalikan long.
        // Casting diperlukan karena penyimpan lebih kecil kapasitasnya daripada value yang disimpan
        int nx = (int) Math.round(x);
        // Hasilnya 93 karena Math.round() membulatkan ke bilangan bulat terdekat
        System.out.println(nx);
    }
}
